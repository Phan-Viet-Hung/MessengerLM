package X;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3492Ltw extends 1NX {
    public static final CallerContext A0P = CallerContext.A0A("MusicPickerPlaybackButtonAccessoryLayoutCreator");
    public int A00;
    public long A01;
    public ComponentActivity A02;
    public LifecycleCoroutineScope A03;
    public FbUserSession A04;
    public MigColorScheme A05;
    public Note A06;
    public 23E A07;
    public 4ax A08;
    public GDF A09;
    public InterfaceC6737NTf A0A;
    public Hn7 A0B;
    public C2518LdT A0C;
    public Integer A0D;
    public Function0 A0E;
    public Function0 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public Function1 A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    /* JADX WARN: Code duplicated, block: B:36:0x01fa  */
    public 1Jx render(2Gk r83) {
        C3620Lw1 gbm;
        boolean z;
        csz.A0q(r83, 0);
        r83.A09(-1859863866, 0);
        try {
            2np r5 = L75.A00(r83, 148);
            r83.A09(-1859863865, 0);
            2Vu r19 = AbstractC1602L6v.A0X(r83, L75.A04(147));
            r83.A09(-1859863864, 0);
            Function0 function0A11 = Fv3.A11(r83, C1617L7k.A04(this, 134));
            r83.A09(-1859863863, 0);
            Function0 function0A12 = Fv3.A11(r83, C1617L7k.A04(this, 133));
            r83.A09(-1859863862, 0);
            boolean z2 = this.A0M;
            C1664L9f.A04(r83, r5, this, new Object[]{Boolean.valueOf(z2)}, 24);
            20X r18 = Fv3.A0R(r83);
            1Rt r4 = 20Y.A0c(2Jv.A03(20Y.A0b(2H1.A00(r18), true)), false);
            MigColorScheme migColorScheme = this.A05;
            1Rt r72 = L8W.A00(2QR.A04(Fv5.A0X(r4, migColorScheme), L8W.A03(this, 137)), this, 138);
            ArrayList arrayListA0z = 001.A0z();
            18w r6 = 18w.A00(98853);
            if (this.A0L && this.A00 > 1) {
                r6.get();
                if (18k.A1Y(18k.A0Z(this.A04), 36316310724553093L)) {
                    int i = this.A00;
                    long j = this.A01;
                    long j2 = this.A06.A05;
                    Function0 function0 = this.A0F;
                    Function1 function1 = this.A0I;
                    Function1 function2 = this.A0J;
                    Function1 function3 = this.A0H;
                    C3043Lmh c3043Lmh = new C3043Lmh();
                    c3043Lmh.A00 = i;
                    c3043Lmh.A01 = j;
                    c3043Lmh.A02 = j2;
                    c3043Lmh.A03 = function0;
                    c3043Lmh.A05 = function1;
                    c3043Lmh.A06 = function2;
                    c3043Lmh.A04 = function3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3043Lmh);
                }
            }
            FbUserSession fbUserSession = this.A04;
            MigColorScheme migColorScheme2 = this.A05;
            Note note = this.A06;
            arrayListA0z.add(new GaR(fbUserSession, migColorScheme2, note, this.A09, this.A0A, note.A0E, Long.valueOf(note.A04)));
            Note note2 = this.A06;
            if (NoteTypeEnum.A01(note2.A0B) && !note2.A0S) {
                2Qm r7 = 2Qk.A04(r83.A0D, 0);
                r7.A0E();
                r7.A2S(this.A05);
                Fv6.A1Q(r7, 2ZT.A0I(r83, 2132030031));
                r7.A0i(20.0f);
                7Bt.A1M(r7, arrayListA0z);
            }
            FbUserSession fbUserSession2 = this.A04;
            boolean z3 = this.A0N;
            1Rt r62 = 2H1.A0S(20Y.A0c(this.A0C != null ? 2QL.A0Q(r18, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null) : 2H1.A00(r18), false), Fv5.A0r());
            2JR r57 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            MigColorScheme migColorScheme3 = this.A05;
            GDF gdf = this.A09;
            InterfaceC6737NTf interfaceC6737NTf = this.A0A;
            C2518LdT c2518LdT = this.A0C;
            if (c2518LdT != null) {
                User user = gdf.A08;
                Function1 function4 = this.A0K;
                4NT r28 = 4NS.A0N();
                gbm = new C3620Lw1(fbUserSession2, migColorScheme3, c2518LdT, null, user, null, null, r28, r28, L7B.A06(37), L7B.A06(38), null, null, null, null, null, function0A11, null, L82.A01(14), L82.A01(15), function4, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, true, false, true, false, false);
            } else {
                gbm = new Gbm(this.A03, fbUserSession2, (1i4) null, (1Rt) null, migColorScheme3, this.A06, (NotePromptResponse) null, gdf, interfaceC6737NTf, this.A0D, function0A11, function0A12, this.A0E, Integer.MAX_VALUE, true, z2, false, false);
            }
            arrayListA0z2.add(gbm);
            if (z3) {
                Note note3 = this.A06;
                String strValueOf = String.valueOf(note3.A09);
                1Rt r3 = AbstractC1603L6w.A0G(r18);
                1PS r11 = r83.A0D;
                1Rt r51 = 2QL.A08(r3, Fv7.A0x(C5284MlB.A00(r11.A0B)));
                ArrayList arrayListA0z3 = 001.A0z();
                MigColorScheme migColorScheme4 = this.A05;
                if (z2) {
                    z = 4HX.A1X(r19);
                }
                C6565NMn c6565NMnA00 = C6565NMn.A00(this, 20, z2);
                csz.A0q(migColorScheme4, 0);
                C3658Lwe c3658Lwe = new C3658Lwe();
                c3658Lwe.A01 = migColorScheme4;
                c3658Lwe.A04 = z;
                c3658Lwe.A00 = 30000;
                c3658Lwe.A02 = null;
                c3658Lwe.A03 = c6565NMnA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c3658Lwe);
                if (z2 && !4HX.A1X(r19)) {
                    C1821LGn c1821LGnA0G = AbstractC5347Mmr.A0G(r11);
                    c1821LGnA0G.A01 = EnumC4155MDz.A02;
                    c1821LGnA0G.A0O(2ZX.A02);
                    c1821LGnA0G.AAd(2JS.A04);
                    LH3.A09(A0P, c1821LGnA0G, arrayListA0z3);
                }
                arrayListA0z2.add(new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r57, (5tT) null, (String) null, arrayListA0z3, false));
                if (z2) {
                    String str = note3.A0H;
                    String str2 = note3.A0G;
                    long j3 = note3.A08;
                    M2N m2n = new M2N(1, fbUserSession2, r19, this);
                    PlayerOrigin playerOrigin = PlayerOrigin.A0O;
                    csz.A0f(str);
                    csz.A0g(str2);
                    C3105Lnh c3105Lnh = new C3105Lnh();
                    c3105Lnh.A02 = fbUserSession2;
                    c3105Lnh.A07 = strValueOf;
                    c3105Lnh.A06 = str;
                    c3105Lnh.A05 = str2;
                    c3105Lnh.A01 = j3;
                    c3105Lnh.A00 = 30000L;
                    c3105Lnh.A03 = playerOrigin;
                    c3105Lnh.A08 = true;
                    c3105Lnh.A04 = m2n;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3105Lnh);
                }
            }
            arrayListA0z.add(new 2IP(r62, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r57, (5tT) null, (String) null, arrayListA0z2, false));
            boolean z4 = this.A0O;
            if (z4) {
                Note note4 = this.A06;
                GDF gdf2 = this.A09;
                ComponentActivity componentActivity = this.A02;
                LifecycleCoroutineScope lifecycleScope = componentActivity != null ? LifecycleOwnerKt.getLifecycleScope(componentActivity) : null;
                Hn7 hn7 = this.A0B;
                csz.A0f(note4);
                csz.A0g(gdf2);
                C3042Lmg c3042Lmg = new C3042Lmg();
                c3042Lmg.A01 = fbUserSession2;
                c3042Lmg.A02 = migColorScheme;
                c3042Lmg.A03 = note4;
                c3042Lmg.A04 = gdf2;
                c3042Lmg.A00 = lifecycleScope;
                c3042Lmg.A06 = z4;
                c3042Lmg.A05 = hn7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3042Lmg);
            }
            return new 2IP(r72, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r83.A07();
            throw th;
        }
    }
}
