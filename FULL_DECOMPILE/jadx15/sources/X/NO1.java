package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO1 extends Vuw implements Function1 {
    public final /* synthetic */ float $circleInsetDp;
    public final /* synthetic */ float $circlePhotoDp;
    public final /* synthetic */ Function0 $endPhotoWait;
    public final /* synthetic */ int $fill;
    public final /* synthetic */ boolean $isJollybotDrawn;
    public final /* synthetic */ boolean $isVisible;
    public final /* synthetic */ boolean $mayPlay;
    public final /* synthetic */ Function1 $onStillSet;
    public final /* synthetic */ Function1 $onVideoError;
    public final /* synthetic */ E6P $preview;
    public final /* synthetic */ WTq $shownClip;
    public final /* synthetic */ Uri $still;
    public final /* synthetic */ WYl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO1(Uri uri, WTq wTq, WYl wYl, E6P e6p, Function0 function0, Function1 function1, Function1 function2, float f, float f2, int i, boolean z, boolean z2, boolean z3) {
        super(1);
        this.$isJollybotDrawn = z;
        this.$circlePhotoDp = f;
        this.$circleInsetDp = f2;
        this.$still = uri;
        this.$shownClip = wTq;
        this.this$0 = wYl;
        this.$onVideoError = function1;
        this.$onStillSet = function2;
        this.$endPhotoWait = function0;
        this.$preview = e6p;
        this.$isVisible = z2;
        this.$fill = i;
        this.$mayPlay = z3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Uri uri;
        2J3 r4 = (2J3) obj;
        csz.A0q(r4, 0);
        if (this.$isJollybotDrawn) {
            Fv4.A1E(2ZU.A01(2ZT.A0F(r4, 2132479019), 2QL.A0E(Fv7.A0X(1Rt.A02, this.$circlePhotoDp), Fv7.A0w(this.$circleInsetDp))), r4, (String) null, r4.A01);
        }
        Uri uri2 = this.$still;
        if (uri2 != null) {
            WTq wTq = this.$shownClip;
            Uri uri3 = null;
            if (wTq == null || !this.$mayPlay) {
                wTq = null;
            }
            WYl wYl = this.this$0;
            FbUserSession fbUserSession = wYl.A00;
            if (wTq != null) {
                uri3 = wTq.A01;
                uri = wTq.A00;
            } else {
                uri = null;
            }
            Fuk fuk = wYl.A09;
            Function1 function1 = this.$onVideoError;
            Function1 function2 = this.$onStillSet;
            float f = this.$circlePhotoDp;
            1Rt r1 = 2QL.A0E(1Rt.A02, Fv7.A0w(this.$circleInsetDp));
            C4971Mef c4971Mef = MW3.A02;
            csz.A0q(fbUserSession, 0);
            csz.A0o(uri2);
            4HX.A1N(fuk, function1, function2);
            C3439Lt5 c3439Lt5 = new C3439Lt5();
            c3439Lt5.A04 = fbUserSession;
            c3439Lt5.A01 = uri2;
            c3439Lt5.A02 = uri3;
            c3439Lt5.A03 = uri;
            c3439Lt5.A09 = fuk;
            c3439Lt5.A08 = function1;
            c3439Lt5.A07 = function2;
            c3439Lt5.A00 = f;
            c3439Lt5.A05 = r1;
            c3439Lt5.A06 = c4971Mef;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Fv4.A1E(c3439Lt5, r4, "photo", r4.A01);
        }
        if (this.$preview.A07 && this.$isVisible) {
            2JS r22 = 2JS.A04;
            2JR r23 = 2JR.A03;
            20X r2 = 1Rt.A02;
            1Rt r8 = Fv8.A0S(r2, 15);
            long jA0d = 2J6.A0d(3);
            1Rt r3 = 20Y.A0G(2QL.A0I(r8, 1S9.A06(jA0d), 1S9.A06(jA0d)), this.$fill);
            AU4 au4 = AU3.A00;
            AU3 au3 = AU4.A00;
            1Rt r18 = 20Y.A0R(20Y.A0L(r3, au3), "muse_fab_dot");
            WYl wYl2 = this.this$0;
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2IP(20Y.A0L(Fv4.A0U(Fv8.A0S(r2, 11), 2sS.A02, wYl2.A04), au3), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            Fv4.A1E(new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, r22, r23, (5tT) null, (String) null, arrayListA0z, false), r4, (String) null, r4.A01);
        }
        return Unit.INSTANCE;
    }
}
