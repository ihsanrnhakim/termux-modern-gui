package com.termux.app.data.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.termux.app.data.models.Environment;
import com.termux.shared.android.resource.ResourceUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes3.dex */
public final class EnvironmentDao_Impl implements EnvironmentDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Environment> __deletionAdapterOfEnvironment;
    private final EntityInsertionAdapter<Environment> __insertionAdapterOfEnvironment;
    private final EntityDeletionOrUpdateAdapter<Environment> __updateAdapterOfEnvironment;

    public EnvironmentDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfEnvironment = new EntityInsertionAdapter<Environment>(__db) { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `environments` (`id`,`name`,`type`,`icon`,`startupCommand`,`workingDirectory`,`environmentVariables`,`isFavorite`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Environment environment) {
                if (environment.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, environment.getId());
                }
                if (environment.getName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, environment.getName());
                }
                if (environment.getType() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, environment.getType());
                }
                if (environment.getIcon() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, environment.getIcon());
                }
                if (environment.getStartupCommand() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, environment.getStartupCommand());
                }
                if (environment.getWorkingDirectory() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, environment.getWorkingDirectory());
                }
                if (environment.getEnvironmentVariables() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, environment.getEnvironmentVariables());
                }
                supportSQLiteStatement.bindLong(8, environment.isFavorite() ? 1L : 0L);
                supportSQLiteStatement.bindLong(9, environment.getCreatedAt());
            }
        };
        this.__deletionAdapterOfEnvironment = new EntityDeletionOrUpdateAdapter<Environment>(__db) { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `environments` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Environment entity) {
                if (entity.getId() == null) {
                    statement.bindNull(1);
                } else {
                    statement.bindString(1, entity.getId());
                }
            }
        };
        this.__updateAdapterOfEnvironment = new EntityDeletionOrUpdateAdapter<Environment>(__db) { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `environments` SET `id` = ?,`name` = ?,`type` = ?,`icon` = ?,`startupCommand` = ?,`workingDirectory` = ?,`environmentVariables` = ?,`isFavorite` = ?,`createdAt` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Environment environment) {
                if (environment.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, environment.getId());
                }
                if (environment.getName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, environment.getName());
                }
                if (environment.getType() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, environment.getType());
                }
                if (environment.getIcon() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, environment.getIcon());
                }
                if (environment.getStartupCommand() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, environment.getStartupCommand());
                }
                if (environment.getWorkingDirectory() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, environment.getWorkingDirectory());
                }
                if (environment.getEnvironmentVariables() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, environment.getEnvironmentVariables());
                }
                supportSQLiteStatement.bindLong(8, environment.isFavorite() ? 1L : 0L);
                supportSQLiteStatement.bindLong(9, environment.getCreatedAt());
                if (environment.getId() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, environment.getId());
                }
            }
        };
    }

    @Override // com.termux.app.data.dao.EnvironmentDao
    public Object insertEnvironment(final Environment environment, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                EnvironmentDao_Impl.this.__db.beginTransaction();
                try {
                    EnvironmentDao_Impl.this.__insertionAdapterOfEnvironment.insert(environment);
                    EnvironmentDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    EnvironmentDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.termux.app.data.dao.EnvironmentDao
    public Object deleteEnvironment(final Environment environment, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.5
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                EnvironmentDao_Impl.this.__db.beginTransaction();
                try {
                    EnvironmentDao_Impl.this.__deletionAdapterOfEnvironment.handle(environment);
                    EnvironmentDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    EnvironmentDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.termux.app.data.dao.EnvironmentDao
    public Object updateEnvironment(final Environment environment, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                EnvironmentDao_Impl.this.__db.beginTransaction();
                try {
                    EnvironmentDao_Impl.this.__updateAdapterOfEnvironment.handle(environment);
                    EnvironmentDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    EnvironmentDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.termux.app.data.dao.EnvironmentDao
    public Flow<List<Environment>> getAllEnvironments() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM environments", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"environments"}, new Callable<List<Environment>>() { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.7
            @Override // java.util.concurrent.Callable
            public List<Environment> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(EnvironmentDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, ResourceUtils.RES_TYPE_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "icon");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "startupCommand");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workingDirectory");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "environmentVariables");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isFavorite");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new Environment(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8) != 0, cursorQuery.getLong(columnIndexOrThrow9)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.termux.app.data.dao.EnvironmentDao
    public Flow<List<Environment>> getFavoriteEnvironments() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM environments WHERE isFavorite = 1", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"environments"}, new Callable<List<Environment>>() { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.8
            @Override // java.util.concurrent.Callable
            public List<Environment> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(EnvironmentDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, ResourceUtils.RES_TYPE_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "icon");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "startupCommand");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workingDirectory");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "environmentVariables");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isFavorite");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new Environment(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8) != 0, cursorQuery.getLong(columnIndexOrThrow9)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.termux.app.data.dao.EnvironmentDao
    public Object getEnvironmentById(final String id, final Continuation<? super Environment> $completion) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM environments WHERE id = ? LIMIT 1", 1);
        if (id == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, id);
        }
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<Environment>() { // from class: com.termux.app.data.dao.EnvironmentDao_Impl.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Environment call() throws Exception {
                Environment environment = null;
                Cursor cursorQuery = DBUtil.query(EnvironmentDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, ResourceUtils.RES_TYPE_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "icon");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "startupCommand");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workingDirectory");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "environmentVariables");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isFavorite");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                    if (cursorQuery.moveToFirst()) {
                        environment = new Environment(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8) != 0, cursorQuery.getLong(columnIndexOrThrow9));
                    }
                    return environment;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
