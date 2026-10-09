package com.termux.app.data;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.termux.app.data.dao.EnvironmentDao;
import com.termux.app.data.dao.QuickCommandDao;
import com.termux.app.data.dao.WorkspaceDao;
import com.termux.app.data.models.Environment;
import com.termux.app.data.models.QuickCommand;
import com.termux.app.data.models.Workspace;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Database(entities = {Workspace.class, QuickCommand.class, Environment.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase sInstance;

    public static final Companion INSTANCE = new Companion();
    private static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE quick_commands ADD COLUMN iconPath TEXT DEFAULT NULL");
        }
    };

    public abstract EnvironmentDao environmentDao();

    public abstract QuickCommandDao quickCommandDao();

    public abstract WorkspaceDao workspaceDao();

    public static final class Companion {
        public final AppDatabase getDatabase(Context context) {
            if (sInstance == null) {
                synchronized (Companion.class) {
                    if (sInstance == null) {
                        sInstance = Room.databaseBuilder(
                                context.getApplicationContext(),
                                AppDatabase.class,
                                "termux_workspace_db"
                        ).addMigrations(AppDatabase.MIGRATION_1_2)
                         .fallbackToDestructiveMigration()
                         .build();
                    }
                }
            }
            return sInstance;
        }
    }
}
