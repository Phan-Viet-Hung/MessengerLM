package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kcx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0402Kcx implements Runnable {
    public static final String __redex_internal_original_name = "GroupMomentGalleryFocusKt$focusReturnedGroupMoment$4";
    public final /* synthetic */ int A00;
    public final /* synthetic */ RecyclerView A01;
    public final /* synthetic */ Ioc A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ Function0 A05;
    public final /* synthetic */ Function1 A06;

    public RunnableC0402Kcx(RecyclerView recyclerView, Ioc ioc, String str, List list, Function0 function0, Function1 function1, int i) {
        this.A01 = recyclerView;
        this.A05 = function0;
        this.A02 = ioc;
        this.A00 = i;
        this.A04 = list;
        this.A03 = str;
        this.A06 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.A01;
        if (recyclerView.isLayoutRequested()) {
            return;
        }
        Function0 function0 = this.A05;
        Ioc ioc = this.A02;
        int i = this.A00;
        Jam.A00(recyclerView, ioc, this.A03, this.A04, function0, this.A06, i);
    }
}
