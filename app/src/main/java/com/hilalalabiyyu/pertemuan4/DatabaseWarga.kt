package com.hilalalabiyyu.pertemuan4

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseWarga(context: Context) :
    SQLiteOpenHelper(context, "db_warga", null, 1) {

    override fun onCreate(db: SQLiteDatabase?) {
        val buatTabel = """
            CREATE TABLE warga (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT,
                nik TEXT,
                kabupaten TEXT,
                kecamatan TEXT,
                desa TEXT,
                rt TEXT,
                rw TEXT,
                jenis_kelamin TEXT,
                status_pernikahan TEXT
            )
        """.trimIndent()
        db?.execSQL(buatTabel)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS warga")
        onCreate(db)
    }

    fun tambahWarga(w: DataWarga): Boolean {
        val db = writableDatabase
        val data = ContentValues().apply {
            put("nama", w.nama)
            put("nik", w.nik)
            put("kabupaten", w.kabupaten)
            put("kecamatan", w.kecamatan)
            put("desa", w.desa)
            put("rt", w.rt)
            put("rw", w.rw)
            put("jenis_kelamin", w.jenisKelamin)
            put("status_pernikahan", w.statusPernikahan)
        }
        val hasil = db.insert("warga", null, data)
        db.close()
        return hasil != -1L
    }

    fun ambilSemuaWarga(): List<DataWarga> {
        val daftar = mutableListOf<DataWarga>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM warga", null)
        if (cursor.moveToFirst()) {
            do {
                daftar.add(
                    DataWarga(
                        id = cursor.getInt(0),
                        nama = cursor.getString(1),
                        nik = cursor.getString(2),
                        kabupaten = cursor.getString(3),
                        kecamatan = cursor.getString(4),
                        desa = cursor.getString(5),
                        rt = cursor.getString(6),
                        rw = cursor.getString(7),
                        jenisKelamin = cursor.getString(8),
                        statusPernikahan = cursor.getString(9)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return daftar
    }

    fun hapusSemuaWarga() {
        val db = writableDatabase
        db.execSQL("DELETE FROM warga")
        db.close()
    }
}
