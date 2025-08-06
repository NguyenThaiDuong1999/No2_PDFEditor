package com.pdfeditor.readdocument.filereader.ui.feature.converting

import android.graphics.BitmapFactory
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Environment
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import com.pdfeditor.readdocument.filereader.R
import com.pdfeditor.readdocument.filereader.base.BaseFragment
import com.pdfeditor.readdocument.filereader.data.database.entities.FilesModel
import com.pdfeditor.readdocument.filereader.databinding.FragmentConvertingBinding
import com.pdfeditor.readdocument.filereader.firebase.ads.RemoteName
import com.pdfeditor.readdocument.filereader.firebase.event.EventName
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.ConstantFunc
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.excel_to_pdf.ExcelToPDFAsync
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.excel_to_pdf.OnPDFCreatedInterface
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.OnTextToPdfInterface
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.TextToPDFOptions
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.TextToPDFUtils
import com.pdfeditor.readdocument.filereader.pdf_tools_lib.text_to_pdf.TextToPdfAsync
import com.pdfeditor.readdocument.filereader.ui.components.dialogs.ConvertErrorDialog
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_EXCEL_TO_PDF
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_IMAGE_TO_PDF
import com.pdfeditor.readdocument.filereader.value.Default.CONVERT_WORD_TO_PDF
import com.pdfeditor.readdocument.filereader.widget.logEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class ConvertingFragment : BaseFragment<FragmentConvertingBinding>(), OnTextToPdfInterface,
    OnPDFCreatedInterface {
    private val args: ConvertingFragmentArgs by navArgs()
    private var mBuilder: TextToPDFOptions.Builder? = null
    private lateinit var convertErrorDialog: ConvertErrorDialog
    private var fileName = ""
    private var filePath = ""

    override fun setViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentConvertingBinding {
        return FragmentConvertingBinding.inflate(inflater, container, false)
    }

    override fun initView() {
        requireContext().logEvent(EventName.converting_view)

        loadNative(RemoteName.NATIVE_ALL, R.layout.shimmer_custom_all, R.layout.native_custom_all)

        convertErrorDialog = ConvertErrorDialog {
            popBackStack()
        }

        binding.apply {
            tvName.text = args.filePath.substringAfterLast("/")

            when (args.typeConvert) {
                CONVERT_IMAGE_TO_PDF -> {
                    llType.setBackgroundResource(R.drawable.img_image_to_pdf)
                    args.arrayPathPdf?.let {
                        lifecycleScope.launch {
                            val isSuccess = createPdfFromImages(it.toList(), args.filePath) {progress ->
                                binding.progressBar.progress = progress
                            }
                            withContext(Dispatchers.Main){
                                if (isSuccess) {
                                    safeNavigate(ConvertingFragmentDirections.actionConvertingFragmentToSuccessFragment(
                                        FilesModel(path = args.filePath, name = args.filePath.substringAfterLast("/"))
                                    ))
                                } else {
                                    convertErrorDialog.show(childFragmentManager, convertErrorDialog.tag)
                                }
                            }
                        }
                    } ?: convertErrorDialog.show(childFragmentManager, convertErrorDialog.tag)
                }

                else -> {
                    val fileConvert = File(args.filePath)
                    val fileUri = Uri.fromFile(fileConvert)
                    fileName = "PDF_EDITOR_${args.filePath.substringAfterLast("/").substringBeforeLast(".")}_${System.currentTimeMillis()}"
                    val fileExtension = ".${fileConvert.extension}"

                    when (args.typeConvert) {
                        CONVERT_WORD_TO_PDF -> {
                            mBuilder = TextToPDFOptions.Builder(requireContext())
                            llType.setBackgroundResource(R.drawable.img_word_to_pdf)
                            createPdfFromWord(fileName, fileUri, fileExtension)
                        }

                        CONVERT_EXCEL_TO_PDF -> {
                            llType.setBackgroundResource(R.drawable.img_excel_to_pdf)
                            createPdfFromExcel(fileName, fileConvert.path)
                        }
                    }
                }
            }
        }
    }

    private fun createPdfFromWord(fileName: String, mTextFileUri: Uri?, mFileExtension: String?) {
        filePath = "${Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)}/$fileName.pdf"

        val options: TextToPDFOptions? = mBuilder?.setFileName(fileName)
            ?.setPageSize(ConstantFunc.DEFAULT_PAGE_SIZE)
            ?.setInFileUri(mTextFileUri)
            ?.build()

        val fileUtil = TextToPDFUtils(requireActivity())
        TextToPdfAsync(
            fileUtil, options, filePath, mFileExtension,
            this
        ).execute()
    }

    private fun createPdfFromExcel(fileName: String, parentPath: String) {
        val dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
        if (!dir.exists()) {
            dir.mkdirs()
        }
        filePath =
            "${dir}/$fileName.pdf"

        ExcelToPDFAsync(
            parentPath,
            filePath,
            this,
            false,
            null
        ).execute()
    }

    private suspend fun createPdfFromImages(
        imagePaths: List<String>,
        outputFilePath: String,
        onProgress: (Int) -> Unit
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            val pdfDocument = PdfDocument()

            imagePaths.forEachIndexed { index, path ->
                val bitmap = BitmapFactory.decodeFile(path)
                if (bitmap != null) {
                    val pageInfo = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, index + 1).create()
                    val page = pdfDocument.startPage(pageInfo)
                    val canvas = page.canvas
                    canvas.drawBitmap(bitmap, 0f, 0f, null)
                    pdfDocument.finishPage(page)
                    bitmap.recycle()
                }

                withContext(Dispatchers.Main) {
                    delay(100)
                    val progress = ((index + 1).toFloat() / imagePaths.size * 100).toInt()
                    onProgress(progress)
                }
            }

            FileOutputStream(File(outputFilePath)).use { outputStream ->
                pdfDocument.writeTo(outputStream)
            }

            pdfDocument.close()
            true
        } catch (e: Exception) {
            false
        }
    }

    override fun initClickListener() {

    }

    override fun dataCollect() {

    }

    override fun onPDFCreationStarted() {
        lifecycleScope.launch {
            for (i in 1..100) {
                binding.progressBar.progress = i
                delay(30)
            }
        }
    }

    override fun onPDFCreatedExcel(success: Boolean) {
        if (success) {
            safeNavigate(
                ConvertingFragmentDirections.actionConvertingFragmentToSuccessFragment(
                    FilesModel(path = filePath, name = fileName)
                )
            )
        } else {
            convertErrorDialog.show(childFragmentManager, convertErrorDialog.tag)
        }
    }

    override fun onPDFCreated(success: Boolean) {
        if (success) {
            safeNavigate(
                ConvertingFragmentDirections.actionConvertingFragmentToSuccessFragment(
                    FilesModel(path = filePath, name = fileName)
                )
            )
        } else {
            convertErrorDialog.show(childFragmentManager, convertErrorDialog.tag)
        }
    }
}