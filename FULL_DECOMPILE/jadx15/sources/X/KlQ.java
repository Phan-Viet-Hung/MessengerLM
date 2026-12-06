package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlQ extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlQ(int i, long j, Object obj, Object obj2) {
        super(1);
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = j;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        int i;
        String string;
        String string2;
        IrK irK;
        String str;
        String str2;
        if (this.$t == 0) {
            IrK irK2 = (KmP) obj;
            Jsh jsh = (Jsh) this.A02;
            View view = (View) this.A01;
            long j = this.A00;
            JSx jSx = (JSx) jsh.A08.get(view);
            if (jSx != null && jSx.A00 == j) {
                View view2 = (View) jSx.A09.get();
                0YG r11 = (0YG) jSx.A08.get();
                if (view2 == null || !view2.isAttachedToWindow() || r11 == null || r11.A0B) {
                    jsh.A01(view);
                } else {
                    Function3 function3 = jSx.A0B;
                    if (function3 == null || !(irK2 instanceof IrK) || (str2 = jSx.A07) == null || QJX.A19(str2) || !str2.equals(irK2.A01.id)) {
                        String str3 = jSx.A07;
                        ThreadSummary threadSummary = jSx.A03;
                        csz.A0f(threadSummary);
                        boolean z2 = irK2 instanceof IrK;
                        if (!z2 || str3 == null || QJX.A19(str3) || !str3.equals(irK2.A01.id)) {
                            z = ((7hc) jsh.A02.DRE()).A0C(threadSummary);
                        }
                        ParcelableSecondaryData parcelableSecondaryData = jSx.A05;
                        JLe jLe = jSx.A02;
                        Context contextA08 = 18l.A08(view2);
                        if (!z2 || (irK = irK2) == null || str3 == null) {
                            i = 2132024608;
                            string = contextA08.getString(i);
                        } else {
                            String str4 = irK.A01.id;
                            if (str3.equals(str4)) {
                                i = 2132024610;
                                string = contextA08.getString(i);
                            } else if (str4 == null || (str = irK.A00.A0b.firstName) == null || QJX.A19(str)) {
                                i = 2132024608;
                                string = contextA08.getString(i);
                            } else {
                                string = 4HW.A0x(contextA08, HqB.A0i(str), 2132024609);
                            }
                        }
                        String string3 = contextA08.getString(2132033370);
                        String strA00 = null;
                        if (z) {
                            string2 = contextA08.getString(2132034038);
                            strA00 = ANQ.A00(158);
                        } else {
                            string2 = null;
                        }
                        ParcelableSecondaryData parcelableSecondaryDataA00 = Jsh.A00(jLe, parcelableSecondaryData, string, string3, string2, strA00);
                        5KX r13 = 2C2.A01(view2);
                        FbUserSession fbUserSession = jSx.A01;
                        User user = jSx.A04;
                        ContextualProfileLoggingData contextualProfileLoggingData = jSx.A06;
                        jsh.A01(view);
                        if (r13 == null) {
                            ((Htp) jsh.A03.DRE()).A02(contextA08, r11, fbUserSession, threadSummary.A0e, user, threadSummary.A10, parcelableSecondaryDataA00, contextualProfileLoggingData);
                        } else {
                            K3b k3b = (K3b) jsh.A05.DRE();
                            ThreadKey threadKey = threadSummary.A0e;
                            1CW r0 = threadSummary.A10;
                            csz.A0n(fbUserSession);
                            csz.A0h(user);
                            csz.A0j(contextualProfileLoggingData);
                            K3b.A01(contextA08, r11, fbUserSession, r13, K3b.A00(threadKey, user, r0, parcelableSecondaryDataA00, contextualProfileLoggingData), k3b);
                        }
                    } else {
                        jsh.A01(view);
                        function3.invoke(18l.A08(view2), jSx.A01, jSx.A04);
                    }
                }
            }
        } else if (001.A1V(obj)) {
            7Nd r5 = (7Nd) this.A02;
            if (7Nd.A00(r5).A05() == this.A00) {
                7Nd.A00(r5).A07((FbUserSession) this.A01);
            }
        }
        return Unit.INSTANCE;
    }
}
