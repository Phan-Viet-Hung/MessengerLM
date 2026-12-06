package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYL implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public KYL(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.$t = i;
        this.A04 = obj4;
        this.A01 = obj;
        this.A05 = str;
        this.A02 = obj3;
        this.A03 = obj2;
        this.A00 = obj5;
    }

    public void Edf(Throwable th) {
        if (this.$t != 0) {
            0sS.A0F("MessageClickHandler", "Fetch users future for show dialog to delete thread and contact failed");
            return;
        }
        Object obj = this.A01;
        7rh r1 = (7rh) this.A04;
        if (obj == r1.A00) {
            r1.A00 = null;
        }
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.$t != 0) {
            User user = (User) obj;
            if (user != null) {
                ThreadKey threadKey = ((ThreadSummary) this.A04).A0e;
                threadKey.getClass();
                ImmutableList immutableListOf = ImmutableList.of(threadKey);
                Context context = (Context) this.A01;
                String strA0x = 4HW.A0x(context, user.A0b.displayName, 2132033074);
                DeleteThreadDialogFragment deleteThreadDialogFragmentA03 = DeleteThreadDialogFragment.A03(new JoX(immutableListOf, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, context.getString(2132033073), "MessageClickHandler", (String) null, 4HW.A0x(context, context.getString(2132018933), 2132033072), (String) null, strA0x));
                deleteThreadDialogFragmentA03.A02 = new KMO(context, (FbUserSession) this.A02, this, user, this.A05);
                deleteThreadDialogFragmentA03.A1L((0YG) this.A03, "deleteThreadDialog");
                return;
            }
            return;
        }
        ImmutableList immutableList = (ImmutableList) obj;
        ListenableFuture listenableFuture = (ListenableFuture) this.A01;
        7rh r9 = (7rh) this.A04;
        if (listenableFuture == r9.A00) {
            if (immutableList == null) {
                r9.A00 = null;
                return;
            }
            ThreadSummary threadSummary = (ThreadSummary) this.A03;
            String str = this.A05;
            Locale locale = (Locale) this.A02;
            InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A00;
            19I.A06(r9.A02).A01();
            19I.A0G(r9.A04).execute(new VWj(1DJ.A01(interfaceC6707NSb, 98947), r9, threadSummary, immutableList, listenableFuture, str, locale));
        }
    }
}
