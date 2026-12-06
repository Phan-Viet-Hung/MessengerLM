package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.text.BidiFormatter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMU extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMU(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        super(0);
        this.$t = i;
        this.A04 = obj2;
        this.A01 = obj5;
        this.A05 = obj6;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A00 = obj;
    }

    public static void A00(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append(" · ");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:101:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:104:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:107:0x0310 A[LOOP:5: B:105:0x030a->B:107:0x0310, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x031b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0328 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x032a  */
    /* JADX WARN: Code duplicated, block: B:112:0x032d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0346  */
    /* JADX WARN: Code duplicated, block: B:117:0x034d  */
    /* JADX WARN: Code duplicated, block: B:122:0x035f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0365  */
    /* JADX WARN: Code duplicated, block: B:125:0x036d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0375  */
    /* JADX WARN: Code duplicated, block: B:128:0x0378 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x037a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0382  */
    /* JADX WARN: Code duplicated, block: B:133:0x039a  */
    /* JADX WARN: Code duplicated, block: B:135:0x039e  */
    /* JADX WARN: Code duplicated, block: B:140:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:145:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:147:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:152:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:153:0x040d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0411  */
    /* JADX WARN: Code duplicated, block: B:157:0x0415  */
    /* JADX WARN: Code duplicated, block: B:160:0x0436 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x045c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0460  */
    /* JADX WARN: Code duplicated, block: B:167:0x0468  */
    /* JADX WARN: Code duplicated, block: B:168:0x0470  */
    /* JADX WARN: Code duplicated, block: B:169:0x0478  */
    /* JADX WARN: Code duplicated, block: B:170:0x047b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0485  */
    /* JADX WARN: Code duplicated, block: B:174:0x0489  */
    /* JADX WARN: Code duplicated, block: B:175:0x048c  */
    /* JADX WARN: Code duplicated, block: B:176:0x048e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0492  */
    /* JADX WARN: Code duplicated, block: B:180:0x0496 A[PHI: r1
      0x0496: PHI (r1v208 java.lang.Double) = (r1v177 java.lang.Double), (r1v209 java.lang.Double) binds: [B:179:0x0494, B:177:0x0490] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x049a A[PHI: r1
      0x049a: PHI (r1v207 java.lang.Double) = (r1v177 java.lang.Double), (r1v208 java.lang.Double) binds: [B:179:0x0494, B:181:0x0498] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x049e  */
    /* JADX WARN: Code duplicated, block: B:187:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:189:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:191:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:195:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:198:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:200:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:203:0x050e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0528  */
    /* JADX WARN: Code duplicated, block: B:208:0x0534 A[PHI: r15
      0x0534: PHI (r15v5 boolean) = (r15v4 boolean), (r15v8 boolean) binds: [B:205:0x0526, B:207:0x0532] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:210:0x0538  */
    /* JADX WARN: Code duplicated, block: B:211:0x053a  */
    /* JADX WARN: Code duplicated, block: B:213:0x053e  */
    /* JADX WARN: Code duplicated, block: B:215:0x054d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0565  */
    /* JADX WARN: Code duplicated, block: B:228:0x0583 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x0585  */
    /* JADX WARN: Code duplicated, block: B:230:0x0596  */
    /* JADX WARN: Code duplicated, block: B:233:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:238:0x05d6 A[LOOP:7: B:236:0x05d0->B:238:0x05d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:240:0x05df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:242:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:243:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:244:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:245:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:246:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:247:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:248:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:251:0x0609  */
    /* JADX WARN: Code duplicated, block: B:254:0x0613  */
    /* JADX WARN: Code duplicated, block: B:271:0x064c  */
    /* JADX WARN: Code duplicated, block: B:287:0x0694  */
    /* JADX WARN: Code duplicated, block: B:289:0x0698  */
    /* JADX WARN: Code duplicated, block: B:290:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:291:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:293:0x06b5 A[PHI: r0 r1
      0x06b5: PHI (r0v141 java.lang.Integer) = (r0v183 java.lang.Integer), (r0v184 java.lang.Integer) binds: [B:183:0x049c, B:181:0x0498] A[DONT_GENERATE, DONT_INLINE]
      0x06b5: PHI (r1v178 java.lang.Double) = (r1v207 java.lang.Double), (r1v208 java.lang.Double) binds: [B:183:0x049c, B:181:0x0498] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:309:0x0756  */
    /* JADX WARN: Code duplicated, block: B:311:0x075a A[PHI: r36
      0x075a: PHI (r36v5 boolean) = (r36v0 boolean), (r36v6 boolean) binds: [B:310:0x0758, B:308:0x0754] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:315:0x0766  */
    /* JADX WARN: Code duplicated, block: B:317:0x0770  */
    /* JADX WARN: Code duplicated, block: B:320:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:323:0x0822  */
    /* JADX WARN: Code duplicated, block: B:325:0x0827  */
    /* JADX WARN: Code duplicated, block: B:327:0x082b  */
    /* JADX WARN: Code duplicated, block: B:330:0x084a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:338:0x087a A[LOOP:9: B:336:0x0874->B:338:0x087a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:339:0x087e  */
    /* JADX WARN: Code duplicated, block: B:341:0x0887  */
    /* JADX WARN: Code duplicated, block: B:343:0x089d  */
    /* JADX WARN: Code duplicated, block: B:345:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:350:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:353:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:355:0x08df  */
    /* JADX WARN: Code duplicated, block: B:357:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:360:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:361:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:362:0x090e  */
    /* JADX WARN: Code duplicated, block: B:363:0x0911  */
    /* JADX WARN: Code duplicated, block: B:365:0x091b  */
    /* JADX WARN: Code duplicated, block: B:367:0x091f  */
    /* JADX WARN: Code duplicated, block: B:382:0x098b A[PHI: r6
      0x098b: PHI (r6v18 java.lang.String) = (r6v16 java.lang.String), (r6v19 java.lang.String), (r6v19 java.lang.String) binds: [B:394:0x09c1, B:379:0x0983, B:381:0x0989] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:395:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x018f  */
    /* JADX WARN: Code duplicated, block: B:520:0x0691 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:0x061e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:529:0x0648 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x060d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0193 A[PHI: r39
      0x0193: PHI (r39v7 boolean) = (r39v2 boolean), (r39v8 boolean) binds: [B:52:0x0191, B:50:0x018d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:543:0x060d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x019f  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0252  */
    /* JADX WARN: Code duplicated, block: B:71:0x0258  */
    /* JADX WARN: Code duplicated, block: B:74:0x0292  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:82:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:89:0x02c1 A[LOOP:4: B:87:0x02bb->B:89:0x02c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x02e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:94:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f2  */
    /* JADX WARN: Failed to find 'out' block for switch in B:223:0x0572. Please report as an issue. */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        int i;
        2Vu r1;
        int i2;
        Object obj;
        String str;
        List list;
        List list2;
        boolean z;
        boolean z2;
        MQ6 mq6;
        String str2;
        ArrayList arrayListA0z;
        String str3;
        TextUtils.TruncateAt truncateAt;
        1QN r25;
        1RT r27;
        GqK gqK;
        boolean z3;
        CharSequence charSequenceA01;
        ArrayList arrayListA0z2;
        SpannableStringBuilder spannableStringBuilderA0A;
        String str4;
        C3489Ltt c3489Ltt;
        Integer num;
        02y r3;
        String strA03;
        Iterator it;
        MGY mgy;
        MGV mgv;
        long jA06;
        02y r2;
        C5144Mhj c5144Mhj;
        MQ6 mq7;
        List list3;
        boolean z4;
        boolean z5;
        MQ6 mq8;
        String str5;
        float fA02;
        float fA03;
        long jA03;
        1Rt r0;
        ArrayList arrayListA0z3;
        Function0 function0;
        MGV mgv2;
        String str6;
        TextUtils.TruncateAt truncateAt2;
        1QN r28;
        1RT r30;
        GqK gqK2;
        Double d;
        Integer num2;
        String strA04;
        String str7;
        ArrayList arrayListA0z4;
        boolean zA1V;
        ArrayList arrayListA0z5;
        Integer num3;
        String strA0I;
        MGY mgy2;
        Iterator it2;
        String strA05;
        String strA0z;
        SpannableStringBuilder spannableStringBuilderA0A2;
        int iA0V;
        MGV mgv3;
        String str8;
        TimeZone timeZone;
        Calendar calendar;
        MCM mcm;
        List list4;
        Iterator it3;
        Object next;
        C4381MNi c4381MNi;
        C4382MNj c4382MNj;
        String str9;
        C4382MNj c4382MNj2;
        C4382MNj c4382MNj3;
        Integer numA04;
        SpannableStringBuilder spannableStringBuilder;
        MGV mgv4;
        boolean zA1W;
        C5144Mhj c5144Mhj2;
        CharSequence charSequenceA02;
        MGY mgy3;
        MGV mgv5;
        long jA07;
        QJa qJaA0C;
        02y r4;
        C3489Ltt c3489Ltt2;
        SpannableStringBuilder spannableStringBuilderA0A3;
        String str10;
        Integer num4;
        02y r5;
        String strA06;
        boolean z6;
        Iterator it4;
        SpannableStringBuilder spannableStringBuilder2;
        CharSequence charSequenceA03;
        Integer num5;
        02y r6;
        String str11;
        String strA07;
        Integer num6;
        String strA08;
        String str12;
        02y r7;
        ArrayList arrayListA0z6;
        Iterator it5;
        CharSequence charSequenceA00;
        C5144Mhj c5144Mhj3;
        String str13;
        MQ6 mq9;
        2Vu r8;
        long jA04;
        int[] iArr;
        LithoScrollView lithoScrollView;
        Animator animatorA07;
        switch (this.$t) {
            case 0:
                C3545Luo c3545Luo = (C3545Luo) this.A05;
                2Vu r12 = (2Vu) this.A01;
                NNX nnx = new NNX(4, this.A00, r12, this.A04, c3545Luo, this.A02, this.A03);
                ConcurrentHashMap concurrentHashMap = C3545Luo.A07;
                Long l = c3545Luo.A04;
                if (l != null) {
                    Rih.A00.A00(c3545Luo.A00, l, c3545Luo.A05, new C6616NOn(r12, (Function1) nnx, 39));
                } else {
                    1bk r9 = c3545Luo.A01;
                    if (r9 == null) {
                        r9 = new 1bk((1bk) null, (Integer) null, c3545Luo.A05, (String) null, (String) null, (DefaultConstructorMarker) null, 30, 54);
                    }
                    nnx.invoke(r9);
                }
                return C1629L7w.A00(c3545Luo, 24);
            case TonePalette.NEUTRAL /* 1 */:
                Set set = (Set) Fv3.A0w(this.A04);
                List<Ulg> list5 = (List) this.A00;
                boolean z7 = list5 instanceof Collection;
                int i3 = 0;
                if (z7 && list5.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it6 = list5.iterator();
                    i = 0;
                    while (it6.hasNext()) {
                        if (((Ulg) it6.next()).A0E() && (i = i + 1) < 0) {
                            3Bc.A0K();
                            throw 0S4.createAndThrow();
                        }
                    }
                }
                if (set != null) {
                    AbstractC1600L6t.A1T((2np) this.A05, i);
                    if (!z7 || !list5.isEmpty()) {
                        for (Ulg ulg : list5) {
                            if (ulg.A0E() && !set.contains(ulg.A0A()) && (i3 = i3 + 1) < 0) {
                                3Bc.A0K();
                                throw 0S4.createAndThrow();
                            }
                        }
                    }
                    L88.A00((2Vu) this.A01, i3, 0);
                    if (i3 <= 0) {
                        return null;
                    }
                    r1 = (2Vu) this.A02;
                    i2 = 45;
                } else {
                    if (((WVr) this.A03).A02) {
                        return null;
                    }
                    2np r10 = (2np) this.A05;
                    int iA0C = i - AbstractC1602L6v.A0C(r10);
                    i3 = AbstractC1602L6v.A0C(r10) > 0 ? 1 : 0;
                    AbstractC1600L6t.A1T(r10, i);
                    if (i3 == 0 || iA0C <= 0) {
                        return null;
                    }
                    L88.A00((2Vu) this.A01, iA0C, 1);
                    r1 = (2Vu) this.A02;
                    i2 = 46;
                }
                C6608NOf.A02(r1, i2);
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((62i) this.A01).A07(C6608NOf.A01(57));
                1G5 r11 = (1G5) this.A05;
                RecyclerView recyclerView = (RecyclerView) r11.element;
                if (recyclerView != null) {
                    recyclerView.A1L((9S6) this.A04);
                    ((PB6) this.A00).A01(recyclerView);
                }
                r11.element = null;
                C4628MXc c4628MXc = ((LEM) this.A04).A00;
                c4628MXc.A01 = false;
                c4628MXc.A00 = null;
                AbstractC1600L6t.A1X(this.A02, null);
                2np r13 = (2np) this.A03;
                AbstractC1600L6t.A1T(r13, AbstractC1602L6v.A0C(r13) + 1);
                break;
            case 3:
                2np r14 = (2np) this.A01;
                r14.A03(1G9.A05(new NIC(this.A02, this.A03, this.A05, null, 17), (5zU) this.A00));
                return Fv3.A0K(new C6569NMr(r14, (2np) this.A04, 110));
            case 4:
                20X r15 = 1Rt.A02;
                long jA0G = 2J6.A0G();
                1Rt r17 = 2QL.A0Q(2H1.A0p(r15, 1S9.A06(jA0G), 1S9.A06(jA0G), Fv6.A0u(52)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                C5112MhC c5112MhC = (C5112MhC) this.A02;
                C3178Los c3178Los = (C3178Los) this.A05;
                MEF mef = (MEF) this.A04;
                1Jx r16 = (1Jx) this.A03;
                1Jx r18 = (1Jx) this.A00;
                1Jx r19 = (1Jx) this.A01;
                ArrayList arrayListA0z7 = 001.A0z();
                if (c5112MhC.A00.equals(C4038M9j.A00)) {
                    arrayListA0z7.add(new C3203LpH());
                } else {
                    1Rt r20 = C3602Lvj.A0I;
                    FbUserSession fbUserSession = c3178Los.A03;
                    Function0 function1 = c3178Los.A08;
                    1X3 r21 = c3178Los.A0E;
                    fum fumVar = c3178Los.A0D;
                    L75 l75A04 = L75.A04(54);
                    InterfaceC6738NTg interfaceC6738NTg = c3178Los.A06;
                    boolean z8 = c3178Los.A0G;
                    62i r22 = c3178Los.A04;
                    9S6 r110 = c3178Los.A02;
                    1Rt r23 = mef == MEF.A03 ? 2H1.A0j(r15, Fv6.A0u(84), Fv5.A0l()) : C3602Lvj.A0I;
                    Function0 function2 = c3178Los.A09;
                    int i4 = c3178Los.A01;
                    csz.A0n(fbUserSession);
                    4HX.A1N(function1, r21, fumVar);
                    csz.A0l(interfaceC6738NTg);
                    csz.A0q(function2, 14);
                    C3602Lvj c3602Lvj = new C3602Lvj();
                    c3602Lvj.A08 = fbUserSession;
                    c3602Lvj.A0B = mef;
                    c3602Lvj.A04 = r16;
                    c3602Lvj.A0A = c5112MhC;
                    c3602Lvj.A0D = function1;
                    c3602Lvj.A0G = r21;
                    c3602Lvj.A0F = fumVar;
                    c3602Lvj.A0C = l75A04;
                    c3602Lvj.A09 = interfaceC6738NTg;
                    c3602Lvj.A0H = z8;
                    c3602Lvj.A07 = r22;
                    c3602Lvj.A01 = r110;
                    c3602Lvj.A02 = null;
                    c3602Lvj.A06 = r23;
                    c3602Lvj.A0E = function2;
                    c3602Lvj.A05 = r18;
                    c3602Lvj.A03 = r19;
                    c3602Lvj.A00 = i4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z7.add(c3602Lvj);
                }
                return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
            case 5:
                2np r24 = (2np) this.A01;
                if (!Fv7.A1a(r24)) {
                    2Vu r26 = (2Vu) this.A02;
                    if (!4HX.A1X(r26)) {
                        r24.A03(true);
                        2Vu r29 = (2Vu) this.A00;
                        r29.A02(true);
                        C3636LwI c3636LwI = (C3636LwI) this.A05;
                        C3636LwI.A0A(c3636LwI, (YYM) this.A03, true);
                        C1664L9f c1664L9fA03 = C1664L9f.A03(4HW.A1B(false), new C1664L9f(r29, r26, 17), 14);
                        Handler handlerA07 = 001.A07();
                        RunnableC6254N8h runnableC6254N8h = new RunnableC6254N8h(c1664L9fA03);
                        handlerA07.postDelayed(runnableC6254N8h, 10000L);
                        190.A03(115726);
                        FbUserSession fbUserSession2 = c3636LwI.A00;
                        MYC myc = new MYC(handlerA07, runnableC6254N8h, c1664L9fA03);
                        csz.A0q(fbUserSession2, 0);
                        1JE.A0G(new L8T(myc, 7), 7Bt.A0k(1cj.A00(7Br.A0Q(), new 1cl(C2206LVv.class, "ThreadsFbInstallScreenZarAcknowledgeMutation", (String) null, (String) null, "fbandroid", NK1.A00, -453217640, 0, 1871944550L, 1871944550L, false)), fbUserSession2), 4HX.A0t());
                    }
                }
                break;
            case 6:
                87H.A03((Handler) this.A04, (2np) this.A03, (2np) this.A01, (2np) this.A00, (2np) this.A02);
                break;
            case 7:
                ((C5842MwQ) this.A05).E8I((View) this.A04, (2lG) this.A00, (8eU) this.A03, (MsgrNoteEntryPoint) this.A01, (FbUserSession) this.A02);
                break;
            case 8:
                if (!Fv7.A1a((2np) this.A01) || Fv7.A1a((2np) this.A02) || Fv4.A0k(this.A04) != null) {
                    return null;
                }
                C3170Lok c3170Lok = (C3170Lok) this.A05;
                if (csz.areEqual(c3170Lok.A05, Fv4.A0k(this.A00))) {
                    return null;
                }
                ((Function1) this.A03).invoke(c3170Lok.A05);
                return null;
            case 9:
                2Vu r31 = (2Vu) this.A03;
                2Vu r32 = (2Vu) this.A02;
                C1664L9f c1664L9f = new C1664L9f(r31, r32, 126);
                1PS r33 = ((2Gk) this.A04).A0D;
                Object objA0L = r33.A0L(C4364MMq.class);
                if (objA0L == null) {
                    throw 001.A0Q("Required value was null.");
                }
                C4364MMq c4364MMq = (C4364MMq) objA0L;
                Object objA0L2 = r33.A0L(C6025MzZ.class);
                if (objA0L2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                L7G l7gA03 = L7G.A03(r31, 145);
                L7G l7gA04 = L7G.A03(c1664L9f, 146);
                L8U l8uA00 = L8U.A00(objA0L2, this.A00, r32, c1664L9f, 44);
                C5283MlA c5283MlA = (C5283MlA) this.A01;
                csz.A0h(c5283MlA);
                C5090Mgp c5090Mgp = new C5090Mgp();
                c5090Mgp.A02 = c4364MMq;
                c5090Mgp.A03 = l7gA03;
                c5090Mgp.A04 = l7gA04;
                c5090Mgp.A05 = l8uA00;
                c5090Mgp.A01 = c5283MlA;
                c5090Mgp.A00 = new SettableFuture();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5090Mgp;
            case 10:
                C5283MlA c5283MlA2 = (C5283MlA) this.A02;
                C5283MlA.A01(c5283MlA2, "login_home_page_shown");
                QuickPerformanceLogger quickPerformanceLoggerAsU = 7sI.A00.AsU();
                quickPerformanceLoggerAsU.markerAnnotate(896612552, "landing_page", "NATIVE_LOGIN_FORM");
                quickPerformanceLoggerAsU.markerPoint(896612552, "launching_native_login_screen_end");
                quickPerformanceLoggerAsU.markerEnd(896612552, (short) 2);
                ((C2872Ljw) this.A05).A01.run();
                C5090Mgp c5090Mgp2 = (C5090Mgp) this.A00;
                Context context = (Context) this.A01;
                csz.A0n(context);
                001.A07().post(new RunnableC6316NAr(context, c5090Mgp2));
                2Gk r34 = (2Gk) this.A04;
                Object obj2 = this.A03;
                MSo.A00(r34, c5283MlA2, c5090Mgp2, "NATIVE_LOGIN_FORM", L7G.A03(obj2, 147), L7G.A03(obj2, 148));
                break;
            case 11:
                Object obj3 = this.A00;
                NRZ nrz = (NRZ) this.A01;
                Function1 function3 = (Function1) this.A05;
                Function1 function4 = (Function1) this.A04;
                Function0 function5 = (Function0) this.A03;
                Function0 function6 = (Function0) this.A02;
                7Bs.A17(0, obj3, function3, function4);
                csz.A0h(function5);
                csz.A0i(function6);
                C4008M8f c4008M8f = new C4008M8f();
                HqE.A0x(c4008M8f, "fragment_props", obj3);
                c4008M8f.A05 = function3;
                c4008M8f.A04 = function4;
                c4008M8f.A02 = function6;
                c4008M8f.A03 = function5;
                c4008M8f.A01 = nrz;
                AbstractC5301Mlw.A00 = c4008M8f;
                return c4008M8f;
            case 12:
                2Vu r35 = (2Vu) this.A04;
                if (4HX.A1X(r35)) {
                    2Vu r36 = (2Vu) this.A01;
                    SpotlightItem spotlightItem = (SpotlightItem) r36.getValue();
                    Function1 function7 = ((C3110Lnm) this.A05).A05;
                    if (spotlightItem != null) {
                        int iA04 = Fv7.A04((2Vu) this.A00);
                        int iA05 = Fv7.A04((2Vu) this.A02);
                        ImagineSuggestion imagineSuggestion = (ImagineSuggestion) QJb.A0y(spotlightItem.A02);
                        boolean zA1W2 = 001.A1W(imagineSuggestion != null ? imagineSuggestion.A03 : null, MC4.MEMU);
                        N21 n21 = new N21();
                        n21.A02 = spotlightItem;
                        n21.A00 = iA04;
                        n21.A01 = iA05;
                        n21.A03 = zA1W2;
                        obj = n21;
                    } else {
                        String str14 = (String) Fv3.A0w(this.A03);
                        if (str14 == null) {
                            str14 = "";
                        }
                        N1z n1z = new N1z();
                        n1z.A00 = str14;
                        obj = n1z;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function7.invoke(obj);
                    L82.A02((2Vu) this.A03, 145);
                    L82.A02(r36, 146);
                    L82.A02(r35, 147);
                }
                return C6567NMp.A00(159);
            case 13:
                Object obj4 = this.A05;
                Function1 function8 = (Function1) this.A04;
                Function1 function9 = (Function1) this.A03;
                C6558NMg c6558NMgA02 = C6558NMg.A02(this.A02, 146);
                NRZ nrz2 = (NRZ) this.A00;
                Function0 function10 = (Function0) this.A01;
                18n.A19(obj4, function8);
                csz.A0f(function9);
                C3969M6n c3969M6n = new C3969M6n();
                HqE.A0x(c3969M6n, "fragment_props", obj4);
                c3969M6n.A04 = function8;
                c3969M6n.A03 = function9;
                c3969M6n.A02 = c6558NMgA02;
                ((M8N) c3969M6n).A00 = nrz2;
                c3969M6n.A01 = function10;
                return c3969M6n;
            case 14:
                3Bf r37 = (Yoq) this.A02;
                Boolean boolA0M = 001.A0M();
                if (3Bf.A00(boolA0M, 001.A0L(), r37)) {
                    N65 n65 = (N65) ((InterfaceC6732NTa) this.A01);
                    Integer num7 = n65.A00;
                    if (num7 == 0Rv.A00) {
                        csz.A0n(n65);
                        str = n65.A02;
                        if (str == null || QJX.A19(str) || ((list = n65.A04) != null && !list.isEmpty())) {
                            C5058MgE c5058MgE = C5058MgE.A00;
                            Context context2 = (Context) this.A00;
                            C6407NEf c6407NEf = (C6407NEf) this.A05;
                            c5058MgE.A00(context2, c6407NEf.A00, (N52) this.A03, c6407NEf.A03, n65);
                        } else {
                            AbstractC1601L6u.A1D((Context) this.A00, ((C6407NEf) this.A05).A00, C5219Mjx.A00, this.A04, str);
                            Dhh.A1I((Yoq) ((N52) this.A03).A00, boolA0M);
                        }
                    } else {
                        str = n65.A02;
                        if (str == null || QJX.A19(str) || num7 == 0Rv.A0Y || num7 == 0Rv.A0j || num7 == 0Rv.A0u || num7 == 0Rv.A15) {
                            C5058MgE c5058MgE2 = C5058MgE.A00;
                            Context context3 = (Context) this.A00;
                            C6407NEf c6407NEf2 = (C6407NEf) this.A05;
                            c5058MgE2.A00(context3, c6407NEf2.A00, (N52) this.A03, c6407NEf2.A03, n65);
                        } else {
                            AbstractC1601L6u.A1D((Context) this.A00, ((C6407NEf) this.A05).A00, C5219Mjx.A00, this.A04, str);
                            Dhh.A1I((Yoq) ((N52) this.A03).A00, boolA0M);
                        }
                    }
                }
                break;
            case 15:
                2JS r49 = 2JS.A04;
                20X r111 = 1Rt.A02;
                Float fA0d = 7Bs.A0d();
                1Rt r44 = 2QL.A0Q(r111, (1S9) null, fA0d, (Float) null, (Float) null);
                Object obj5 = this.A05;
                65P r38 = (65P) this.A04;
                C4843Mca c4843Mca = (C4843Mca) this.A02;
                C4849Mcg c4849Mcg = (C4849Mcg) this.A03;
                2Vu r39 = (2Vu) this.A01;
                2Vu r40 = (2Vu) this.A00;
                ArrayList arrayListA0z8 = 001.A0z();
                String str15 = c4843Mca.A0B;
                int i5 = c4843Mca.A00;
                String str16 = c4843Mca.A0C;
                boolean z9 = c4843Mca.A0J;
                if (c4849Mcg == null || (list2 = c4849Mcg.A0h) == null) {
                    list2 = QJa.A00;
                }
                ArrayList arrayListA0z9 = 001.A0z();
                for (Object obj6 : list2) {
                    Dhi.A1B(((MQ6) obj6).A03, obj6, "image", arrayListA0z9);
                }
                if (str15 == null) {
                    z = false;
                    if (str15 != null) {
                        z2 = true;
                        if (!AbstractC1602L6v.A1Y(r40, str15)) {
                        }
                    }
                    if (z) {
                        mq7 = (MQ6) QJb.A13(arrayListA0z9, 1);
                        if (mq7 != null) {
                            str2 = mq7.A04;
                        } else {
                            str2 = null;
                        }
                    } else {
                        mq6 = (MQ6) QJb.A13(arrayListA0z9, 0);
                        if (mq6 != null) {
                            str2 = str16;
                        } else {
                            str2 = str16;
                        }
                    }
                    int iA06 = AbstractC5346Mmq.A06(r38, MGY.A2j, null);
                    float fA04 = AbstractC5346Mmq.A02(r38, MGW.A0S);
                    long jA08 = AbstractC5346Mmq.A07(r38, MGT.A0C);
                    float fFzs = r38.Fzs(jA08);
                    long jA05 = Fv3.A03(fA04);
                    arrayListA0z8.add(new C3322LrC(20Y.A0G(2H1.A09(2QL.A0Q(2H1.A0E(r111, jA05), (1S9) null, (Float) null, ANR.A0i(), (Float) null), jA05), iA06), null, new NM0(r38, r39, r40, c4849Mcg, obj5, arrayListA0z9, str2, str15, fA04, fFzs, i5, 0, z9, z2, z), jA08));
                    1Rt r51 = 2H1.A0T(2QL.A0Q(r111, (1S9) null, fA0d, (Float) null, (Float) null), AbstractC5346Mmq.A0K(r38, MGX.A0I));
                    2JR r56 = 2JR.A03;
                    arrayListA0z = 001.A0z();
                    MGY mgy4 = MGY.A2d;
                    MGV mgv6 = MGV.A0O;
                    str3 = c4843Mca.A0E;
                    if (str3 == null) {
                        str3 = "";
                    }
                    truncateAt = TextUtils.TruncateAt.END;
                    r25 = 1QN.A07;
                    r27 = 1RT.A03;
                    gqK = GqK.A00;
                    arrayListA0z.add(new C3489Ltt(truncateAt, null, null, r25, null, r27, mgy4, mgv6, gqK, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    if (c4843Mca.A05 != 0Rv.A01) {
                        z3 = false;
                        if (AbstractC5346Mmq.A0P(r38, MGU.A0F)) {
                            arrayListA0z2 = 001.A0z();
                            spannableStringBuilderA0A = Fv3.A0A(C5337Mmh.A01(c4849Mcg, 18m.A00(Fv3.A05(r38)), false));
                            if (c4849Mcg != null) {
                                num = c4849Mcg.A0E;
                                if (num != null) {
                                    A00(spannableStringBuilderA0A);
                                    spannableStringBuilderA0A.append((CharSequence) strA03);
                                }
                                r3 = C5337Mmh.A08(r38, c4849Mcg);
                                if (r3 != null) {
                                    SpannableStringBuilder spannableStringBuilderA00 = C5337Mmh.A00("", (String) r3.first, null, AbstractC1602L6v.A0D(r3));
                                    A00(spannableStringBuilderA0A);
                                    spannableStringBuilderA0A.append((CharSequence) spannableStringBuilderA00);
                                }
                            }
                            if (spannableStringBuilderA0A.length() > 0) {
                                arrayListA0z2.add(new C3489Ltt(truncateAt, null, null, r25, null, r27, MGY.A2p, MGV.A0N, gqK, spannableStringBuilderA0A, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                            }
                            if (c4849Mcg != null) {
                                str4 = "";
                            } else {
                                str4 = "";
                            }
                            if (str4.length() > 0) {
                                c3489Ltt = new C3489Ltt(truncateAt, null, null, r25, null, r27, MGY.A3U, MGV.A0N, gqK, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                                arrayListA0z2.add(c3489Ltt);
                            }
                        } else {
                            charSequenceA01 = C5337Mmh.A01(c4849Mcg, 18m.A00(Fv3.A05(r38)), AbstractC5346Mmq.A0P(r38, MGU.A0E));
                        }
                        it = arrayListA0z2.iterator();
                        while (it.hasNext()) {
                            Fv7.A1Y(arrayListA0z, it);
                        }
                        arrayListA0z8.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r56, (5tT) null, (String) null, arrayListA0z, false));
                        return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
                    }
                    z3 = true;
                    c5144Mhj = c4843Mca.A01;
                    if (c5144Mhj != null) {
                        charSequenceA01 = "";
                    } else {
                        charSequenceA01 = "";
                    }
                    mgy = MGY.A2p;
                    mgv = MGV.A05;
                    jA06 = 2J6.A06();
                    arrayListA0z2 = 3Bc.A0C(new 1Jx[]{new C3489Ltt(truncateAt, null, Fv6.A0R(r111, jA06), r25, null, r27, mgy, mgv, gqK, charSequenceA01, null, null, null, null, null, 1, 0, 0, false, false, false, false)});
                    if (!z3) {
                        c3489Ltt = new C3489Ltt(null, null, Fv6.A0R(r111, jA06), r25, null, r27, mgy, mgv, gqK, C5337Mmh.A00("", (String) r2.first, null, AbstractC1602L6v.A0D(r2)), null, null, null, null, null, 1, 0, 0, false, false, false, false);
                        arrayListA0z2.add(c3489Ltt);
                    }
                    it = arrayListA0z2.iterator();
                    while (it.hasNext()) {
                        Fv7.A1Y(arrayListA0z, it);
                    }
                    arrayListA0z8.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r56, (5tT) null, (String) null, arrayListA0z, false));
                    return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
                }
                z = true;
                if (AbstractC1602L6v.A1Y(r39, str15)) {
                    z2 = true;
                    if (!AbstractC1602L6v.A1Y(r40, str15)) {
                    }
                } else {
                    z = false;
                    if (str15 != null) {
                        z2 = true;
                        if (!AbstractC1602L6v.A1Y(r40, str15)) {
                        }
                    }
                }
                if (z) {
                    mq7 = (MQ6) QJb.A13(arrayListA0z9, 1);
                    if (mq7 != null) {
                        str2 = mq7.A04;
                    } else {
                        str2 = null;
                    }
                } else {
                    mq6 = (MQ6) QJb.A13(arrayListA0z9, 0);
                    if (mq6 != null || (str2 = mq6.A04) == null) {
                        str2 = str16;
                    }
                }
                int iA07 = AbstractC5346Mmq.A06(r38, MGY.A2j, null);
                float fA05 = AbstractC5346Mmq.A02(r38, MGW.A0S);
                long jA09 = AbstractC5346Mmq.A07(r38, MGT.A0C);
                float fFzs2 = r38.Fzs(jA09);
                long jA010 = Fv3.A03(fA05);
                arrayListA0z8.add(new C3322LrC(20Y.A0G(2H1.A09(2QL.A0Q(2H1.A0E(r111, jA010), (1S9) null, (Float) null, ANR.A0i(), (Float) null), jA010), iA07), null, new NM0(r38, r39, r40, c4849Mcg, obj5, arrayListA0z9, str2, str15, fA05, fFzs2, i5, 0, z9, z2, z), jA09));
                1Rt r52 = 2H1.A0T(2QL.A0Q(r111, (1S9) null, fA0d, (Float) null, (Float) null), AbstractC5346Mmq.A0K(r38, MGX.A0I));
                2JR r57 = 2JR.A03;
                arrayListA0z = 001.A0z();
                MGY mgy5 = MGY.A2d;
                MGV mgv7 = MGV.A0O;
                str3 = c4843Mca.A0E;
                if (str3 == null) {
                    str3 = "";
                }
                truncateAt = TextUtils.TruncateAt.END;
                r25 = 1QN.A07;
                r27 = 1RT.A03;
                gqK = GqK.A00;
                arrayListA0z.add(new C3489Ltt(truncateAt, null, null, r25, null, r27, mgy5, mgv7, gqK, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                if (c4843Mca.A05 != 0Rv.A01) {
                    z3 = false;
                    if (AbstractC5346Mmq.A0P(r38, MGU.A0F)) {
                        arrayListA0z2 = 001.A0z();
                        spannableStringBuilderA0A = Fv3.A0A(C5337Mmh.A01(c4849Mcg, 18m.A00(Fv3.A05(r38)), false));
                        if (c4849Mcg != null) {
                            num = c4849Mcg.A0E;
                            if (num != null && (strA03 = C5337Mmh.A03(num)) != null) {
                                A00(spannableStringBuilderA0A);
                                spannableStringBuilderA0A.append((CharSequence) strA03);
                            }
                            r3 = C5337Mmh.A08(r38, c4849Mcg);
                            if (r3 != null) {
                                SpannableStringBuilder spannableStringBuilderA01 = C5337Mmh.A00("", (String) r3.first, null, AbstractC1602L6v.A0D(r3));
                                A00(spannableStringBuilderA0A);
                                spannableStringBuilderA0A.append((CharSequence) spannableStringBuilderA01);
                            }
                        }
                        if (spannableStringBuilderA0A.length() > 0) {
                            arrayListA0z2.add(new C3489Ltt(truncateAt, null, null, r25, null, r27, MGY.A2p, MGV.A0N, gqK, spannableStringBuilderA0A, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        }
                        if (c4849Mcg != null || (str4 = c4849Mcg.A0F) == null) {
                            str4 = "";
                        }
                        if (str4.length() > 0) {
                            c3489Ltt = new C3489Ltt(truncateAt, null, null, r25, null, r27, MGY.A3U, MGV.A0N, gqK, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                            arrayListA0z2.add(c3489Ltt);
                        }
                    } else {
                        charSequenceA01 = C5337Mmh.A01(c4849Mcg, 18m.A00(Fv3.A05(r38)), AbstractC5346Mmq.A0P(r38, MGU.A0E));
                    }
                    it = arrayListA0z2.iterator();
                    while (it.hasNext()) {
                        Fv7.A1Y(arrayListA0z, it);
                    }
                    arrayListA0z8.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r57, (5tT) null, (String) null, arrayListA0z, false));
                    return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
                }
                z3 = true;
                c5144Mhj = c4843Mca.A01;
                if (c5144Mhj != null || (charSequenceA01 = c5144Mhj.A01) == null) {
                    charSequenceA01 = "";
                }
                mgy = MGY.A2p;
                mgv = MGV.A05;
                jA06 = 2J6.A06();
                arrayListA0z2 = 3Bc.A0C(new 1Jx[]{new C3489Ltt(truncateAt, null, Fv6.A0R(r111, jA06), r25, null, r27, mgy, mgv, gqK, charSequenceA01, null, null, null, null, null, 1, 0, 0, false, false, false, false)});
                if (!z3 && c4849Mcg != null && (r2 = C5337Mmh.A08(r38, c4849Mcg)) != null) {
                    c3489Ltt = new C3489Ltt(null, null, Fv6.A0R(r111, jA06), r25, null, r27, mgy, mgv, gqK, C5337Mmh.A00("", (String) r2.first, null, AbstractC1602L6v.A0D(r2)), null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    arrayListA0z2.add(c3489Ltt);
                }
                it = arrayListA0z2.iterator();
                while (it.hasNext()) {
                    Fv7.A1Y(arrayListA0z, it);
                }
                arrayListA0z8.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r57, (5tT) null, (String) null, arrayListA0z, false));
                return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
                z2 = false;
                if (z) {
                    mq7 = (MQ6) QJb.A13(arrayListA0z9, 1);
                    if (mq7 != null) {
                        str2 = mq7.A04;
                    } else {
                        str2 = null;
                    }
                } else {
                    mq6 = (MQ6) QJb.A13(arrayListA0z9, 0);
                    if (mq6 != null) {
                        str2 = str16;
                    } else {
                        str2 = str16;
                    }
                }
                int iA08 = AbstractC5346Mmq.A06(r38, MGY.A2j, null);
                float fA06 = AbstractC5346Mmq.A02(r38, MGW.A0S);
                long jA011 = AbstractC5346Mmq.A07(r38, MGT.A0C);
                float fFzs3 = r38.Fzs(jA011);
                long jA012 = Fv3.A03(fA06);
                arrayListA0z8.add(new C3322LrC(20Y.A0G(2H1.A09(2QL.A0Q(2H1.A0E(r111, jA012), (1S9) null, (Float) null, ANR.A0i(), (Float) null), jA012), iA08), null, new NM0(r38, r39, r40, c4849Mcg, obj5, arrayListA0z9, str2, str15, fA06, fFzs3, i5, 0, z9, z2, z), jA011));
                1Rt r53 = 2H1.A0T(2QL.A0Q(r111, (1S9) null, fA0d, (Float) null, (Float) null), AbstractC5346Mmq.A0K(r38, MGX.A0I));
                2JR r58 = 2JR.A03;
                arrayListA0z = 001.A0z();
                MGY mgy6 = MGY.A2d;
                MGV mgv8 = MGV.A0O;
                str3 = c4843Mca.A0E;
                if (str3 == null) {
                    str3 = "";
                }
                truncateAt = TextUtils.TruncateAt.END;
                r25 = 1QN.A07;
                r27 = 1RT.A03;
                gqK = GqK.A00;
                arrayListA0z.add(new C3489Ltt(truncateAt, null, null, r25, null, r27, mgy6, mgv8, gqK, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                if (c4843Mca.A05 != 0Rv.A01) {
                    z3 = false;
                    if (AbstractC5346Mmq.A0P(r38, MGU.A0F)) {
                        arrayListA0z2 = 001.A0z();
                        spannableStringBuilderA0A = Fv3.A0A(C5337Mmh.A01(c4849Mcg, 18m.A00(Fv3.A05(r38)), false));
                        if (c4849Mcg != null) {
                            num = c4849Mcg.A0E;
                            if (num != null) {
                                A00(spannableStringBuilderA0A);
                                spannableStringBuilderA0A.append((CharSequence) strA03);
                            }
                            r3 = C5337Mmh.A08(r38, c4849Mcg);
                            if (r3 != null) {
                                SpannableStringBuilder spannableStringBuilderA02 = C5337Mmh.A00("", (String) r3.first, null, AbstractC1602L6v.A0D(r3));
                                A00(spannableStringBuilderA0A);
                                spannableStringBuilderA0A.append((CharSequence) spannableStringBuilderA02);
                            }
                        }
                        if (spannableStringBuilderA0A.length() > 0) {
                            arrayListA0z2.add(new C3489Ltt(truncateAt, null, null, r25, null, r27, MGY.A2p, MGV.A0N, gqK, spannableStringBuilderA0A, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        }
                        if (c4849Mcg != null) {
                            str4 = "";
                        } else {
                            str4 = "";
                        }
                        if (str4.length() > 0) {
                            c3489Ltt = new C3489Ltt(truncateAt, null, null, r25, null, r27, MGY.A3U, MGV.A0N, gqK, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                            arrayListA0z2.add(c3489Ltt);
                        }
                    } else {
                        charSequenceA01 = C5337Mmh.A01(c4849Mcg, 18m.A00(Fv3.A05(r38)), AbstractC5346Mmq.A0P(r38, MGU.A0E));
                    }
                    it = arrayListA0z2.iterator();
                    while (it.hasNext()) {
                        Fv7.A1Y(arrayListA0z, it);
                    }
                    arrayListA0z8.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r58, (5tT) null, (String) null, arrayListA0z, false));
                    return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
                }
                z3 = true;
                c5144Mhj = c4843Mca.A01;
                if (c5144Mhj != null) {
                    charSequenceA01 = "";
                } else {
                    charSequenceA01 = "";
                }
                mgy = MGY.A2p;
                mgv = MGV.A05;
                jA06 = 2J6.A06();
                arrayListA0z2 = 3Bc.A0C(new 1Jx[]{new C3489Ltt(truncateAt, null, Fv6.A0R(r111, jA06), r25, null, r27, mgy, mgv, gqK, charSequenceA01, null, null, null, null, null, 1, 0, 0, false, false, false, false)});
                if (!z3) {
                    c3489Ltt = new C3489Ltt(null, null, Fv6.A0R(r111, jA06), r25, null, r27, mgy, mgv, gqK, C5337Mmh.A00("", (String) r2.first, null, AbstractC1602L6v.A0D(r2)), null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    arrayListA0z2.add(c3489Ltt);
                }
                it = arrayListA0z2.iterator();
                while (it.hasNext()) {
                    Fv7.A1Y(arrayListA0z, it);
                }
                arrayListA0z8.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r58, (5tT) null, (String) null, arrayListA0z, false));
                return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
            case 16:
                2JS r54 = 2JS.A04;
                20X r210 = 1Rt.A02;
                Float fA0d2 = 7Bs.A0d();
                1Rt r47 = 2QL.A0Q(r210, (1S9) null, fA0d2, (Float) null, (Float) null);
                C3606Lvn c3606Lvn = (C3606Lvn) this.A05;
                65P r41 = (65P) this.A04;
                C4843Mca c4843Mca2 = (C4843Mca) this.A02;
                C4849Mcg c4849Mcg2 = (C4849Mcg) this.A03;
                2Vu r42 = (2Vu) this.A01;
                2Vu r43 = (2Vu) this.A00;
                ArrayList arrayListA0z10 = 001.A0z();
                String str17 = c4843Mca2.A0B;
                int i6 = c4843Mca2.A00;
                String str18 = c4843Mca2.A0C;
                boolean z10 = c4843Mca2.A0J;
                if (c4849Mcg2 == null || (list3 = c4849Mcg2.A0h) == null) {
                    list3 = QJa.A00;
                }
                ArrayList arrayListA0z11 = 001.A0z();
                for (Object obj7 : list3) {
                    Dhi.A1B(((MQ6) obj7).A03, obj7, "image", arrayListA0z11);
                }
                if (str17 == null) {
                    z4 = false;
                    if (str17 != null) {
                        z5 = true;
                        if (!AbstractC1602L6v.A1Y(r43, str17)) {
                        }
                    }
                    if (z4) {
                        mq9 = (MQ6) QJb.A13(arrayListA0z11, 1);
                        if (mq9 != null) {
                            str5 = mq9.A04;
                        } else {
                            str5 = null;
                        }
                    } else {
                        mq8 = (MQ6) QJb.A13(arrayListA0z11, 0);
                        if (mq8 != null) {
                            str5 = str18;
                        } else {
                            str5 = str18;
                        }
                    }
                    int iA09 = AbstractC5346Mmq.A06(r41, MGY.A2j, null);
                    if (18m.A1b(c3606Lvn.A0A)) {
                        fA02 = 72.0f;
                    } else if (18m.A1b(c3606Lvn.A05)) {
                        fA02 = AbstractC5346Mmq.A02(r41, MGW.A0N);
                    } else {
                        fA02 = AbstractC5346Mmq.A02(r41, MGW.A0S);
                    }
                    float fA00 = AbstractC5346Mmq.A00(r41, MGT.A0C);
                    fA03 = AbstractC5346Mmq.A02(r41, MGW.A0R);
                    jA03 = Fv3.A03(fA00);
                    float fFzs4 = r41.Fzs(jA03);
                    long jA013 = Fv3.A03(fA02);
                    r0 = 20Y.A0G(2H1.A09(2QL.A0Q(2H1.A0E(r210, jA013), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), jA013), iA09);
                    if (fA03 > 0.0f) {
                        r0 = 2QL.A0F(r0, 1S9.A06(jA03), AbstractC5346Mmq.A06(r41, MGY.A28, null), Fv3.A03(fA03));
                    }
                    arrayListA0z10.add(new C3322LrC(r0, null, new NM0(r41, r42, r43, c4849Mcg2, c3606Lvn, arrayListA0z11, str5, str17, fA02, fFzs4, i6, 1, z10, z5, z4), jA03));
                    1Rt r55 = 2H1.A0I(2QL.A0Q(r210, (1S9) null, fA0d2, (Float) null, (Float) null), AbstractC5346Mmq.A0K(r41, MGX.A0K));
                    2JR r59 = 2JR.A03;
                    arrayListA0z3 = 001.A0z();
                    MGY mgy7 = MGY.A2d;
                    function0 = c3606Lvn.A0A;
                    if (18m.A1b(function0)) {
                        mgv2 = MGV.A0c;
                    } else {
                        mgv2 = MGV.A0O;
                    }
                    str6 = c4843Mca2.A0E;
                    if (str6 == null) {
                        str6 = "";
                    }
                    truncateAt2 = TextUtils.TruncateAt.END;
                    r28 = 1QN.A07;
                    r30 = 1RT.A03;
                    gqK2 = GqK.A00;
                    arrayListA0z3.add(new C3489Ltt(truncateAt2, null, null, r28, null, r30, mgy7, mgv2, gqK2, str6, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    if (18m.A1b(function0)) {
                        if (c4849Mcg2 != null) {
                            d = c4843Mca2.A02;
                            if (c4849Mcg2 != null) {
                                num2 = c4849Mcg2.A0E;
                                if (num2 == null) {
                                    strA04 = C5337Mmh.A03(num2);
                                }
                            }
                            if (strA04 == null) {
                                strA04 = "";
                            }
                            if (c4849Mcg2 == null) {
                            }
                            arrayListA0z4 = 001.A0z();
                            zA1V = false;
                            if (d != null) {
                                arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                            }
                            Dhi.A1F(strA04, arrayListA0z4);
                            Dhi.A1F(str, arrayListA0z4);
                            arrayListA0z5 = 001.A0z();
                            if (!arrayListA0z4.isEmpty()) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                if (d != null) {
                                    spannableStringBuilder.append((CharSequence) "★ ");
                                    AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                                }
                                spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                                MGY mgy8 = MGY.A2p;
                                if (18m.A1b(c3606Lvn.A0A)) {
                                    mgv4 = MGV.A05;
                                } else {
                                    mgv4 = MGV.A0N;
                                }
                                arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy8, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                            }
                            if (c4849Mcg2 != null) {
                                zA1V = 18m.A1V(c4849Mcg2.A04, true);
                                num3 = c4849Mcg2.A0D;
                                if (num3 == null) {
                                    num3 = c4843Mca2.A06;
                                }
                            } else {
                                num3 = c4843Mca2.A06;
                            }
                            if (zA1V) {
                                strA0I = 2ZT.A0I(r41, 2132029585);
                                mgy2 = MGY.A25;
                            } else {
                                if (num3 != null) {
                                    if (num3 == 0Rv.A00) {
                                        strA0I = 2ZT.A0I(r41, 2132029584);
                                        mgy2 = MGY.A12;
                                        str8 = c4843Mca2.A0H;
                                        if (str8 != null) {
                                            timeZone = TimeZone.getDefault();
                                        } else {
                                            timeZone = TimeZone.getDefault();
                                        }
                                        calendar = Calendar.getInstance(timeZone);
                                        switch (calendar.get(7)) {
                                            case TonePalette.NEUTRAL /* 1 */:
                                                mcm = MCM.SUNDAY;
                                                int i7 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi2 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi2.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                                mcm = MCM.MONDAY;
                                                int i8 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi3 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi3.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 3:
                                                mcm = MCM.TUESDAY;
                                                int i9 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi4 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi4.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 4:
                                                mcm = MCM.WEDNESDAY;
                                                int i10 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi5 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi5.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 5:
                                                mcm = MCM.THURSDAY;
                                                int i11 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi6 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi6.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 6:
                                                mcm = MCM.FRIDAY;
                                                int i12 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi7 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi7.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 7:
                                                mcm = MCM.SATURDAY;
                                                int i13 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi8 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi8.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                        }
                                        spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                        iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                        if (iA0V >= 0) {
                                            if (strA05 != null) {
                                                spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                                mgy2 = MGY.A2p;
                                            }
                                        } else if (strA05 != null) {
                                            mgy2 = MGY.A2p;
                                        }
                                        if (18m.A1b(c3606Lvn.A0A)) {
                                            mgv3 = MGV.A05;
                                        } else {
                                            mgv3 = MGV.A0N;
                                        }
                                        arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                    } else if (num3 == 0Rv.A01) {
                                        strA0I = 2ZT.A0I(r41, 2132029583);
                                        mgy2 = MGY.A15;
                                    }
                                }
                                it2 = arrayListA0z5.iterator();
                                while (it2.hasNext()) {
                                    Fv7.A1Y(arrayListA0z3, it2);
                                }
                            }
                            strA05 = null;
                            strA0z = strA0I;
                            spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                            iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                            if (iA0V >= 0) {
                                if (strA05 != null) {
                                    spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                    mgy2 = MGY.A2p;
                                }
                            } else if (strA05 != null) {
                                mgy2 = MGY.A2p;
                            }
                            if (18m.A1b(c3606Lvn.A0A)) {
                                mgv3 = MGV.A05;
                            } else {
                                mgv3 = MGV.A0N;
                            }
                            arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                            it2 = arrayListA0z5.iterator();
                            while (it2.hasNext()) {
                                Fv7.A1Y(arrayListA0z3, it2);
                            }
                        } else {
                            d = c4843Mca2.A02;
                            if (c4849Mcg2 != null) {
                                num2 = c4849Mcg2.A0E;
                                if (num2 == null) {
                                    strA04 = C5337Mmh.A03(num2);
                                }
                            }
                            if (strA04 == null) {
                                strA04 = "";
                            }
                            if (c4849Mcg2 == null) {
                            }
                            arrayListA0z4 = 001.A0z();
                            zA1V = false;
                            if (d != null) {
                                arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                            }
                            Dhi.A1F(strA04, arrayListA0z4);
                            Dhi.A1F(str, arrayListA0z4);
                            arrayListA0z5 = 001.A0z();
                            if (!arrayListA0z4.isEmpty()) {
                                spannableStringBuilder = new SpannableStringBuilder();
                                if (d != null) {
                                    spannableStringBuilder.append((CharSequence) "★ ");
                                    AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                                }
                                spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                                MGY mgy9 = MGY.A2p;
                                if (18m.A1b(c3606Lvn.A0A)) {
                                    mgv4 = MGV.A05;
                                } else {
                                    mgv4 = MGV.A0N;
                                }
                                arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy9, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                            }
                            if (c4849Mcg2 != null) {
                                zA1V = 18m.A1V(c4849Mcg2.A04, true);
                                num3 = c4849Mcg2.A0D;
                                if (num3 == null) {
                                    num3 = c4843Mca2.A06;
                                }
                            } else {
                                num3 = c4843Mca2.A06;
                            }
                            if (zA1V) {
                                if (num3 != null) {
                                    if (num3 == 0Rv.A00) {
                                        strA0I = 2ZT.A0I(r41, 2132029584);
                                        mgy2 = MGY.A12;
                                        str8 = c4843Mca2.A0H;
                                        if (str8 != null) {
                                            timeZone = TimeZone.getDefault();
                                        } else {
                                            timeZone = TimeZone.getDefault();
                                        }
                                        calendar = Calendar.getInstance(timeZone);
                                        switch (calendar.get(7)) {
                                            case TonePalette.NEUTRAL /* 1 */:
                                                mcm = MCM.SUNDAY;
                                                int i14 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi9 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi9.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                                mcm = MCM.MONDAY;
                                                int i15 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi10 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi10.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 3:
                                                mcm = MCM.TUESDAY;
                                                int i16 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi11 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi11.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 4:
                                                mcm = MCM.WEDNESDAY;
                                                int i17 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi12 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi12.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 5:
                                                mcm = MCM.THURSDAY;
                                                int i18 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi13 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi13.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 6:
                                                mcm = MCM.FRIDAY;
                                                int i19 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi14 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi14.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                            case 7:
                                                mcm = MCM.SATURDAY;
                                                int i110 = (calendar.get(11) * 60) + calendar.get(12);
                                                list4 = c4843Mca2.A0I;
                                                if (list4 != null) {
                                                    it3 = list4.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            next = it3.next();
                                                            C4381MNi c4381MNi15 = (C4381MNi) next;
                                                            c4382MNj2 = c4381MNi15.A01;
                                                            if (c4382MNj2 == null) {
                                                            }
                                                        } else {
                                                            next = null;
                                                        }
                                                    }
                                                    c4381MNi = (C4381MNi) next;
                                                    if (c4381MNi == null) {
                                                    }
                                                }
                                                break;
                                        }
                                        spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                        iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                        if (iA0V >= 0) {
                                            if (strA05 != null) {
                                                spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                                mgy2 = MGY.A2p;
                                            }
                                        } else if (strA05 != null) {
                                            mgy2 = MGY.A2p;
                                        }
                                        if (18m.A1b(c3606Lvn.A0A)) {
                                            mgv3 = MGV.A05;
                                        } else {
                                            mgv3 = MGV.A0N;
                                        }
                                        arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                    } else if (num3 == 0Rv.A01) {
                                        strA0I = 2ZT.A0I(r41, 2132029583);
                                        mgy2 = MGY.A15;
                                    }
                                }
                                it2 = arrayListA0z5.iterator();
                                while (it2.hasNext()) {
                                    Fv7.A1Y(arrayListA0z3, it2);
                                }
                            } else {
                                strA0I = 2ZT.A0I(r41, 2132029585);
                                mgy2 = MGY.A25;
                            }
                            strA05 = null;
                            strA0z = strA0I;
                            spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                            iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                            if (iA0V >= 0) {
                                if (strA05 != null) {
                                    spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                    mgy2 = MGY.A2p;
                                }
                            } else if (strA05 != null) {
                                mgy2 = MGY.A2p;
                            }
                            if (18m.A1b(c3606Lvn.A0A)) {
                                mgv3 = MGV.A05;
                            } else {
                                mgv3 = MGV.A0N;
                            }
                            arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                            it2 = arrayListA0z5.iterator();
                            while (it2.hasNext()) {
                                Fv7.A1Y(arrayListA0z3, it2);
                            }
                        }
                        num2 = c4843Mca2.A07;
                        if (num2 == null) {
                            strA04 = null;
                        } else {
                            strA04 = C5337Mmh.A03(num2);
                        }
                        if (strA04 == null) {
                            strA04 = "";
                        }
                        if (c4849Mcg2 == null) {
                        }
                        arrayListA0z4 = 001.A0z();
                        zA1V = false;
                        if (d != null) {
                            arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                        }
                        Dhi.A1F(strA04, arrayListA0z4);
                        Dhi.A1F(str, arrayListA0z4);
                        arrayListA0z5 = 001.A0z();
                        if (!arrayListA0z4.isEmpty()) {
                            spannableStringBuilder = new SpannableStringBuilder();
                            if (d != null) {
                                spannableStringBuilder.append((CharSequence) "★ ");
                                AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                            }
                            spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                            MGY mgy10 = MGY.A2p;
                            if (18m.A1b(c3606Lvn.A0A)) {
                                mgv4 = MGV.A05;
                            } else {
                                mgv4 = MGV.A0N;
                            }
                            arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy10, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        }
                        if (c4849Mcg2 != null) {
                            zA1V = 18m.A1V(c4849Mcg2.A04, true);
                            num3 = c4849Mcg2.A0D;
                            if (num3 == null) {
                                num3 = c4843Mca2.A06;
                            }
                        } else {
                            num3 = c4843Mca2.A06;
                        }
                        if (zA1V) {
                            if (num3 != null) {
                                if (num3 == 0Rv.A00) {
                                    strA0I = 2ZT.A0I(r41, 2132029584);
                                    mgy2 = MGY.A12;
                                    str8 = c4843Mca2.A0H;
                                    if (str8 != null) {
                                        timeZone = TimeZone.getDefault();
                                    } else {
                                        timeZone = TimeZone.getDefault();
                                    }
                                    calendar = Calendar.getInstance(timeZone);
                                    switch (calendar.get(7)) {
                                        case TonePalette.NEUTRAL /* 1 */:
                                            mcm = MCM.SUNDAY;
                                            int i111 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi16 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi16.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                            mcm = MCM.MONDAY;
                                            int i112 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi17 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi17.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 3:
                                            mcm = MCM.TUESDAY;
                                            int i113 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi18 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi18.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 4:
                                            mcm = MCM.WEDNESDAY;
                                            int i114 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi19 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi19.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 5:
                                            mcm = MCM.THURSDAY;
                                            int i115 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi110 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi110.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 6:
                                            mcm = MCM.FRIDAY;
                                            int i116 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 7:
                                            mcm = MCM.SATURDAY;
                                            int i117 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi112 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi112.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                    }
                                    spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                    iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                    if (iA0V >= 0) {
                                        if (strA05 != null) {
                                            spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                            mgy2 = MGY.A2p;
                                        }
                                    } else if (strA05 != null) {
                                        mgy2 = MGY.A2p;
                                    }
                                    if (18m.A1b(c3606Lvn.A0A)) {
                                        mgv3 = MGV.A05;
                                    } else {
                                        mgv3 = MGV.A0N;
                                    }
                                    arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                } else if (num3 == 0Rv.A01) {
                                    strA0I = 2ZT.A0I(r41, 2132029583);
                                    mgy2 = MGY.A15;
                                }
                            }
                            it2 = arrayListA0z5.iterator();
                            while (it2.hasNext()) {
                                Fv7.A1Y(arrayListA0z3, it2);
                            }
                        } else {
                            strA0I = 2ZT.A0I(r41, 2132029585);
                            mgy2 = MGY.A25;
                        }
                        strA05 = null;
                        strA0z = strA0I;
                        spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                        iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                        if (iA0V >= 0) {
                            if (strA05 != null) {
                                spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                mgy2 = MGY.A2p;
                            }
                        } else if (strA05 != null) {
                            mgy2 = MGY.A2p;
                        }
                        if (18m.A1b(c3606Lvn.A0A)) {
                            mgv3 = MGV.A05;
                        } else {
                            mgv3 = MGV.A0N;
                        }
                        arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        it2 = arrayListA0z5.iterator();
                        while (it2.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it2);
                        }
                    } else {
                        zA1W = 001.A1W(c4843Mca2.A05, 0Rv.A01);
                        if (18m.A1b(c3606Lvn.A05)) {
                            z6 = true;
                        } else {
                            if (AbstractC5346Mmq.A0P(r41, MGU.A0G)) {
                                z6 = false;
                            } else {
                                if (zA1W) {
                                    c5144Mhj2 = c4843Mca2.A01;
                                    if (c5144Mhj2 != null) {
                                        charSequenceA02 = "";
                                    } else {
                                        charSequenceA02 = "";
                                    }
                                } else if (AbstractC5346Mmq.A0P(r41, MGU.A0F)) {
                                    qJaA0C = 001.A0z();
                                    spannableStringBuilderA0A3 = Fv3.A0A(C5337Mmh.A01(c4849Mcg2, 18m.A00(Fv3.A05(r41)), false));
                                    if (c4849Mcg2 != null) {
                                        num4 = c4849Mcg2.A0E;
                                        if (num4 != null) {
                                            A00(spannableStringBuilderA0A3);
                                            spannableStringBuilderA0A3.append((CharSequence) strA06);
                                        }
                                        r5 = C5337Mmh.A08(r41, c4849Mcg2);
                                        if (r5 != null) {
                                            SpannableStringBuilder spannableStringBuilderA03 = C5337Mmh.A00("", (String) r5.first, null, AbstractC1602L6v.A0D(r5));
                                            A00(spannableStringBuilderA0A3);
                                            spannableStringBuilderA0A3.append((CharSequence) spannableStringBuilderA03);
                                        }
                                    }
                                    if (spannableStringBuilderA0A3.length() > 0) {
                                        qJaA0C.add(new C3489Ltt(truncateAt2, null, null, r28, null, r30, MGY.A2p, MGV.A0N, gqK2, spannableStringBuilderA0A3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                    }
                                    if (c4849Mcg2 != null) {
                                        str10 = "";
                                    } else {
                                        str10 = "";
                                    }
                                    if (str10.length() > 0) {
                                        c3489Ltt2 = new C3489Ltt(truncateAt2, null, null, r28, null, r30, MGY.A3U, MGV.A0N, gqK2, str10, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                                        qJaA0C.add(c3489Ltt2);
                                    }
                                } else {
                                    charSequenceA02 = C5337Mmh.A01(c4849Mcg2, 18m.A00(Fv3.A05(r41)), AbstractC5346Mmq.A0P(r41, MGU.A0E));
                                }
                                mgy3 = MGY.A2p;
                                mgv5 = MGV.A05;
                                jA07 = 2J6.A06();
                                qJaA0C = 3Bc.A0C(new 1Jx[]{new C3489Ltt(truncateAt2, null, ANS.A0P(r210, jA07), r28, null, r30, mgy3, mgv5, gqK2, charSequenceA02, null, null, null, null, null, 1, 0, 0, false, false, false, false)});
                                if (!zA1W) {
                                    c3489Ltt2 = new C3489Ltt(null, null, ANS.A0P(r210, jA07), r28, null, r30, mgy3, mgv5, gqK2, C5337Mmh.A00("", (String) r4.first, null, AbstractC1602L6v.A0D(r4)), null, null, null, null, null, 1, 0, 0, false, false, false, false);
                                    qJaA0C.add(c3489Ltt2);
                                }
                            }
                            it4 = qJaA0C.iterator();
                            while (it4.hasNext()) {
                                Fv7.A1Y(arrayListA0z3, it4);
                            }
                        }
                        if (zA1W) {
                            c5144Mhj3 = c4843Mca2.A01;
                            if (c5144Mhj3 != null) {
                                str13 = c5144Mhj3.A01;
                                charSequenceA00 = str13;
                                if (str13 == null) {
                                    charSequenceA00 = "";
                                }
                            } else {
                                charSequenceA00 = "";
                            }
                        } else if (z6) {
                            charSequenceA00 = "";
                            if (c4849Mcg2 != null) {
                                num6 = c4849Mcg2.A0E;
                                if (num6 != null) {
                                    strA08 = "";
                                } else {
                                    strA08 = "";
                                }
                                String str19 = c4849Mcg2.A0F;
                                if (str19 != null) {
                                }
                                r7 = C5337Mmh.A08(r41, c4849Mcg2);
                                if (r7 == null) {
                                    List listA11 = 7Bs.A11(strA08, str12);
                                    arrayListA0z6 = 001.A0z();
                                    it5 = listA11.iterator();
                                    while (it5.hasNext()) {
                                        7Bu.A1A(arrayListA0z6, it5);
                                    }
                                    charSequenceA00 = QJb.A14(" · ", "", "", arrayListA0z6);
                                } else {
                                    charSequenceA00 = C5337Mmh.A00(strA08, (String) r7.first, str12, AbstractC1602L6v.A0D(r7));
                                }
                            }
                        } else if (c4849Mcg2 == null) {
                            charSequenceA00 = "";
                        } else {
                            float fA01 = 18m.A00(Fv3.A05(r41));
                            spannableStringBuilder2 = new SpannableStringBuilder();
                            charSequenceA03 = C5337Mmh.A01(c4849Mcg2, fA01, false);
                            if (charSequenceA03.length() > 0) {
                                spannableStringBuilder2.append(charSequenceA03);
                            }
                            num5 = c4849Mcg2.A0E;
                            if (num5 != null) {
                                A00(spannableStringBuilder2);
                                spannableStringBuilder2.append((CharSequence) strA07);
                            }
                            r6 = C5337Mmh.A08(r41, c4849Mcg2);
                            charSequenceA00 = spannableStringBuilder2;
                            if (r6 != null) {
                                str11 = (String) r6.first;
                                charSequenceA00 = spannableStringBuilder2;
                                if (str11 != null) {
                                    A00(spannableStringBuilder2);
                                    spannableStringBuilder2.append((CharSequence) str11);
                                    charSequenceA00 = spannableStringBuilder2;
                                }
                            }
                        }
                        if (charSequenceA00.length() == 0) {
                            qJaA0C = QJa.A00;
                        } else {
                            qJaA0C = Collections.singletonList(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A06()), r28, null, r30, MGY.A2p, MGV.A0N, gqK2, charSequenceA00, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        }
                        it4 = qJaA0C.iterator();
                        while (it4.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it4);
                        }
                    }
                    arrayListA0z10.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r59, (5tT) null, (String) null, arrayListA0z3, false));
                    return new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false);
                }
                z4 = true;
                if (AbstractC1602L6v.A1Y(r42, str17)) {
                    z5 = true;
                    if (!AbstractC1602L6v.A1Y(r43, str17)) {
                    }
                } else {
                    z4 = false;
                    if (str17 != null) {
                        z5 = true;
                        if (!AbstractC1602L6v.A1Y(r43, str17)) {
                        }
                    }
                }
                if (z4) {
                    mq9 = (MQ6) QJb.A13(arrayListA0z11, 1);
                    if (mq9 != null) {
                        str5 = mq9.A04;
                    } else {
                        str5 = null;
                    }
                } else {
                    mq8 = (MQ6) QJb.A13(arrayListA0z11, 0);
                    if (mq8 != null || (str5 = mq8.A04) == null) {
                        str5 = str18;
                    }
                }
                int iA010 = AbstractC5346Mmq.A06(r41, MGY.A2j, null);
                if (18m.A1b(c3606Lvn.A0A)) {
                    fA02 = 72.0f;
                } else if (18m.A1b(c3606Lvn.A05)) {
                    fA02 = AbstractC5346Mmq.A02(r41, MGW.A0N);
                } else {
                    fA02 = AbstractC5346Mmq.A02(r41, MGW.A0S);
                }
                float fA07 = AbstractC5346Mmq.A00(r41, MGT.A0C);
                fA03 = AbstractC5346Mmq.A02(r41, MGW.A0R);
                jA03 = Fv3.A03(fA07);
                float fFzs5 = r41.Fzs(jA03);
                long jA014 = Fv3.A03(fA02);
                r0 = 20Y.A0G(2H1.A09(2QL.A0Q(2H1.A0E(r210, jA014), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), jA014), iA010);
                if (fA03 > 0.0f) {
                    r0 = 2QL.A0F(r0, 1S9.A06(jA03), AbstractC5346Mmq.A06(r41, MGY.A28, null), Fv3.A03(fA03));
                }
                arrayListA0z10.add(new C3322LrC(r0, null, new NM0(r41, r42, r43, c4849Mcg2, c3606Lvn, arrayListA0z11, str5, str17, fA02, fFzs5, i6, 1, z10, z5, z4), jA03));
                1Rt r510 = 2H1.A0I(2QL.A0Q(r210, (1S9) null, fA0d2, (Float) null, (Float) null), AbstractC5346Mmq.A0K(r41, MGX.A0K));
                2JR r511 = 2JR.A03;
                arrayListA0z3 = 001.A0z();
                MGY mgy11 = MGY.A2d;
                function0 = c3606Lvn.A0A;
                if (18m.A1b(function0)) {
                    mgv2 = MGV.A0c;
                } else {
                    mgv2 = MGV.A0O;
                }
                str6 = c4843Mca2.A0E;
                if (str6 == null) {
                    str6 = "";
                }
                truncateAt2 = TextUtils.TruncateAt.END;
                r28 = 1QN.A07;
                r30 = 1RT.A03;
                gqK2 = GqK.A00;
                arrayListA0z3.add(new C3489Ltt(truncateAt2, null, null, r28, null, r30, mgy11, mgv2, gqK2, str6, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                if (18m.A1b(function0)) {
                    zA1W = 001.A1W(c4843Mca2.A05, 0Rv.A01);
                    if (18m.A1b(c3606Lvn.A05)) {
                        z6 = true;
                    } else {
                        if (AbstractC5346Mmq.A0P(r41, MGU.A0G)) {
                            z6 = false;
                        } else {
                            if (zA1W) {
                                c5144Mhj2 = c4843Mca2.A01;
                                if (c5144Mhj2 != null || (charSequenceA02 = c5144Mhj2.A01) == null) {
                                    charSequenceA02 = "";
                                }
                            } else if (AbstractC5346Mmq.A0P(r41, MGU.A0F)) {
                                qJaA0C = 001.A0z();
                                spannableStringBuilderA0A3 = Fv3.A0A(C5337Mmh.A01(c4849Mcg2, 18m.A00(Fv3.A05(r41)), false));
                                if (c4849Mcg2 != null) {
                                    num4 = c4849Mcg2.A0E;
                                    if (num4 != null && (strA06 = C5337Mmh.A03(num4)) != null) {
                                        A00(spannableStringBuilderA0A3);
                                        spannableStringBuilderA0A3.append((CharSequence) strA06);
                                    }
                                    r5 = C5337Mmh.A08(r41, c4849Mcg2);
                                    if (r5 != null) {
                                        SpannableStringBuilder spannableStringBuilderA04 = C5337Mmh.A00("", (String) r5.first, null, AbstractC1602L6v.A0D(r5));
                                        A00(spannableStringBuilderA0A3);
                                        spannableStringBuilderA0A3.append((CharSequence) spannableStringBuilderA04);
                                    }
                                }
                                if (spannableStringBuilderA0A3.length() > 0) {
                                    qJaA0C.add(new C3489Ltt(truncateAt2, null, null, r28, null, r30, MGY.A2p, MGV.A0N, gqK2, spannableStringBuilderA0A3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                }
                                if (c4849Mcg2 != null || (str10 = c4849Mcg2.A0F) == null) {
                                    str10 = "";
                                }
                                if (str10.length() > 0) {
                                    c3489Ltt2 = new C3489Ltt(truncateAt2, null, null, r28, null, r30, MGY.A3U, MGV.A0N, gqK2, str10, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                                    qJaA0C.add(c3489Ltt2);
                                }
                            } else {
                                charSequenceA02 = C5337Mmh.A01(c4849Mcg2, 18m.A00(Fv3.A05(r41)), AbstractC5346Mmq.A0P(r41, MGU.A0E));
                            }
                            mgy3 = MGY.A2p;
                            mgv5 = MGV.A05;
                            jA07 = 2J6.A06();
                            qJaA0C = 3Bc.A0C(new 1Jx[]{new C3489Ltt(truncateAt2, null, ANS.A0P(r210, jA07), r28, null, r30, mgy3, mgv5, gqK2, charSequenceA02, null, null, null, null, null, 1, 0, 0, false, false, false, false)});
                            if (!zA1W && c4849Mcg2 != null && (r4 = C5337Mmh.A08(r41, c4849Mcg2)) != null) {
                                c3489Ltt2 = new C3489Ltt(null, null, ANS.A0P(r210, jA07), r28, null, r30, mgy3, mgv5, gqK2, C5337Mmh.A00("", (String) r4.first, null, AbstractC1602L6v.A0D(r4)), null, null, null, null, null, 1, 0, 0, false, false, false, false);
                                qJaA0C.add(c3489Ltt2);
                            }
                        }
                        it4 = qJaA0C.iterator();
                        while (it4.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it4);
                        }
                    }
                    if (zA1W) {
                        c5144Mhj3 = c4843Mca2.A01;
                        if (c5144Mhj3 != null) {
                            str13 = c5144Mhj3.A01;
                            charSequenceA00 = str13;
                            if (str13 == null) {
                                charSequenceA00 = "";
                            }
                        } else {
                            charSequenceA00 = "";
                        }
                    } else if (z6) {
                        charSequenceA00 = "";
                        if (c4849Mcg2 != null) {
                            num6 = c4849Mcg2.A0E;
                            if (num6 != null || (strA08 = C5337Mmh.A03(num6)) == null) {
                                strA08 = "";
                            }
                            String str110 = c4849Mcg2.A0F;
                            str12 = str110 != null ? str110 : "";
                            r7 = C5337Mmh.A08(r41, c4849Mcg2);
                            if (r7 == null) {
                                List listA12 = 7Bs.A11(strA08, str12);
                                arrayListA0z6 = 001.A0z();
                                it5 = listA12.iterator();
                                while (it5.hasNext()) {
                                    7Bu.A1A(arrayListA0z6, it5);
                                }
                                charSequenceA00 = QJb.A14(" · ", "", "", arrayListA0z6);
                            } else {
                                charSequenceA00 = C5337Mmh.A00(strA08, (String) r7.first, str12, AbstractC1602L6v.A0D(r7));
                            }
                        }
                    } else if (c4849Mcg2 == null) {
                        charSequenceA00 = "";
                    } else {
                        float fA08 = 18m.A00(Fv3.A05(r41));
                        spannableStringBuilder2 = new SpannableStringBuilder();
                        charSequenceA03 = C5337Mmh.A01(c4849Mcg2, fA08, false);
                        if (charSequenceA03.length() > 0) {
                            spannableStringBuilder2.append(charSequenceA03);
                        }
                        num5 = c4849Mcg2.A0E;
                        if (num5 != null && (strA07 = C5337Mmh.A03(num5)) != null) {
                            A00(spannableStringBuilder2);
                            spannableStringBuilder2.append((CharSequence) strA07);
                        }
                        r6 = C5337Mmh.A08(r41, c4849Mcg2);
                        charSequenceA00 = spannableStringBuilder2;
                        if (r6 != null) {
                            str11 = (String) r6.first;
                            charSequenceA00 = spannableStringBuilder2;
                            if (str11 != null) {
                                A00(spannableStringBuilder2);
                                spannableStringBuilder2.append((CharSequence) str11);
                                charSequenceA00 = spannableStringBuilder2;
                            }
                        }
                    }
                    if (charSequenceA00.length() == 0) {
                        qJaA0C = QJa.A00;
                    } else {
                        qJaA0C = Collections.singletonList(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A06()), r28, null, r30, MGY.A2p, MGV.A0N, gqK2, charSequenceA00, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    }
                    it4 = qJaA0C.iterator();
                    while (it4.hasNext()) {
                        Fv7.A1Y(arrayListA0z3, it4);
                    }
                } else {
                    if (c4849Mcg2 != null || (d = c4849Mcg2.A06) == null) {
                        d = c4843Mca2.A02;
                        if (c4849Mcg2 != null) {
                            num2 = c4849Mcg2.A0E;
                            if (num2 == null) {
                                num2 = c4843Mca2.A07;
                                if (num2 == null) {
                                    strA04 = null;
                                }
                            }
                        } else {
                            num2 = c4843Mca2.A07;
                            if (num2 == null) {
                                strA04 = null;
                            }
                        }
                        if (strA04 == null) {
                            strA04 = "";
                        }
                        String str20 = ((c4849Mcg2 == null && (str7 = c4849Mcg2.A0F) != null) || (str7 = c4843Mca2.A08) != null) ? str7 : "";
                        arrayListA0z4 = 001.A0z();
                        zA1V = false;
                        if (d != null) {
                            arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                        }
                        Dhi.A1F(strA04, arrayListA0z4);
                        Dhi.A1F(str20, arrayListA0z4);
                        arrayListA0z5 = 001.A0z();
                        if (!arrayListA0z4.isEmpty()) {
                            spannableStringBuilder = new SpannableStringBuilder();
                            if (d != null) {
                                spannableStringBuilder.append((CharSequence) "★ ");
                                AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                            }
                            spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                            MGY mgy12 = MGY.A2p;
                            if (18m.A1b(c3606Lvn.A0A)) {
                                mgv4 = MGV.A05;
                            } else {
                                mgv4 = MGV.A0N;
                            }
                            arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy12, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        }
                        if (c4849Mcg2 != null) {
                            zA1V = 18m.A1V(c4849Mcg2.A04, true);
                            num3 = c4849Mcg2.A0D;
                            if (num3 == null) {
                                num3 = c4843Mca2.A06;
                            }
                        } else {
                            num3 = c4843Mca2.A06;
                        }
                        if (zA1V) {
                            if (num3 != null) {
                                if (num3 == 0Rv.A00) {
                                    strA0I = 2ZT.A0I(r41, 2132029584);
                                    mgy2 = MGY.A12;
                                    str8 = c4843Mca2.A0H;
                                    if (str8 != null || (timeZone = TimeZone.getTimeZone(str8)) == null || ("GMT".equals(timeZone.getID()) && !"GMT".equals(str8))) {
                                        timeZone = TimeZone.getDefault();
                                    }
                                    calendar = Calendar.getInstance(timeZone);
                                    switch (calendar.get(7)) {
                                        case TonePalette.NEUTRAL /* 1 */:
                                            mcm = MCM.SUNDAY;
                                            int i118 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi113 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi113.A01;
                                                        if (c4382MNj2 == null && (c4382MNj3 = c4381MNi113.A00) != null && (numA04 = C3606Lvn.A04(c4382MNj2.A01)) != null) {
                                                            int iIntValue = numA04.intValue();
                                                            Integer numA05 = C3606Lvn.A04(c4382MNj3.A01);
                                                            if (numA05 != null) {
                                                                int iIntValue2 = numA05.intValue();
                                                                MCM mcm2 = c4382MNj2.A00;
                                                                if (mcm2 == mcm && c4382MNj3.A00 == mcm) {
                                                                    if (iIntValue2 > iIntValue) {
                                                                        if (iIntValue > i118) {
                                                                            continue;
                                                                        }
                                                                    } else if (i118 < iIntValue) {
                                                                    }
                                                                    if (i118 < iIntValue2) {
                                                                    }
                                                                } else if (mcm2 == mcm) {
                                                                    if (i118 >= iIntValue) {
                                                                    }
                                                                } else if (c4382MNj3.A00 != mcm) {
                                                                    continue;
                                                                } else if (i118 < iIntValue2) {
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null && (c4382MNj = c4381MNi.A00) != null && (str9 = c4382MNj.A01) != null) {
                                                    strA05 = C5337Mmh.A04(str9);
                                                    if (strA05 != null) {
                                                        Resources resourcesA0A = 18l.A0A(Fv3.A05(r41));
                                                        strA0z = 4HW.A0z(resourcesA0A, strA0I, BidiFormatter.getInstance(0JB.A00(resourcesA0A.getConfiguration()).A02(0)).unicodeWrap(strA05), 2132029586);
                                                        csz.A0a(strA0z);
                                                    }
                                                    break;
                                                }
                                                strA0z = strA0I;
                                            }
                                            break;
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                            mcm = MCM.MONDAY;
                                            int i119 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi114 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi114.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 3:
                                            mcm = MCM.TUESDAY;
                                            int i1110 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi115 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi115.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 4:
                                            mcm = MCM.WEDNESDAY;
                                            int i1111 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi116 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi116.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 5:
                                            mcm = MCM.THURSDAY;
                                            int i1112 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi117 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi117.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 6:
                                            mcm = MCM.FRIDAY;
                                            int i1113 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi118 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi118.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 7:
                                            mcm = MCM.SATURDAY;
                                            int i1114 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi119 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi119.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                    }
                                    spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                    iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                    if (iA0V >= 0) {
                                        if (strA05 != null) {
                                            spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                            mgy2 = MGY.A2p;
                                        }
                                    } else if (strA05 != null) {
                                        mgy2 = MGY.A2p;
                                    }
                                    if (18m.A1b(c3606Lvn.A0A)) {
                                        mgv3 = MGV.A05;
                                    } else {
                                        mgv3 = MGV.A0N;
                                    }
                                    arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                } else if (num3 == 0Rv.A01) {
                                    strA0I = 2ZT.A0I(r41, 2132029583);
                                    mgy2 = MGY.A15;
                                }
                            }
                            it2 = arrayListA0z5.iterator();
                            while (it2.hasNext()) {
                                Fv7.A1Y(arrayListA0z3, it2);
                            }
                        } else {
                            strA0I = 2ZT.A0I(r41, 2132029585);
                            mgy2 = MGY.A25;
                        }
                        strA05 = null;
                        strA0z = strA0I;
                        spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                        iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                        if (iA0V >= 0) {
                            if (strA05 != null) {
                                spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                mgy2 = MGY.A2p;
                            }
                        } else if (strA05 != null) {
                            mgy2 = MGY.A2p;
                        }
                        if (18m.A1b(c3606Lvn.A0A)) {
                            mgv3 = MGV.A05;
                        } else {
                            mgv3 = MGV.A0N;
                        }
                        arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        it2 = arrayListA0z5.iterator();
                        while (it2.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it2);
                        }
                    } else {
                        num2 = c4849Mcg2.A0E;
                        if (num2 == null) {
                            num2 = c4843Mca2.A07;
                            if (num2 == null) {
                                strA04 = null;
                            }
                        }
                        if (strA04 == null) {
                            strA04 = "";
                        }
                        if (c4849Mcg2 == null) {
                        }
                        arrayListA0z4 = 001.A0z();
                        zA1V = false;
                        if (d != null) {
                            arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                        }
                        Dhi.A1F(strA04, arrayListA0z4);
                        Dhi.A1F(str20, arrayListA0z4);
                        arrayListA0z5 = 001.A0z();
                        if (!arrayListA0z4.isEmpty()) {
                            spannableStringBuilder = new SpannableStringBuilder();
                            if (d != null) {
                                spannableStringBuilder.append((CharSequence) "★ ");
                                AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                            }
                            spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                            MGY mgy13 = MGY.A2p;
                            if (18m.A1b(c3606Lvn.A0A)) {
                                mgv4 = MGV.A05;
                            } else {
                                mgv4 = MGV.A0N;
                            }
                            arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy13, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        }
                        if (c4849Mcg2 != null) {
                            zA1V = 18m.A1V(c4849Mcg2.A04, true);
                            num3 = c4849Mcg2.A0D;
                            if (num3 == null) {
                                num3 = c4843Mca2.A06;
                            }
                        } else {
                            num3 = c4843Mca2.A06;
                        }
                        if (zA1V) {
                            if (num3 != null) {
                                if (num3 == 0Rv.A00) {
                                    strA0I = 2ZT.A0I(r41, 2132029584);
                                    mgy2 = MGY.A12;
                                    str8 = c4843Mca2.A0H;
                                    if (str8 != null) {
                                        timeZone = TimeZone.getDefault();
                                    } else {
                                        timeZone = TimeZone.getDefault();
                                    }
                                    calendar = Calendar.getInstance(timeZone);
                                    switch (calendar.get(7)) {
                                        case TonePalette.NEUTRAL /* 1 */:
                                            mcm = MCM.SUNDAY;
                                            int i1115 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi1110 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi1110.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                            mcm = MCM.MONDAY;
                                            int i1116 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi1111 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi1111.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 3:
                                            mcm = MCM.TUESDAY;
                                            int i1117 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi1112 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi1112.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 4:
                                            mcm = MCM.WEDNESDAY;
                                            int i1118 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi1113 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi1113.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 5:
                                            mcm = MCM.THURSDAY;
                                            int i1119 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi1114 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi1114.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 6:
                                            mcm = MCM.FRIDAY;
                                            int i11110 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi1115 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi1115.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 7:
                                            mcm = MCM.SATURDAY;
                                            int i11111 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi1116 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi1116.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                    }
                                    spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                    iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                    if (iA0V >= 0) {
                                        if (strA05 != null) {
                                            spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                            mgy2 = MGY.A2p;
                                        }
                                    } else if (strA05 != null) {
                                        mgy2 = MGY.A2p;
                                    }
                                    if (18m.A1b(c3606Lvn.A0A)) {
                                        mgv3 = MGV.A05;
                                    } else {
                                        mgv3 = MGV.A0N;
                                    }
                                    arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                } else if (num3 == 0Rv.A01) {
                                    strA0I = 2ZT.A0I(r41, 2132029583);
                                    mgy2 = MGY.A15;
                                }
                            }
                            it2 = arrayListA0z5.iterator();
                            while (it2.hasNext()) {
                                Fv7.A1Y(arrayListA0z3, it2);
                            }
                        } else {
                            strA0I = 2ZT.A0I(r41, 2132029585);
                            mgy2 = MGY.A25;
                        }
                        strA05 = null;
                        strA0z = strA0I;
                        spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                        iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                        if (iA0V >= 0) {
                            if (strA05 != null) {
                                spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                mgy2 = MGY.A2p;
                            }
                        } else if (strA05 != null) {
                            mgy2 = MGY.A2p;
                        }
                        if (18m.A1b(c3606Lvn.A0A)) {
                            mgv3 = MGV.A05;
                        } else {
                            mgv3 = MGV.A0N;
                        }
                        arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        it2 = arrayListA0z5.iterator();
                        while (it2.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it2);
                        }
                    }
                    strA04 = C5337Mmh.A03(num2);
                    if (strA04 == null) {
                        strA04 = "";
                    }
                    if (c4849Mcg2 == null) {
                    }
                    arrayListA0z4 = 001.A0z();
                    zA1V = false;
                    if (d != null) {
                        arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                    }
                    Dhi.A1F(strA04, arrayListA0z4);
                    Dhi.A1F(str20, arrayListA0z4);
                    arrayListA0z5 = 001.A0z();
                    if (!arrayListA0z4.isEmpty()) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        if (d != null) {
                            spannableStringBuilder.append((CharSequence) "★ ");
                            AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                        MGY mgy14 = MGY.A2p;
                        if (18m.A1b(c3606Lvn.A0A)) {
                            mgv4 = MGV.A05;
                        } else {
                            mgv4 = MGV.A0N;
                        }
                        arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy14, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    }
                    if (c4849Mcg2 != null) {
                        zA1V = 18m.A1V(c4849Mcg2.A04, true);
                        num3 = c4849Mcg2.A0D;
                        if (num3 == null) {
                            num3 = c4843Mca2.A06;
                        }
                    } else {
                        num3 = c4843Mca2.A06;
                    }
                    if (zA1V) {
                        if (num3 != null) {
                            if (num3 == 0Rv.A00) {
                                strA0I = 2ZT.A0I(r41, 2132029584);
                                mgy2 = MGY.A12;
                                str8 = c4843Mca2.A0H;
                                if (str8 != null) {
                                    timeZone = TimeZone.getDefault();
                                } else {
                                    timeZone = TimeZone.getDefault();
                                }
                                calendar = Calendar.getInstance(timeZone);
                                switch (calendar.get(7)) {
                                    case TonePalette.NEUTRAL /* 1 */:
                                        mcm = MCM.SUNDAY;
                                        int i11112 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi1117 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi1117.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        mcm = MCM.MONDAY;
                                        int i11113 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi1118 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi1118.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 3:
                                        mcm = MCM.TUESDAY;
                                        int i11114 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi1119 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi1119.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 4:
                                        mcm = MCM.WEDNESDAY;
                                        int i11115 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi11110 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi11110.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 5:
                                        mcm = MCM.THURSDAY;
                                        int i11116 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi11111 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi11111.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 6:
                                        mcm = MCM.FRIDAY;
                                        int i11117 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi11112 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi11112.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 7:
                                        mcm = MCM.SATURDAY;
                                        int i11118 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi11113 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi11113.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                }
                                spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                if (iA0V >= 0) {
                                    if (strA05 != null) {
                                        spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                        mgy2 = MGY.A2p;
                                    }
                                } else if (strA05 != null) {
                                    mgy2 = MGY.A2p;
                                }
                                if (18m.A1b(c3606Lvn.A0A)) {
                                    mgv3 = MGV.A05;
                                } else {
                                    mgv3 = MGV.A0N;
                                }
                                arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                            } else if (num3 == 0Rv.A01) {
                                strA0I = 2ZT.A0I(r41, 2132029583);
                                mgy2 = MGY.A15;
                            }
                        }
                        it2 = arrayListA0z5.iterator();
                        while (it2.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it2);
                        }
                    } else {
                        strA0I = 2ZT.A0I(r41, 2132029585);
                        mgy2 = MGY.A25;
                    }
                    strA05 = null;
                    strA0z = strA0I;
                    spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                    iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                    if (iA0V >= 0) {
                        if (strA05 != null) {
                            spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                            mgy2 = MGY.A2p;
                        }
                    } else if (strA05 != null) {
                        mgy2 = MGY.A2p;
                    }
                    if (18m.A1b(c3606Lvn.A0A)) {
                        mgv3 = MGV.A05;
                    } else {
                        mgv3 = MGV.A0N;
                    }
                    arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    it2 = arrayListA0z5.iterator();
                    while (it2.hasNext()) {
                        Fv7.A1Y(arrayListA0z3, it2);
                    }
                }
                arrayListA0z10.add(new 2IP(r510, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r511, (5tT) null, (String) null, arrayListA0z3, false));
                return new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false);
                z5 = false;
                if (z4) {
                    mq9 = (MQ6) QJb.A13(arrayListA0z11, 1);
                    if (mq9 != null) {
                        str5 = mq9.A04;
                    } else {
                        str5 = null;
                    }
                } else {
                    mq8 = (MQ6) QJb.A13(arrayListA0z11, 0);
                    if (mq8 != null) {
                        str5 = str18;
                    } else {
                        str5 = str18;
                    }
                }
                int iA011 = AbstractC5346Mmq.A06(r41, MGY.A2j, null);
                if (18m.A1b(c3606Lvn.A0A)) {
                    fA02 = 72.0f;
                } else if (18m.A1b(c3606Lvn.A05)) {
                    fA02 = AbstractC5346Mmq.A02(r41, MGW.A0N);
                } else {
                    fA02 = AbstractC5346Mmq.A02(r41, MGW.A0S);
                }
                float fA09 = AbstractC5346Mmq.A00(r41, MGT.A0C);
                fA03 = AbstractC5346Mmq.A02(r41, MGW.A0R);
                jA03 = Fv3.A03(fA09);
                float fFzs6 = r41.Fzs(jA03);
                long jA015 = Fv3.A03(fA02);
                r0 = 20Y.A0G(2H1.A09(2QL.A0Q(2H1.A0E(r210, jA015), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), jA015), iA011);
                if (fA03 > 0.0f) {
                    r0 = 2QL.A0F(r0, 1S9.A06(jA03), AbstractC5346Mmq.A06(r41, MGY.A28, null), Fv3.A03(fA03));
                }
                arrayListA0z10.add(new C3322LrC(r0, null, new NM0(r41, r42, r43, c4849Mcg2, c3606Lvn, arrayListA0z11, str5, str17, fA02, fFzs6, i6, 1, z10, z5, z4), jA03));
                1Rt r512 = 2H1.A0I(2QL.A0Q(r210, (1S9) null, fA0d2, (Float) null, (Float) null), AbstractC5346Mmq.A0K(r41, MGX.A0K));
                2JR r513 = 2JR.A03;
                arrayListA0z3 = 001.A0z();
                MGY mgy15 = MGY.A2d;
                function0 = c3606Lvn.A0A;
                if (18m.A1b(function0)) {
                    mgv2 = MGV.A0c;
                } else {
                    mgv2 = MGV.A0O;
                }
                str6 = c4843Mca2.A0E;
                if (str6 == null) {
                    str6 = "";
                }
                truncateAt2 = TextUtils.TruncateAt.END;
                r28 = 1QN.A07;
                r30 = 1RT.A03;
                gqK2 = GqK.A00;
                arrayListA0z3.add(new C3489Ltt(truncateAt2, null, null, r28, null, r30, mgy15, mgv2, gqK2, str6, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                if (18m.A1b(function0)) {
                    zA1W = 001.A1W(c4843Mca2.A05, 0Rv.A01);
                    if (18m.A1b(c3606Lvn.A05)) {
                        z6 = true;
                    } else {
                        if (AbstractC5346Mmq.A0P(r41, MGU.A0G)) {
                            z6 = false;
                        } else {
                            if (zA1W) {
                                c5144Mhj2 = c4843Mca2.A01;
                                if (c5144Mhj2 != null) {
                                    charSequenceA02 = "";
                                } else {
                                    charSequenceA02 = "";
                                }
                            } else if (AbstractC5346Mmq.A0P(r41, MGU.A0F)) {
                                qJaA0C = 001.A0z();
                                spannableStringBuilderA0A3 = Fv3.A0A(C5337Mmh.A01(c4849Mcg2, 18m.A00(Fv3.A05(r41)), false));
                                if (c4849Mcg2 != null) {
                                    num4 = c4849Mcg2.A0E;
                                    if (num4 != null) {
                                        A00(spannableStringBuilderA0A3);
                                        spannableStringBuilderA0A3.append((CharSequence) strA06);
                                    }
                                    r5 = C5337Mmh.A08(r41, c4849Mcg2);
                                    if (r5 != null) {
                                        SpannableStringBuilder spannableStringBuilderA05 = C5337Mmh.A00("", (String) r5.first, null, AbstractC1602L6v.A0D(r5));
                                        A00(spannableStringBuilderA0A3);
                                        spannableStringBuilderA0A3.append((CharSequence) spannableStringBuilderA05);
                                    }
                                }
                                if (spannableStringBuilderA0A3.length() > 0) {
                                    qJaA0C.add(new C3489Ltt(truncateAt2, null, null, r28, null, r30, MGY.A2p, MGV.A0N, gqK2, spannableStringBuilderA0A3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                }
                                if (c4849Mcg2 != null) {
                                    str10 = "";
                                } else {
                                    str10 = "";
                                }
                                if (str10.length() > 0) {
                                    c3489Ltt2 = new C3489Ltt(truncateAt2, null, null, r28, null, r30, MGY.A3U, MGV.A0N, gqK2, str10, null, null, null, null, null, 1, 0, 0, false, false, false, false);
                                    qJaA0C.add(c3489Ltt2);
                                }
                            } else {
                                charSequenceA02 = C5337Mmh.A01(c4849Mcg2, 18m.A00(Fv3.A05(r41)), AbstractC5346Mmq.A0P(r41, MGU.A0E));
                            }
                            mgy3 = MGY.A2p;
                            mgv5 = MGV.A05;
                            jA07 = 2J6.A06();
                            qJaA0C = 3Bc.A0C(new 1Jx[]{new C3489Ltt(truncateAt2, null, ANS.A0P(r210, jA07), r28, null, r30, mgy3, mgv5, gqK2, charSequenceA02, null, null, null, null, null, 1, 0, 0, false, false, false, false)});
                            if (!zA1W) {
                                c3489Ltt2 = new C3489Ltt(null, null, ANS.A0P(r210, jA07), r28, null, r30, mgy3, mgv5, gqK2, C5337Mmh.A00("", (String) r4.first, null, AbstractC1602L6v.A0D(r4)), null, null, null, null, null, 1, 0, 0, false, false, false, false);
                                qJaA0C.add(c3489Ltt2);
                            }
                        }
                        it4 = qJaA0C.iterator();
                        while (it4.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it4);
                        }
                    }
                    if (zA1W) {
                        c5144Mhj3 = c4843Mca2.A01;
                        if (c5144Mhj3 != null) {
                            str13 = c5144Mhj3.A01;
                            charSequenceA00 = str13;
                            if (str13 == null) {
                                charSequenceA00 = "";
                            }
                        } else {
                            charSequenceA00 = "";
                        }
                    } else if (z6) {
                        charSequenceA00 = "";
                        if (c4849Mcg2 != null) {
                            num6 = c4849Mcg2.A0E;
                            if (num6 != null) {
                                strA08 = "";
                            } else {
                                strA08 = "";
                            }
                            String str111 = c4849Mcg2.A0F;
                            if (str111 != null) {
                            }
                            r7 = C5337Mmh.A08(r41, c4849Mcg2);
                            if (r7 == null) {
                                List listA13 = 7Bs.A11(strA08, str12);
                                arrayListA0z6 = 001.A0z();
                                it5 = listA13.iterator();
                                while (it5.hasNext()) {
                                    7Bu.A1A(arrayListA0z6, it5);
                                }
                                charSequenceA00 = QJb.A14(" · ", "", "", arrayListA0z6);
                            } else {
                                charSequenceA00 = C5337Mmh.A00(strA08, (String) r7.first, str12, AbstractC1602L6v.A0D(r7));
                            }
                        }
                    } else if (c4849Mcg2 == null) {
                        charSequenceA00 = "";
                    } else {
                        float fA010 = 18m.A00(Fv3.A05(r41));
                        spannableStringBuilder2 = new SpannableStringBuilder();
                        charSequenceA03 = C5337Mmh.A01(c4849Mcg2, fA010, false);
                        if (charSequenceA03.length() > 0) {
                            spannableStringBuilder2.append(charSequenceA03);
                        }
                        num5 = c4849Mcg2.A0E;
                        if (num5 != null) {
                            A00(spannableStringBuilder2);
                            spannableStringBuilder2.append((CharSequence) strA07);
                        }
                        r6 = C5337Mmh.A08(r41, c4849Mcg2);
                        charSequenceA00 = spannableStringBuilder2;
                        if (r6 != null) {
                            str11 = (String) r6.first;
                            charSequenceA00 = spannableStringBuilder2;
                            if (str11 != null) {
                                A00(spannableStringBuilder2);
                                spannableStringBuilder2.append((CharSequence) str11);
                                charSequenceA00 = spannableStringBuilder2;
                            }
                        }
                    }
                    if (charSequenceA00.length() == 0) {
                        qJaA0C = QJa.A00;
                    } else {
                        qJaA0C = Collections.singletonList(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A06()), r28, null, r30, MGY.A2p, MGV.A0N, gqK2, charSequenceA00, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    }
                    it4 = qJaA0C.iterator();
                    while (it4.hasNext()) {
                        Fv7.A1Y(arrayListA0z3, it4);
                    }
                } else {
                    if (c4849Mcg2 != null) {
                        d = c4843Mca2.A02;
                        if (c4849Mcg2 != null) {
                            num2 = c4849Mcg2.A0E;
                            if (num2 == null) {
                                strA04 = C5337Mmh.A03(num2);
                            }
                        }
                        if (strA04 == null) {
                            strA04 = "";
                        }
                        if (c4849Mcg2 == null) {
                        }
                        arrayListA0z4 = 001.A0z();
                        zA1V = false;
                        if (d != null) {
                            arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                        }
                        Dhi.A1F(strA04, arrayListA0z4);
                        Dhi.A1F(str20, arrayListA0z4);
                        arrayListA0z5 = 001.A0z();
                        if (!arrayListA0z4.isEmpty()) {
                            spannableStringBuilder = new SpannableStringBuilder();
                            if (d != null) {
                                spannableStringBuilder.append((CharSequence) "★ ");
                                AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                            }
                            spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                            MGY mgy16 = MGY.A2p;
                            if (18m.A1b(c3606Lvn.A0A)) {
                                mgv4 = MGV.A05;
                            } else {
                                mgv4 = MGV.A0N;
                            }
                            arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy16, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        }
                        if (c4849Mcg2 != null) {
                            zA1V = 18m.A1V(c4849Mcg2.A04, true);
                            num3 = c4849Mcg2.A0D;
                            if (num3 == null) {
                                num3 = c4843Mca2.A06;
                            }
                        } else {
                            num3 = c4843Mca2.A06;
                        }
                        if (zA1V) {
                            if (num3 != null) {
                                if (num3 == 0Rv.A00) {
                                    strA0I = 2ZT.A0I(r41, 2132029584);
                                    mgy2 = MGY.A12;
                                    str8 = c4843Mca2.A0H;
                                    if (str8 != null) {
                                        timeZone = TimeZone.getDefault();
                                    } else {
                                        timeZone = TimeZone.getDefault();
                                    }
                                    calendar = Calendar.getInstance(timeZone);
                                    switch (calendar.get(7)) {
                                        case TonePalette.NEUTRAL /* 1 */:
                                            mcm = MCM.SUNDAY;
                                            int i11119 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi11114 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi11114.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                            mcm = MCM.MONDAY;
                                            int i111110 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi11115 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi11115.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 3:
                                            mcm = MCM.TUESDAY;
                                            int i111111 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi11116 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi11116.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 4:
                                            mcm = MCM.WEDNESDAY;
                                            int i111112 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi11117 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi11117.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 5:
                                            mcm = MCM.THURSDAY;
                                            int i111113 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi11118 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi11118.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 6:
                                            mcm = MCM.FRIDAY;
                                            int i111114 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi11119 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi11119.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 7:
                                            mcm = MCM.SATURDAY;
                                            int i111115 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111110 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111110.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                    }
                                    spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                    iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                    if (iA0V >= 0) {
                                        if (strA05 != null) {
                                            spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                            mgy2 = MGY.A2p;
                                        }
                                    } else if (strA05 != null) {
                                        mgy2 = MGY.A2p;
                                    }
                                    if (18m.A1b(c3606Lvn.A0A)) {
                                        mgv3 = MGV.A05;
                                    } else {
                                        mgv3 = MGV.A0N;
                                    }
                                    arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                } else if (num3 == 0Rv.A01) {
                                    strA0I = 2ZT.A0I(r41, 2132029583);
                                    mgy2 = MGY.A15;
                                }
                            }
                            it2 = arrayListA0z5.iterator();
                            while (it2.hasNext()) {
                                Fv7.A1Y(arrayListA0z3, it2);
                            }
                        } else {
                            strA0I = 2ZT.A0I(r41, 2132029585);
                            mgy2 = MGY.A25;
                        }
                        strA05 = null;
                        strA0z = strA0I;
                        spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                        iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                        if (iA0V >= 0) {
                            if (strA05 != null) {
                                spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                mgy2 = MGY.A2p;
                            }
                        } else if (strA05 != null) {
                            mgy2 = MGY.A2p;
                        }
                        if (18m.A1b(c3606Lvn.A0A)) {
                            mgv3 = MGV.A05;
                        } else {
                            mgv3 = MGV.A0N;
                        }
                        arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        it2 = arrayListA0z5.iterator();
                        while (it2.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it2);
                        }
                    } else {
                        d = c4843Mca2.A02;
                        if (c4849Mcg2 != null) {
                            num2 = c4849Mcg2.A0E;
                            if (num2 == null) {
                                strA04 = C5337Mmh.A03(num2);
                            }
                        }
                        if (strA04 == null) {
                            strA04 = "";
                        }
                        if (c4849Mcg2 == null) {
                        }
                        arrayListA0z4 = 001.A0z();
                        zA1V = false;
                        if (d != null) {
                            arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                        }
                        Dhi.A1F(strA04, arrayListA0z4);
                        Dhi.A1F(str20, arrayListA0z4);
                        arrayListA0z5 = 001.A0z();
                        if (!arrayListA0z4.isEmpty()) {
                            spannableStringBuilder = new SpannableStringBuilder();
                            if (d != null) {
                                spannableStringBuilder.append((CharSequence) "★ ");
                                AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                            }
                            spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                            MGY mgy17 = MGY.A2p;
                            if (18m.A1b(c3606Lvn.A0A)) {
                                mgv4 = MGV.A05;
                            } else {
                                mgv4 = MGV.A0N;
                            }
                            arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy17, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        }
                        if (c4849Mcg2 != null) {
                            zA1V = 18m.A1V(c4849Mcg2.A04, true);
                            num3 = c4849Mcg2.A0D;
                            if (num3 == null) {
                                num3 = c4843Mca2.A06;
                            }
                        } else {
                            num3 = c4843Mca2.A06;
                        }
                        if (zA1V) {
                            if (num3 != null) {
                                if (num3 == 0Rv.A00) {
                                    strA0I = 2ZT.A0I(r41, 2132029584);
                                    mgy2 = MGY.A12;
                                    str8 = c4843Mca2.A0H;
                                    if (str8 != null) {
                                        timeZone = TimeZone.getDefault();
                                    } else {
                                        timeZone = TimeZone.getDefault();
                                    }
                                    calendar = Calendar.getInstance(timeZone);
                                    switch (calendar.get(7)) {
                                        case TonePalette.NEUTRAL /* 1 */:
                                            mcm = MCM.SUNDAY;
                                            int i111116 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111111 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111111.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                            mcm = MCM.MONDAY;
                                            int i111117 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111112 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111112.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 3:
                                            mcm = MCM.TUESDAY;
                                            int i111118 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111113 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111113.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 4:
                                            mcm = MCM.WEDNESDAY;
                                            int i111119 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111114 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111114.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 5:
                                            mcm = MCM.THURSDAY;
                                            int i1111110 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111115 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111115.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 6:
                                            mcm = MCM.FRIDAY;
                                            int i1111111 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111116 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111116.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                        case 7:
                                            mcm = MCM.SATURDAY;
                                            int i1111112 = (calendar.get(11) * 60) + calendar.get(12);
                                            list4 = c4843Mca2.A0I;
                                            if (list4 != null) {
                                                it3 = list4.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        next = it3.next();
                                                        C4381MNi c4381MNi111117 = (C4381MNi) next;
                                                        c4382MNj2 = c4381MNi111117.A01;
                                                        if (c4382MNj2 == null) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                c4381MNi = (C4381MNi) next;
                                                if (c4381MNi == null) {
                                                }
                                            }
                                            break;
                                    }
                                    spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                    iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                    if (iA0V >= 0) {
                                        if (strA05 != null) {
                                            spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                            mgy2 = MGY.A2p;
                                        }
                                    } else if (strA05 != null) {
                                        mgy2 = MGY.A2p;
                                    }
                                    if (18m.A1b(c3606Lvn.A0A)) {
                                        mgv3 = MGV.A05;
                                    } else {
                                        mgv3 = MGV.A0N;
                                    }
                                    arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                                } else if (num3 == 0Rv.A01) {
                                    strA0I = 2ZT.A0I(r41, 2132029583);
                                    mgy2 = MGY.A15;
                                }
                            }
                            it2 = arrayListA0z5.iterator();
                            while (it2.hasNext()) {
                                Fv7.A1Y(arrayListA0z3, it2);
                            }
                        } else {
                            strA0I = 2ZT.A0I(r41, 2132029585);
                            mgy2 = MGY.A25;
                        }
                        strA05 = null;
                        strA0z = strA0I;
                        spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                        iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                        if (iA0V >= 0) {
                            if (strA05 != null) {
                                spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                mgy2 = MGY.A2p;
                            }
                        } else if (strA05 != null) {
                            mgy2 = MGY.A2p;
                        }
                        if (18m.A1b(c3606Lvn.A0A)) {
                            mgv3 = MGV.A05;
                        } else {
                            mgv3 = MGV.A0N;
                        }
                        arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        it2 = arrayListA0z5.iterator();
                        while (it2.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it2);
                        }
                    }
                    num2 = c4843Mca2.A07;
                    if (num2 == null) {
                        strA04 = null;
                    } else {
                        strA04 = C5337Mmh.A03(num2);
                    }
                    if (strA04 == null) {
                        strA04 = "";
                    }
                    if (c4849Mcg2 == null) {
                    }
                    arrayListA0z4 = 001.A0z();
                    zA1V = false;
                    if (d != null) {
                        arrayListA0z4.add(String.format(Locale.ROOT, "%.1f", Dhh.A1b(Double.valueOf(d.doubleValue()), 1)));
                    }
                    Dhi.A1F(strA04, arrayListA0z4);
                    Dhi.A1F(str20, arrayListA0z4);
                    arrayListA0z5 = 001.A0z();
                    if (!arrayListA0z4.isEmpty()) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        if (d != null) {
                            spannableStringBuilder.append((CharSequence) "★ ");
                            AbstractC1601L6u.A1G(spannableStringBuilder, AbstractC5346Mmq.A06(r41, MGY.A16, null), 0, 1, 33);
                        }
                        spannableStringBuilder.append((CharSequence) QJb.A14(" · ", "", "", arrayListA0z4));
                        MGY mgy18 = MGY.A2p;
                        if (18m.A1b(c3606Lvn.A0A)) {
                            mgv4 = MGV.A05;
                        } else {
                            mgv4 = MGV.A0N;
                        }
                        arrayListA0z5.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy18, mgv4, gqK2, spannableStringBuilder, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    }
                    if (c4849Mcg2 != null) {
                        zA1V = 18m.A1V(c4849Mcg2.A04, true);
                        num3 = c4849Mcg2.A0D;
                        if (num3 == null) {
                            num3 = c4843Mca2.A06;
                        }
                    } else {
                        num3 = c4843Mca2.A06;
                    }
                    if (zA1V) {
                        if (num3 != null) {
                            if (num3 == 0Rv.A00) {
                                strA0I = 2ZT.A0I(r41, 2132029584);
                                mgy2 = MGY.A12;
                                str8 = c4843Mca2.A0H;
                                if (str8 != null) {
                                    timeZone = TimeZone.getDefault();
                                } else {
                                    timeZone = TimeZone.getDefault();
                                }
                                calendar = Calendar.getInstance(timeZone);
                                switch (calendar.get(7)) {
                                    case TonePalette.NEUTRAL /* 1 */:
                                        mcm = MCM.SUNDAY;
                                        int i1111113 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi111118 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi111118.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        mcm = MCM.MONDAY;
                                        int i1111114 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi111119 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi111119.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 3:
                                        mcm = MCM.TUESDAY;
                                        int i1111115 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi1111110 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi1111110.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 4:
                                        mcm = MCM.WEDNESDAY;
                                        int i1111116 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi1111111 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi1111111.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 5:
                                        mcm = MCM.THURSDAY;
                                        int i1111117 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi1111112 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi1111112.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 6:
                                        mcm = MCM.FRIDAY;
                                        int i1111118 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi1111113 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi1111113.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                    case 7:
                                        mcm = MCM.SATURDAY;
                                        int i1111119 = (calendar.get(11) * 60) + calendar.get(12);
                                        list4 = c4843Mca2.A0I;
                                        if (list4 != null) {
                                            it3 = list4.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    next = it3.next();
                                                    C4381MNi c4381MNi1111114 = (C4381MNi) next;
                                                    c4382MNj2 = c4381MNi1111114.A01;
                                                    if (c4382MNj2 == null) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            c4381MNi = (C4381MNi) next;
                                            if (c4381MNi == null) {
                                            }
                                        }
                                        break;
                                }
                                spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                                iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                                if (iA0V >= 0) {
                                    if (strA05 != null) {
                                        spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                                        mgy2 = MGY.A2p;
                                    }
                                } else if (strA05 != null) {
                                    mgy2 = MGY.A2p;
                                }
                                if (18m.A1b(c3606Lvn.A0A)) {
                                    mgv3 = MGV.A05;
                                } else {
                                    mgv3 = MGV.A0N;
                                }
                                arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                            } else if (num3 == 0Rv.A01) {
                                strA0I = 2ZT.A0I(r41, 2132029583);
                                mgy2 = MGY.A15;
                            }
                        }
                        it2 = arrayListA0z5.iterator();
                        while (it2.hasNext()) {
                            Fv7.A1Y(arrayListA0z3, it2);
                        }
                    } else {
                        strA0I = 2ZT.A0I(r41, 2132029585);
                        mgy2 = MGY.A25;
                    }
                    strA05 = null;
                    strA0z = strA0I;
                    spannableStringBuilderA0A2 = Fv3.A0A(strA0z);
                    iA0V = QJX.A0V(strA0z, strA0I, 0, false);
                    if (iA0V >= 0) {
                        if (strA05 != null) {
                            spannableStringBuilderA0A2.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r41, mgy2, null)), iA0V, strA0I.length() + iA0V, 33);
                            mgy2 = MGY.A2p;
                        }
                    } else if (strA05 != null) {
                        mgy2 = MGY.A2p;
                    }
                    if (18m.A1b(c3606Lvn.A0A)) {
                        mgv3 = MGV.A05;
                    } else {
                        mgv3 = MGV.A0N;
                    }
                    arrayListA0z5.add(new C3489Ltt(null, null, ANS.A0P(r210, 2J6.A0d(2)), r28, null, r30, mgy2, mgv3, gqK2, spannableStringBuilderA0A2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    it2 = arrayListA0z5.iterator();
                    while (it2.hasNext()) {
                        Fv7.A1Y(arrayListA0z3, it2);
                    }
                }
                arrayListA0z10.add(new 2IP(r512, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r513, (5tT) null, (String) null, arrayListA0z3, false));
                return new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false);
            case 17:
                C4023M8u.A05.A00((Context) this.A00, new C4790Mbh((InterfaceC6707NSb) this.A02, new C4791Mbi((N5H) this.A03, (C6403NEb) this.A01, C6567NMp.A08(134), (C5309Mm7) this.A05), (fum) this.A04, true));
                break;
            default:
                2np r45 = (2np) this.A00;
                Dhj.A14(r45);
                2Vu r46 = (2Vu) this.A02;
                String strA0x = Fv3.A0x(r46);
                C3551Luu c3551Luu = (C3551Luu) this.A05;
                r46.A02(c3551Luu.A05);
                String str21 = c3551Luu.A05;
                int iA1U = 18m.A1U(str21, strA0x);
                if (!str21.startsWith(strA0x) || strA0x.length() == 0) {
                    XLx xLx = c3551Luu.A04;
                    if (xLx != null && (lithoScrollView = xLx.A01) != null) {
                        lithoScrollView.A0N(33);
                    }
                    r8 = (2Vu) this.A01;
                    Integer numValueOf = Integer.valueOf(iA1U);
                    r8.A02(numValueOf);
                    Fv3.A1Y(this.A03, numValueOf);
                    Fv3.A1Y(this.A04, numValueOf);
                    String str22 = c3551Luu.A05;
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    characterInstance.setText(str22);
                    int i20 = 0;
                    while (characterInstance.next() != -1) {
                        i20++;
                    }
                    int i21 = i20 + 5;
                    jA04 = c3551Luu.A01 * ((long) i21);
                    iArr = new int[]{iA1U, i21};
                } else {
                    String str23 = c3551Luu.A05;
                    BreakIterator characterInstance2 = BreakIterator.getCharacterInstance();
                    characterInstance2.setText(str23);
                    int i22 = 0;
                    while (characterInstance2.next() != -1) {
                        i22++;
                    }
                    int i23 = i22 + 5;
                    BreakIterator characterInstance3 = BreakIterator.getCharacterInstance();
                    characterInstance3.setText(strA0x);
                    int i24 = 0;
                    while (characterInstance3.next() != -1) {
                        i24++;
                    }
                    r8 = (2Vu) this.A01;
                    if (Fv7.A04(r8) > i24) {
                        Integer numValueOf2 = Integer.valueOf(i24);
                        r8.A02(numValueOf2);
                        Fv3.A1Y(this.A03, numValueOf2);
                    }
                    int iMin = Math.min(Fv7.A04(r8), i24);
                    jA04 = c3551Luu.A01 * ((long) (i23 - Fv7.A04(r8)));
                    iArr = new int[]{iMin, i23};
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
                AbstractC1601L6u.A1C(valueAnimatorOfInt);
                valueAnimatorOfInt.setDuration(jA04);
                L7F.A01(valueAnimatorOfInt, r8, 49);
                C1677L9t.A00(valueAnimatorOfInt, c3551Luu, 13);
                r45.A03(valueAnimatorOfInt);
                if (c3551Luu.A07 && (animatorA07 = AbstractC1601L6u.A07(r45)) != null) {
                    0Hq.A00(animatorA07);
                }
                return Fv3.A0K(NMD.A00(r45, 52));
        }
        return Unit.INSTANCE;
    }
}
