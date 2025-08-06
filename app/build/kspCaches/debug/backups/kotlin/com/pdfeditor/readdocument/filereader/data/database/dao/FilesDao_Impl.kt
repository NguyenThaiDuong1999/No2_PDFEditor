package com.pdfeditor.readdocument.filereader.`data`.database.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.pdfeditor.readdocument.filereader.`data`.database.entities.FilesModel
import kotlin.Int
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class FilesDao_Impl(
  __db: RoomDatabase,
) : FilesDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfFilesModel: EntityInsertAdapter<FilesModel>

  private val __deleteAdapterOfFilesModel: EntityDeleteOrUpdateAdapter<FilesModel>

  private val __updateAdapterOfFilesModel: EntityDeleteOrUpdateAdapter<FilesModel>
  init {
    this.__db = __db
    this.__insertAdapterOfFilesModel = object : EntityInsertAdapter<FilesModel>() {
      protected override fun createQuery(): String =
          "INSERT OR ABORT INTO `FilesModel` (`id`,`type`,`name`,`path`,`date`,`size`,`isFav`,`isRecentFiles`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: FilesModel) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.type)
        statement.bindText(3, entity.name)
        statement.bindText(4, entity.path)
        statement.bindText(5, entity.date)
        statement.bindText(6, entity.size)
        val _tmp: Int = if (entity.isFav) 1 else 0
        statement.bindLong(7, _tmp.toLong())
        val _tmp_1: Int = if (entity.isRecentFiles) 1 else 0
        statement.bindLong(8, _tmp_1.toLong())
      }
    }
    this.__deleteAdapterOfFilesModel = object : EntityDeleteOrUpdateAdapter<FilesModel>() {
      protected override fun createQuery(): String = "DELETE FROM `FilesModel` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: FilesModel) {
        statement.bindLong(1, entity.id.toLong())
      }
    }
    this.__updateAdapterOfFilesModel = object : EntityDeleteOrUpdateAdapter<FilesModel>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `FilesModel` SET `id` = ?,`type` = ?,`name` = ?,`path` = ?,`date` = ?,`size` = ?,`isFav` = ?,`isRecentFiles` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: FilesModel) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.type)
        statement.bindText(3, entity.name)
        statement.bindText(4, entity.path)
        statement.bindText(5, entity.date)
        statement.bindText(6, entity.size)
        val _tmp: Int = if (entity.isFav) 1 else 0
        statement.bindLong(7, _tmp.toLong())
        val _tmp_1: Int = if (entity.isRecentFiles) 1 else 0
        statement.bindLong(8, _tmp_1.toLong())
        statement.bindLong(9, entity.id.toLong())
      }
    }
  }

  public override suspend fun insertFiles(files: List<FilesModel>): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfFilesModel.insert(_connection, files)
  }

  public override suspend fun deleteFiles(files: List<FilesModel>): Unit = performSuspending(__db,
      false, true) { _connection ->
    __deleteAdapterOfFilesModel.handleMultiple(_connection, files)
  }

  public override suspend fun updateFiles(`file`: FilesModel): Unit = performSuspending(__db, false,
      true) { _connection ->
    __updateAdapterOfFilesModel.handle(_connection, file)
  }

  public override suspend fun getAllFiles(): List<FilesModel> {
    val _sql: String = "SELECT * FROM FilesModel"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfPath: Int = getColumnIndexOrThrow(_stmt, "path")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfSize: Int = getColumnIndexOrThrow(_stmt, "size")
        val _columnIndexOfIsFav: Int = getColumnIndexOrThrow(_stmt, "isFav")
        val _columnIndexOfIsRecentFiles: Int = getColumnIndexOrThrow(_stmt, "isRecentFiles")
        val _result: MutableList<FilesModel> = mutableListOf()
        while (_stmt.step()) {
          val _item: FilesModel
          _item = FilesModel()
          _item.id = _stmt.getLong(_columnIndexOfId).toInt()
          _item.type = _stmt.getText(_columnIndexOfType)
          _item.name = _stmt.getText(_columnIndexOfName)
          _item.path = _stmt.getText(_columnIndexOfPath)
          _item.date = _stmt.getText(_columnIndexOfDate)
          _item.size = _stmt.getText(_columnIndexOfSize)
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFav).toInt()
          _item.isFav = _tmp != 0
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsRecentFiles).toInt()
          _item.isRecentFiles = _tmp_1 != 0
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getAllFilesFlow(): Flow<List<FilesModel>> {
    val _sql: String = "SELECT * FROM FilesModel"
    return createFlow(__db, false, arrayOf("FilesModel")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfPath: Int = getColumnIndexOrThrow(_stmt, "path")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfSize: Int = getColumnIndexOrThrow(_stmt, "size")
        val _columnIndexOfIsFav: Int = getColumnIndexOrThrow(_stmt, "isFav")
        val _columnIndexOfIsRecentFiles: Int = getColumnIndexOrThrow(_stmt, "isRecentFiles")
        val _result: MutableList<FilesModel> = mutableListOf()
        while (_stmt.step()) {
          val _item: FilesModel
          _item = FilesModel()
          _item.id = _stmt.getLong(_columnIndexOfId).toInt()
          _item.type = _stmt.getText(_columnIndexOfType)
          _item.name = _stmt.getText(_columnIndexOfName)
          _item.path = _stmt.getText(_columnIndexOfPath)
          _item.date = _stmt.getText(_columnIndexOfDate)
          _item.size = _stmt.getText(_columnIndexOfSize)
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsFav).toInt()
          _item.isFav = _tmp != 0
          val _tmp_1: Int
          _tmp_1 = _stmt.getLong(_columnIndexOfIsRecentFiles).toInt()
          _item.isRecentFiles = _tmp_1 != 0
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
