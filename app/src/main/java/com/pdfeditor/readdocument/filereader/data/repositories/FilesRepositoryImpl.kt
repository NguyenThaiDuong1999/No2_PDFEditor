package com.pdfeditor.readdocument.filereader.data.repositories

import android.os.Environment
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.data.result.FilesResult
import com.pdfeditor.readdocument.filereader.data.services.FilesLocalService
import com.pdfeditor.readdocument.filereader.di.IoDispatcher
import com.pdfeditor.readdocument.filereader.ui.feature.select_image.ImageModel
import com.pdfeditor.readdocument.filereader.utils.FilesUtils.filesExtensions
import com.pdfeditor.readdocument.filereader.utils.FilesUtils.formatDate
import com.pdfeditor.readdocument.filereader.utils.FilesUtils.getFileSizeFormat
import com.pdfeditor.readdocument.filereader.utils.FilesUtils.imageExtensions
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Date
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FilesRepositoryImpl @Inject constructor(
    private val localService: FilesLocalService,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
): FilesRepository {
    private val samsungTrashDirs = listOf(
        File("/storage/emulated/0/Android/.Trash/com.sec.android.gallery3d/"),
        File("/storage/emulated/0/Android/.Trash/com.sec.android.app.myfiles/")
    )

    override suspend fun getAllFilesInDevice(): FilesResult<List<FilesModel>> = withContext(ioDispatcher) {
        try {
            val directory = Environment.getExternalStorageDirectory()
            val listFilesInDevice = mutableSetOf<FilesModel>()
            val queue: ArrayDeque<File> = ArrayDeque()

            if (!directory.exists() || !directory.isDirectory) {
                return@withContext FilesResult.Error(Exception("Directory does not exist"))
            }

            queue.add(directory)

            while (queue.isNotEmpty()) {
                val currentDir = queue.removeFirst()
                currentDir.listFiles()?.forEach { file ->
                    if (file.isDirectory) {
                        queue.add(file)
                    } else {
                        val isSamsungTrashFile = samsungTrashDirs.any { file.absolutePath.startsWith(it.absolutePath) }
                        val isTrashedFile = file.name.startsWith(".trashed-")
                        val fileExtension = file.extension.lowercase()
                        if (fileExtension in filesExtensions && !isSamsungTrashFile && !isTrashedFile) {
                            listFilesInDevice.add(
                                FilesModel(
                                    name = file.name,
                                    path = file.absolutePath,
                                    size = getFileSizeFormat(file),
                                    date = formatDate(Date(file.lastModified())),
                                    type = file.name.substringAfterLast(".")
                                )
                            )
                        }
                    }
                }
            }

            return@withContext if (listFilesInDevice.isNotEmpty()) {
                FilesResult.Success(listFilesInDevice.toMutableList())
            } else {
                FilesResult.Error(Exception("Could not find any files"))
            }
        } catch (e: Exception) {
            return@withContext FilesResult.Error(e)
        }
    }

    override suspend fun getAllImagesInDevice(): FilesResult<List<ImageModel>> = withContext(ioDispatcher) {
        try {
            val directory = Environment.getExternalStorageDirectory()
            val listFilesInDevice = mutableSetOf<ImageModel>()
            val queue: ArrayDeque<File> = ArrayDeque()

            if (!directory.exists() || !directory.isDirectory) {
                return@withContext FilesResult.Error(Exception("Directory does not exist"))
            }

            queue.add(directory)

            while (queue.isNotEmpty()) {
                val currentDir = queue.removeFirst()
                currentDir.listFiles()?.forEach { file ->
                    if (file.isDirectory) {
                        queue.add(file)
                    } else {
                        val isSamsungTrashFile = samsungTrashDirs.any { file.absolutePath.startsWith(it.absolutePath) }
                        val isTrashedFile = file.name.startsWith(".trashed-")
                        val fileExtension = file.extension.lowercase()

                        if (fileExtension in imageExtensions && !isSamsungTrashFile && !isTrashedFile) {
                            listFilesInDevice.add(
                                ImageModel(
                                    id = UUID.randomUUID().toString(),
                                    path = file.absolutePath
                                )
                            )
                        }
                    }
                }
            }

            return@withContext if (listFilesInDevice.isNotEmpty()) {
                FilesResult.Success(listFilesInDevice.toMutableList())
            } else {
                FilesResult.Error(Exception("Could not find any files"))
            }
        } catch (e: Exception) {
            return@withContext FilesResult.Error(e)
        }
    }

    override suspend fun getAllFilesFlow(): Flow<List<FilesModel>> = withContext(ioDispatcher) {
        return@withContext localService.getAllFilesFlow()
    }

    override suspend fun getAllFilesInDatabase(): List<FilesModel> = withContext(ioDispatcher) {
        return@withContext localService.getAllFiles()
    }

    override suspend fun insertFiles(files: List<FilesModel>) = withContext(ioDispatcher)  {
        return@withContext localService.insertFiles(files)
    }

    override suspend fun deleteFiles(files: List<FilesModel>) = withContext(ioDispatcher) {
        return@withContext localService.deleteFiles(files)
    }

    override suspend fun updateFile(files: FilesModel) = withContext(ioDispatcher) {
        return@withContext localService.updateFile(files)
    }
}