package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class KZ8 implements Runnable {
    public static final String __redex_internal_original_name = "GroupRequestsFragment$refreshRequestTypeLabels$1";
    public final /* synthetic */ I1J A00;

    public KZ8(I1J i1j) {
        this.A00 = i1j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        FbUserSession fbUserSession;
        ThreadSummary threadSummary;
        ImmutableList immutableListA01;
        I1J i1j = this.A00;
        InterfaceC0656KnV interfaceC0656KnV = i1j.A0A;
        if (interfaceC0656KnV != null) {
            interfaceC0656KnV.cancel();
        }
        i1j.A0A = null;
        int i = i1j.A00 + 1;
        i1j.A00 = i;
        Jye jye = (Jye) 195.A01(480).orNull();
        if (jye != null && ((Fragment) i1j).mView != null && (context = i1j.getContext()) != null && (fbUserSession = i1j.A02) != null && (threadSummary = i1j.A0D) != null && (immutableListA01 = I1J.A01(i1j)) != null) {
            ArrayList arrayListA02 = 39B.A02(immutableListA01);
            Iterator it = immutableListA01.iterator();
            while (it.hasNext()) {
                arrayListA02.add(4HW.A0U(001.A0n(it)));
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(arrayListA02);
            if (!immutableListCopyOf.isEmpty()) {
                ((AYW) 19I.A0F(i1j.A0c)).A01(immutableListCopyOf).A02(fbUserSession, new KKl(context, fbUserSession, jye, i1j, threadSummary, i), 19I.A0G(i1j.A0e));
                return;
            }
        }
        boolean zA1T = 001.A1T(((Fragment) i1j).mView);
        if (i == i1j.A00 && zA1T) {
            i1j.A0K = 4NS.A0N();
            i1j.A0L = true;
            I1J.A08(i1j);
        }
    }
}
