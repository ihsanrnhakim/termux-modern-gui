package com.termux.app.data;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.termux.app.data.dao.EnvironmentDao;
import com.termux.app.data.dao.EnvironmentDao_Impl;
import com.termux.app.data.dao.QuickCommandDao;
import com.termux.app.data.dao.QuickCommandDao_Impl;
import com.termux.app.data.dao.WorkspaceDao;
import com.termux.app.data.dao.WorkspaceDao_Impl;
import com.termux.shared.android.resource.ResourceUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private volatile EnvironmentDao _environmentDao;
    private volatile QuickCommandDao _quickCommandDao;
    private volatile WorkspaceDao _workspaceDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) { // from class: com.termux.app.data.AppDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `environments` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `icon` TEXT NOT NULL, `startupCommand` TEXT NOT NULL, `workingDirectory` TEXT NOT NULL, `environmentVariables` TEXT NOT NULL, `isFavorite` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `workspaces` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `environmentId` TEXT NOT NULL, `workingDirectory` TEXT NOT NULL, `startupCommand` TEXT NOT NULL, `autoRun` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `quick_commands` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `command` TEXT NOT NULL, `workingDirectory` TEXT NOT NULL, `environmentId` TEXT, `isFavorite` INTEGER NOT NULL, `iconPath` TEXT, PRIMARY KEY(`id`))");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '23646d472183549c5ccfb5acd0560105')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("DROP TABLE IF EXISTS `environments`");
                db.execSQL("DROP TABLE IF EXISTS `workspaces`");
                db.execSQL("DROP TABLE IF EXISTS `quick_commands`");
                List list = AppDatabase_Impl.this.mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(final SupportSQLiteDatabase db) {
                List list = AppDatabase_Impl.this.mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(final SupportSQLiteDatabase db) {
                AppDatabase_Impl.this.mDatabase = db;
                AppDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = AppDatabase_Impl.this.mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap map = new HashMap(9);
                map.put(ResourceUtils.RES_TYPE_ID, new TableInfo.Column(ResourceUtils.RES_TYPE_ID, "TEXT", true, 1, null, 1));
                map.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                map.put("icon", new TableInfo.Column("icon", "TEXT", true, 0, null, 1));
                map.put("startupCommand", new TableInfo.Column("startupCommand", "TEXT", true, 0, null, 1));
                map.put("workingDirectory", new TableInfo.Column("workingDirectory", "TEXT", true, 0, null, 1));
                map.put("environmentVariables", new TableInfo.Column("environmentVariables", "TEXT", true, 0, null, 1));
                map.put("isFavorite", new TableInfo.Column("isFavorite", "INTEGER", true, 0, null, 1));
                map.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("environments", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "environments");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "environments(com.termux.app.data.models.Environment).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(6);
                map2.put(ResourceUtils.RES_TYPE_ID, new TableInfo.Column(ResourceUtils.RES_TYPE_ID, "TEXT", true, 1, null, 1));
                map2.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map2.put("environmentId", new TableInfo.Column("environmentId", "TEXT", true, 0, null, 1));
                map2.put("workingDirectory", new TableInfo.Column("workingDirectory", "TEXT", true, 0, null, 1));
                map2.put("startupCommand", new TableInfo.Column("startupCommand", "TEXT", true, 0, null, 1));
                map2.put("autoRun", new TableInfo.Column("autoRun", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("workspaces", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(db, "workspaces");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "workspaces(com.termux.app.data.models.Workspace).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(7);
                map3.put(ResourceUtils.RES_TYPE_ID, new TableInfo.Column(ResourceUtils.RES_TYPE_ID, "TEXT", true, 1, null, 1));
                map3.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map3.put("command", new TableInfo.Column("command", "TEXT", true, 0, null, 1));
                map3.put("workingDirectory", new TableInfo.Column("workingDirectory", "TEXT", true, 0, null, 1));
                map3.put("environmentId", new TableInfo.Column("environmentId", "TEXT", false, 0, null, 1));
                map3.put("isFavorite", new TableInfo.Column("isFavorite", "INTEGER", true, 0, null, 1));
                map3.put("iconPath", new TableInfo.Column("iconPath", "TEXT", false, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("quick_commands", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(db, "quick_commands");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "quick_commands(com.termux.app.data.models.QuickCommand).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "23646d472183549c5ccfb5acd0560105", "5952d99a3235c408392e94133c0b0528")).build());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "environments", "workspaces", "quick_commands");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `environments`");
            writableDatabase.execSQL("DELETE FROM `workspaces`");
            writableDatabase.execSQL("DELETE FROM `quick_commands`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(EnvironmentDao.class, EnvironmentDao_Impl.getRequiredConverters());
        map.put(WorkspaceDao.class, WorkspaceDao_Impl.getRequiredConverters());
        map.put(QuickCommandDao.class, QuickCommandDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.termux.app.data.AppDatabase
    public EnvironmentDao environmentDao() {
        EnvironmentDao environmentDao;
        if (this._environmentDao != null) {
            return this._environmentDao;
        }
        synchronized (this) {
            if (this._environmentDao == null) {
                this._environmentDao = new EnvironmentDao_Impl(this);
            }
            environmentDao = this._environmentDao;
        }
        return environmentDao;
    }

    @Override // com.termux.app.data.AppDatabase
    public WorkspaceDao workspaceDao() {
        WorkspaceDao workspaceDao;
        if (this._workspaceDao != null) {
            return this._workspaceDao;
        }
        synchronized (this) {
            if (this._workspaceDao == null) {
                this._workspaceDao = new WorkspaceDao_Impl(this);
            }
            workspaceDao = this._workspaceDao;
        }
        return workspaceDao;
    }

    @Override // com.termux.app.data.AppDatabase
    public QuickCommandDao quickCommandDao() {
        QuickCommandDao quickCommandDao;
        if (this._quickCommandDao != null) {
            return this._quickCommandDao;
        }
        synchronized (this) {
            if (this._quickCommandDao == null) {
                this._quickCommandDao = new QuickCommandDao_Impl(this);
            }
            quickCommandDao = this._quickCommandDao;
        }
        return quickCommandDao;
    }
}
