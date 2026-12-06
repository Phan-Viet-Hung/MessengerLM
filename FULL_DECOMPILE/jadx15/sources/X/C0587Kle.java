package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.banuser.banuserconfirmation.BanUserConfirmationFragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kle, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0587Kle extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0587Kle(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        super(1);
        this.$t = i;
        this.A03 = obj5;
        this.A02 = obj4;
        this.A00 = obj6;
        this.A04 = obj;
        this.A01 = obj2;
        this.A05 = obj3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadKey threadKey;
        switch (this.$t) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                1xf r1 = (1xf) this.A03;
                if (!r1.element) {
                    r1.element = true;
                    ((fum) this.A02).invoke(((1G5) this.A00).element, bool);
                    if (zBooleanValue) {
                        PFL.A00.A00((View) this.A04, (View) null, (8d2) this.A01, ((AQs) this.A05).A06);
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Iyr iyr = (Iyr) this.A05;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                User user = (User) this.A04;
                0YG r4 = (0YG) this.A01;
                ThreadSummary threadSummary = (ThreadSummary) this.A03;
                InterfaceC0809Kpz interfaceC0809Kpz = iyr.A06;
                if (threadSummary != null && (threadKey = threadSummary.A0e) != null) {
                    interfaceC0809Kpz.EZf("ban_user_dialog_open");
                    BanUserConfirmationFragment banUserConfirmationFragmentA03 = BanUserConfirmationFragment.A03(user, threadKey.A04);
                    csz.A0n(r4);
                    banUserConfirmationFragmentA03.A1L(r4, 7Bq.A00(320));
                    if (2mY.A09(threadSummary)) {
                        195.A02(99359);
                        Long lA0q = 4HW.A0q(threadKey);
                        long jA07 = 7Bs.A07(user);
                        csz.A0n(fbUserSession);
                        Biv.A0A(fbUserSession, lA0q, (String) null, Collections.singletonList(Long.valueOf(jA07)), (java.util.Map) null, 71, 2, 35, 9, 1);
                    }
                }
                break;
            default:
                ThreadKey threadKey2 = (ThreadKey) obj;
                csz.A0q(threadKey2, 0);
                Ooc ooc = (Ooc) 1DJ.A06(((JUF) this.A05).A00, 148105);
                Ndq ndq = (Ndq) this.A04;
                P6j p6j = (P6j) this.A00;
                NgE ngE = p6j.A06;
                NdS ndS = p6j.A05;
                int i = p6j.A00;
                int i2 = p6j.A02;
                int i3 = p6j.A01;
                int i4 = p6j.A04;
                String strA03 = Ndt.A00(ndq).A03();
                Object obj2 = this.A03;
                ooc.A00(((OoK) this.A02).A00, threadKey2, ndS, ngE, ndq, (OnW) this.A01, (1BH) null, obj2 != null ? ImmutableList.of(obj2) : null, (Long) null, strA03, i, i2, i3, i4, false, true);
                break;
        }
        return Unit.INSTANCE;
    }
}
