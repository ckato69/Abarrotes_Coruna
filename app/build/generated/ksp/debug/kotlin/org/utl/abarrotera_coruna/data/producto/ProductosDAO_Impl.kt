package org.utl.abarrotera_coruna.`data`.producto

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class ProductosDAO_Impl(
  __db: RoomDatabase,
) : ProductosDAO {
  private val __db: RoomDatabase

  private val __insertAdapterOfProducto: EntityInsertAdapter<Producto>

  private val __deleteAdapterOfProducto: EntityDeleteOrUpdateAdapter<Producto>

  private val __updateAdapterOfProducto: EntityDeleteOrUpdateAdapter<Producto>
  init {
    this.__db = __db
    this.__insertAdapterOfProducto = object : EntityInsertAdapter<Producto>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `productos` (`id`,`nombre`,`descripcion`,`categoria`,`precio`,`existencia`) VALUES (nullif(?, 0),?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Producto) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.nombre)
        statement.bindText(3, entity.descripcion)
        statement.bindText(4, entity.categoria)
        statement.bindDouble(5, entity.precio)
        statement.bindLong(6, entity.existencia.toLong())
      }
    }
    this.__deleteAdapterOfProducto = object : EntityDeleteOrUpdateAdapter<Producto>() {
      protected override fun createQuery(): String = "DELETE FROM `productos` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Producto) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfProducto = object : EntityDeleteOrUpdateAdapter<Producto>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `productos` SET `id` = ?,`nombre` = ?,`descripcion` = ?,`categoria` = ?,`precio` = ?,`existencia` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Producto) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.nombre)
        statement.bindText(3, entity.descripcion)
        statement.bindText(4, entity.categoria)
        statement.bindDouble(5, entity.precio)
        statement.bindLong(6, entity.existencia.toLong())
        statement.bindLong(7, entity.id)
      }
    }
  }

  public override suspend fun insertar(producto: Producto): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfProducto.insert(_connection, producto)
  }

  public override suspend fun eliminar(producto: Producto): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfProducto.handle(_connection, producto)
  }

  public override suspend fun actualizar(producto: Producto): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfProducto.handle(_connection, producto)
  }

  public override fun obtenerTodos(): Flow<List<Producto>> {
    val _sql: String = "SELECT * FROM productos"
    return createFlow(__db, false, arrayOf("productos")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfNombre: Int = getColumnIndexOrThrow(_stmt, "nombre")
        val _columnIndexOfDescripcion: Int = getColumnIndexOrThrow(_stmt, "descripcion")
        val _columnIndexOfCategoria: Int = getColumnIndexOrThrow(_stmt, "categoria")
        val _columnIndexOfPrecio: Int = getColumnIndexOrThrow(_stmt, "precio")
        val _columnIndexOfExistencia: Int = getColumnIndexOrThrow(_stmt, "existencia")
        val _result: MutableList<Producto> = mutableListOf()
        while (_stmt.step()) {
          val _item: Producto
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpNombre: String
          _tmpNombre = _stmt.getText(_columnIndexOfNombre)
          val _tmpDescripcion: String
          _tmpDescripcion = _stmt.getText(_columnIndexOfDescripcion)
          val _tmpCategoria: String
          _tmpCategoria = _stmt.getText(_columnIndexOfCategoria)
          val _tmpPrecio: Double
          _tmpPrecio = _stmt.getDouble(_columnIndexOfPrecio)
          val _tmpExistencia: Int
          _tmpExistencia = _stmt.getLong(_columnIndexOfExistencia).toInt()
          _item = Producto(_tmpId,_tmpNombre,_tmpDescripcion,_tmpCategoria,_tmpPrecio,_tmpExistencia)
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
