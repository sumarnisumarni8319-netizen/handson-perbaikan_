package database

import java.sql.Connection
import java.sql.DriverManager

object Database {
    private const val URL = "jdbc:sqlite:warehouse.db"

    fun connect(): Connection {
        return DriverManager.getConnection(URL)
    }
}
