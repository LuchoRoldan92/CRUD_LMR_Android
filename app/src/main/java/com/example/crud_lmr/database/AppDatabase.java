package com.example.crud_lmr.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.crud_lmr.dao.ProductoDao;
import com.example.crud_lmr.model.Producto;

@Database(entities = {Producto.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ProductoDao productoDao();

}
