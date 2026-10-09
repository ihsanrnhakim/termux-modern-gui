package com.termux.app.data.dao;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.termux.app.data.models.Environment;
import com.termux.shared.android.resource.ResourceUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: EnvironmentDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/termux/app/data/dao/EnvironmentDao;", "", "getAllEnvironments", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/termux/app/data/models/Environment;", "getFavoriteEnvironments", "getEnvironmentById", ResourceUtils.RES_TYPE_ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertEnvironment", "", "environment", "(Lcom/termux/app/data/models/Environment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEnvironment", "deleteEnvironment", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface EnvironmentDao {
    Object deleteEnvironment(Environment environment, Continuation<? super Unit> continuation);

    Flow<List<Environment>> getAllEnvironments();

    Object getEnvironmentById(String str, Continuation<? super Environment> continuation);

    Flow<List<Environment>> getFavoriteEnvironments();

    Object insertEnvironment(Environment environment, Continuation<? super Unit> continuation);

    Object updateEnvironment(Environment environment, Continuation<? super Unit> continuation);
}
