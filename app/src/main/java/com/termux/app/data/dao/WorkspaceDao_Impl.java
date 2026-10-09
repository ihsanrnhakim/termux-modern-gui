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
import com.termux.app.data.models.Workspace;
import com.termux.shared.android.resource.ResourceUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkspaceDao_Impl implements WorkspaceDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Workspace> __deletionAdapterOfWorkspace;
    private final EntityInsertionAdapter<Workspace> __insertionAdapterOfWorkspace;
    private final EntityDeletionOrUpdateAdapter<Workspace> __updateAdapterOfWorkspace;

    public WorkspaceDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfWorkspace = new EntityInsertionAdapter<Workspace>(__db) { // from class: com.termux.app.data.dao.WorkspaceDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `workspaces` (`id`,`name`,`environmentId`,`workingDirectory`,`startupCommand`,`autoRun`) VALUES (?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Workspace workspace) {
                if (workspace.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, workspace.getId());
                }
                if (workspace.getName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, workspace.getName());
                }
                if (workspace.getEnvironmentId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, workspace.getEnvironmentId());
                }
                if (workspace.getWorkingDirectory() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, workspace.getWorkingDirectory());
                }
                if (workspace.getStartupCommand() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, workspace.getStartupCommand());
                }
                supportSQLiteStatement.bindLong(6, workspace.getAutoRun() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfWorkspace = new EntityDeletionOrUpdateAdapter<Workspace>(__db) { // from class: com.termux.app.data.dao.WorkspaceDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `workspaces` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Workspace entity) {
                if (entity.getId() == null) {
                    statement.bindNull(1);
                } else {
                    statement.bindString(1, entity.getId());
                }
            }
        };
        this.__updateAdapterOfWorkspace = new EntityDeletionOrUpdateAdapter<Workspace>(__db) { // from class: com.termux.app.data.dao.WorkspaceDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `workspaces` SET `id` = ?,`name` = ?,`environmentId` = ?,`workingDirectory` = ?,`startupCommand` = ?,`autoRun` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Workspace workspace) {
                if (workspace.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindString(1, workspace.getId());
                }
                if (workspace.getName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, workspace.getName());
                }
                if (workspace.getEnvironmentId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, workspace.getEnvironmentId());
                }
                if (workspace.getWorkingDirectory() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, workspace.getWorkingDirectory());
                }
                if (workspace.getStartupCommand() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, workspace.getStartupCommand());
                }
                supportSQLiteStatement.bindLong(6, workspace.getAutoRun() ? 1L : 0L);
                if (workspace.getId() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, workspace.getId());
                }
            }
        };
    }

    @Override // com.termux.app.data.dao.WorkspaceDao
    public Object insertWorkspace(final Workspace workspace, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.termux.app.data.dao.WorkspaceDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                WorkspaceDao_Impl.this.__db.beginTransaction();
                try {
                    WorkspaceDao_Impl.this.__insertionAdapterOfWorkspace.insert(workspace);
                    WorkspaceDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    WorkspaceDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.termux.app.data.dao.WorkspaceDao
    public Object deleteWorkspace(final Workspace workspace, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.termux.app.data.dao.WorkspaceDao_Impl.5
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                WorkspaceDao_Impl.this.__db.beginTransaction();
                try {
                    WorkspaceDao_Impl.this.__deletionAdapterOfWorkspace.handle(workspace);
                    WorkspaceDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    WorkspaceDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.termux.app.data.dao.WorkspaceDao
    public Object updateWorkspace(final Workspace workspace, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.termux.app.data.dao.WorkspaceDao_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                WorkspaceDao_Impl.this.__db.beginTransaction();
                try {
                    WorkspaceDao_Impl.this.__updateAdapterOfWorkspace.handle(workspace);
                    WorkspaceDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    WorkspaceDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.termux.app.data.dao.WorkspaceDao
    public Flow<List<Workspace>> getAllWorkspaces() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM workspaces", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"workspaces"}, new Callable<List<Workspace>>() { // from class: com.termux.app.data.dao.WorkspaceDao_Impl.7
            @Override // java.util.concurrent.Callable
            public List<Workspace> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(WorkspaceDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, ResourceUtils.RES_TYPE_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "environmentId");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "workingDirectory");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "startupCommand");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "autoRun");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new Workspace(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6) != 0));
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

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
