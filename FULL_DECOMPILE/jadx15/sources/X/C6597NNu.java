package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6597NNu extends Vuw implements Function1 {
    public final /* synthetic */ 1PX $behindCardAlpha;
    public final /* synthetic */ int $cardCount;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ C2439Lc0 $data;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isMediaCovered;
    public final /* synthetic */ boolean $isStackedInstantsLayoutEnabled;
    public final /* synthetic */ boolean $keepMediaExpandedForNux;
    public final /* synthetic */ int $nuxCardCount;
    public final /* synthetic */ int $startIndex;
    public final /* synthetic */ int $tileLengthDp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6597NNu(FbUserSession fbUserSession, 1PX r3, C2439Lc0 c2439Lc0, MigColorScheme migColorScheme, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        super(1);
        this.$cardCount = i;
        this.$data = c2439Lc0;
        this.$startIndex = i2;
        this.$keepMediaExpandedForNux = z;
        this.$isStackedInstantsLayoutEnabled = z2;
        this.$nuxCardCount = i3;
        this.$tileLengthDp = i4;
        this.$isMediaCovered = z3;
        this.$fbUserSession = fbUserSession;
        this.$colorScheme = migColorScheme;
        this.$behindCardAlpha = r3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MLO mloA00;
        float f;
        float f2;
        float f3;
        float f4;
        TjJ c3479Ltj;
        int i;
        2J3 r8 = (2J3) obj;
        csz.A0q(r8, 0);
        for (int i2 = 0; i2 < this.$cardCount; i2++) {
            Lc5 lc5 = (Lc5) QJb.A13(this.$data.A06, this.$startIndex + i2);
            if (lc5 != null) {
                1PX r4 = null;
                if (this.$keepMediaExpandedForNux && this.$isStackedInstantsLayoutEnabled) {
                    mloA00 = AbstractC5014MfN.A00(i2 + this.$nuxCardCount, this.$tileLengthDp, true, true);
                    f = mloA00.A00;
                } else {
                    mloA00 = null;
                    f = C3583LvQ.A0l[(this.$startIndex + i2) % 2];
                }
                if (i2 != 0 || this.$isMediaCovered) {
                    String str = lc5.A07;
                    int i3 = this.$tileLengthDp;
                    String strA0V = 0SF.A0V("close_friends_qs_card_", this.$startIndex + i2);
                    MigColorScheme migColorScheme = this.$colorScheme;
                    if (mloA00 != null) {
                        f2 = mloA00.A03;
                        f3 = mloA00.A04;
                        f4 = mloA00.A01;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                        f4 = 1.0f;
                    }
                    if (i2 != 0 && !this.$keepMediaExpandedForNux) {
                        r4 = this.$behindCardAlpha;
                    }
                    c3479Ltj = new C3479Ltj(null, null, r4, null, migColorScheme, null, str, strA0V, null, f, f2, f3, f4, i3, false);
                    i = this.$cardCount - i2;
                } else {
                    boolean z = false;
                    String str2 = lc5.A09;
                    if (str2 != null && !QJX.A19(str2)) {
                        Uri uriA04 = null;
                        try {
                            uriA04 = 09E.A04(str2);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        if (uriA04 != null) {
                            z = true;
                        }
                    }
                    if (z) {
                        Tzu tzu = TjJ.A0D;
                        FbUserSession fbUserSession = this.$fbUserSession;
                        String str3 = lc5.A05;
                        String str4 = lc5.A09;
                        String str5 = lc5.A08;
                        String str6 = lc5.A07;
                        Integer num = lc5.A02;
                        int i4 = this.$tileLengthDp;
                        MigColorScheme migColorScheme2 = this.$colorScheme;
                        1Rt r0 = 20Y.A0D(1Rt.A02, f);
                        csz.A0q(fbUserSession, 0);
                        csz.A0o(str3);
                        csz.A0k(migColorScheme2);
                        c3479Ltj = new TjJ();
                        c3479Ltj.A01 = fbUserSession;
                        c3479Ltj.A08 = str3;
                        c3479Ltj.A06 = str4;
                        c3479Ltj.A05 = str5;
                        c3479Ltj.A07 = str6;
                        c3479Ltj.A04 = num;
                        c3479Ltj.A00 = i4;
                        c3479Ltj.A03 = migColorScheme2;
                        c3479Ltj.A02 = r0;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        i = this.$cardCount;
                    } else {
                        String str7 = lc5.A07;
                        int i5 = this.$tileLengthDp;
                        String strA0V2 = 0SF.A0V("close_friends_qs_card_", this.$startIndex + i2);
                        MigColorScheme migColorScheme3 = this.$colorScheme;
                        if (mloA00 != null) {
                            f2 = mloA00.A03;
                            f3 = mloA00.A04;
                            f4 = mloA00.A01;
                        } else {
                            f2 = 0.0f;
                            f3 = 0.0f;
                            f4 = 1.0f;
                        }
                        if (i2 != 0) {
                            r4 = this.$behindCardAlpha;
                        }
                        c3479Ltj = new C3479Ltj(null, null, r4, null, migColorScheme3, null, str7, strA0V2, null, f, f2, f3, f4, i5, false);
                        i = this.$cardCount - i2;
                    }
                }
                r8.A00(c3479Ltj, lc5.A06, i);
            }
        }
        return Unit.INSTANCE;
    }
}
