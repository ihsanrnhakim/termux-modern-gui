package com.termux.app.data.dao;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.app.data.models.QuickCommand;
import com.termux.shared.android.resource.ResourceUtils;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: QuickCommandDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\tH'J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H'J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H'J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H'J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\tH'¨\u0006\u0012"}, d2 = {"Lcom/termux/app/data/dao/QuickCommandDao;", "", "getAllQuickCommands", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/termux/app/data/models/QuickCommand;", "getAllQuickCommandsSync", "getCommandsByEnvironment", "envId", "", "getPinnedCommands", "insertQuickCommand", "", "command", "updateQuickCommand", "deleteQuickCommand", "deleteById", ResourceUtils.RES_TYPE_ID, "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuickCommandDao {
    void deleteById(String id);

    void deleteQuickCommand(QuickCommand command);

    Flow<List<QuickCommand>> getAllQuickCommands();

    List<QuickCommand> getAllQuickCommandsSync();

    List<QuickCommand> getCommandsByEnvironment(String envId);

    List<QuickCommand> getPinnedCommands();

    void insertQuickCommand(QuickCommand command);

    void updateQuickCommand(QuickCommand command);
}
