package com.facebook.presence.status.creation.composer.viewmodel;

import X.001;
import X.002;
import X.02y;
import X.04M;
import X.0Bb;
import X.0I6;
import X.0K2;
import X.0MK;
import X.0Rv;
import X.0S4;
import X.0V3;
import X.0ZN;
import X.0ry;
import X.18k;
import X.18l;
import X.18m;
import X.195;
import X.19H;
import X.19I;
import X.19h;
import X.1B2;
import X.1EX;
import X.1Ef;
import X.1Eu;
import X.1F2;
import X.1G9;
import X.1HI;
import X.1HN;
import X.2OW;
import X.39B;
import X.39H;
import X.3Bc;
import X.3Bd;
import X.3Bf;
import X.4NS;
import X.5Bx;
import X.5Jf;
import X.5Oq;
import X.5yS;
import X.5z9;
import X.7Br;
import X.7Hy;
import X.7Yu;
import X.ANR;
import X.ANS;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.C2379Lb2;
import X.C2518LdT;
import X.C2519LdU;
import X.C4321MKs;
import X.C4692MZz;
import X.C5332Mmc;
import X.C5412MpT;
import X.C5785MvV;
import X.C5832MwG;
import X.C6436NGe;
import X.C6611NOi;
import X.Dhg;
import X.Dhh;
import X.EnumC4243MHs;
import X.Fuk;
import X.HqD;
import X.L7B;
import X.L8I;
import X.MBL;
import X.MHS;
import X.MS7;
import X.MVF;
import X.NGT;
import X.NHX;
import X.NIB;
import X.QJX;
import X.QJa;
import X.QJb;
import X.QJc;
import X.R4O;
import X.Rmz;
import X.Rnc;
import X.Ro1;
import X.Yoq;
import X.aaE;
import X.csz;
import android.content.BroadcastReceiver;
import android.text.format.DateUtils;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import com.facebook.presence.status.data.activity.model.StatusActivityModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusComposerViewModel extends ViewModel {
    public static final Map A10 = 4NS.A0M(new 02y[]{02y.A00(2132036548, "add_status"), 02y.A00(2132038429, "add_a_song"), 02y.A00(2132038440, "whats_new"), 02y.A00(2132038434, "last_pic_you_took"), 02y.A00(2132038432, "highlight_of_your_day"), 02y.A00(2132038435, "latest_obsession"), 02y.A00(2132038431, "currently_watching"), 02y.A00(2132038430, "best_thing_you_ate"), 02y.A00(2132038428, "a_pic_from_today"), 02y.A00(2132038437, "song_on_repeat"), 02y.A00(2132038433, "hot_take"), 02y.A00(2132038438, "todays_mood"), 02y.A00(2132038439, "weekend_plans"), 02y.A00(2132038436, "photo_dump")});
    public static volatile String A11;
    public FbUserSession A00;
    public AudienceType A01;
    public NotesAudienceControlType A02;
    public C2379Lb2 A03;
    public C4321MKs A04;
    public C5332Mmc A05;
    public StatusElementModel.StatusActivityElementModel A06;
    public StatusElementModel A07;
    public StatusElementType A08;
    public 0Bb A09;
    public Boolean A0A;
    public Integer A0B;
    public String A0C;
    public String A0D;
    public List A0E;
    public List A0F;
    public List A0G;
    public List A0H;
    public List A0I;
    public List A0J;
    public List A0K;
    public Map A0L;
    public 5Oq A0M;
    public 5Jf A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public 5Jf A0b;
    public boolean A0c;
    public final C4692MZz A0o;
    public final 0V3 A0p;
    public final 5z9 A0q;
    public final Yoq A0r;
    public final Yoq A0s;
    public final Yoq A0t;
    public final Yoq A0u;
    public final Fuk A0v;
    public final Fuk A0w;
    public final Fuk A0x;
    public final Fuk A0y;
    public final Fuk A0z;
    public final 19I A0k = 19H.A00(213751);
    public final 19I A0g = 19H.A00(147715);
    public final 19I A0d = 19H.A00(196624);
    public final 19I A0m = 19h.A00(98874);
    public final 19I A0f = 19h.A00(98853);
    public final 19I A0j = 19H.A00(165492);
    public final 19I A0i = 19h.A00(131434);
    public final 19I A0n = 19h.A00(131435);
    public final 19I A0e = 19H.A00(82143);
    public final 19I A0h = 19H.A00(196726);
    public final 19I A0l = 19h.A00(181333);

    public StatusComposerViewModel() {
        0V3[] r0 = StatusElementModel.StatusActivityElementModel.A0B;
        StatusElementModel.StatusActivityElementModel statusActivityElementModel = new StatusElementModel.StatusActivityElementModel((StatusElementType) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, 18l.A0f(), (List) null, false, false);
        this.A06 = statusActivityElementModel;
        this.A0G = Collections.singletonList(statusActivityElementModel);
        QJa qJa = QJa.A00;
        this.A0H = qJa;
        this.A0I = qJa;
        this.A0K = qJa;
        this.A0L = 4NS.A0N();
        this.A0W = true;
        this.A0q = new 1HN((5Jf) null);
        3Bf r1 = Dhg.A11(MBL.IDLE);
        this.A0r = r1;
        this.A0w = Dhg.A10((5Jf) null, r1);
        this.A0p = L7B.A05(0Rv.A0C, 60);
        this.A0O = true;
        3Bf r2 = Dhg.A11(new C2518LdT(null, null, null, null, null, Collections.singletonList(this.A06), qJa, qJa, 50, true, true, true, false, false, false, true, true, false));
        this.A0t = r2;
        this.A0y = Dhg.A10((5Jf) null, r2);
        Integer num = 0Rv.A00;
        AudienceType audienceType = MVF.A00;
        3Bf r3 = Dhg.A11(new C2519LdU(audienceType, null, num, "", null, qJa, qJa, qJa, 0, 60, 40, true, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, true, false, false, false, false, false, false, false, false, false));
        this.A0u = r3;
        this.A0z = Dhg.A10((5Jf) null, r3);
        this.A01 = audienceType;
        C4692MZz c4692MZz = new C4692MZz();
        this.A0o = c4692MZz;
        this.A0v = c4692MZz.A04;
        3Bf r4 = 3Bd.A00(qJa);
        this.A0s = r4;
        this.A0x = Dhg.A10((5Jf) null, r4);
    }

    public static final StatusElementModel.StatusActivityElementModel A00(StatusComposerViewModel statusComposerViewModel) {
        Integer num = statusComposerViewModel.A0B;
        0V3[] r0 = StatusElementModel.StatusActivityElementModel.A0B;
        return new StatusElementModel.StatusActivityElementModel((StatusElementType) null, (Integer) null, num, (String) null, (String) null, (String) null, (String) null, 18l.A0f(), (List) null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    public static final Object A01(StatusComposerViewModel statusComposerViewModel, 5Bx r6, 5Oq r7) {
        C6436NGe c6436NGeA00;
        Object obj;
        if (r6 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r6;
            if (c6436NGeA00.$t == 1) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(statusComposerViewModel, r6, 1);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(statusComposerViewModel, r6, 1);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(statusComposerViewModel, r6, 1);
        }
        Object objAQi = c6436NGeA00.A02;
        1HI r1 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objAQi);
            c6436NGeA00.A01 = r7;
            c6436NGeA00.A00 = 1;
            objAQi = r7.AQi(c6436NGeA00);
            obj = r7;
            if (objAQi == r1) {
                return r1;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            Object obj2 = c6436NGeA00.A01;
            04M.A01(objAQi);
            obj = obj2;
        }
        if ((objAQi instanceof C5785MvV) && statusComposerViewModel.A0M == obj) {
            statusComposerViewModel.A0a();
        }
        return Unit.INSTANCE;
    }

    public static final List A02(StatusComposerViewModel statusComposerViewModel) {
        List list = statusComposerViewModel.A0G;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            StatusElementModel statusElementModel = (StatusElementModel) obj;
            if (A0Q(statusElementModel)) {
                String strA01 = statusElementModel.A01();
                StatusElementModel statusElementModel2 = statusComposerViewModel.A07;
                if (!csz.areEqual(strA01, statusElementModel2 != null ? statusElementModel2.A01() : null)) {
                }
            }
            arrayListA0z.add(obj);
        }
        return arrayListA0z;
    }

    public static final List A03(StatusComposerViewModel statusComposerViewModel, List list) {
        List list2 = statusComposerViewModel.A0H;
        ArrayList arrayListA02 = 39B.A02(list2);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayListA02.add(((StatusElementModel.StatusEmojiElementModel) it.next()).A01);
        }
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (!arrayListA02.contains(obj)) {
                arrayListA0z.add(obj);
            }
        }
        return arrayListA0z;
    }

    public static final void A04(StatusComposerViewModel statusComposerViewModel) {
        if (statusComposerViewModel.A0I.isEmpty()) {
            return;
        }
        List list = statusComposerViewModel.A0G;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1603L6w.A1W(arrayListA0z, it);
        }
        if (arrayListA0z.size() == 1 && (QJb.A0x(arrayListA0z) instanceof StatusElementModel.StatusActivityElementModel)) {
            return;
        }
        statusComposerViewModel.A0V();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    public static final void A05(StatusComposerViewModel statusComposerViewModel) throws 0S4 {
        String str;
        if (statusComposerViewModel.A0U) {
            return;
        }
        statusComposerViewModel.A0U = true;
        0MK r6 = statusComposerViewModel.A0i.A00;
        Rnc rnc = (Rnc) r6.get();
        FbUserSession fbUserSession = statusComposerViewModel.A00;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        R4O r4o = R4O.A04;
        AudienceType audienceTypeA02 = rnc.A02(fbUserSession, r4o);
        if (audienceTypeA02 != null) {
            statusComposerViewModel.A01 = audienceTypeA02;
        }
        AudienceType audienceType = statusComposerViewModel.A01;
        AudienceType audienceType2 = AudienceType.A04;
        if (audienceType == audienceType2) {
            Rnc rnc2 = (Rnc) r6.get();
            FbUserSession fbUserSession2 = statusComposerViewModel.A00;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            String strDA3 = Rnc.A00(rnc2).DA3(Rnc.A01(fbUserSession2, r4o, "name"));
            Rnc rnc3 = (Rnc) r6.get();
            FbUserSession fbUserSession3 = statusComposerViewModel.A00;
            if (fbUserSession3 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            String strDA4 = Rnc.A00(rnc3).DA3(Rnc.A01(fbUserSession3, r4o, "icon"));
            C2379Lb2 c2379Lb2 = new C2379Lb2();
            c2379Lb2.A01 = strDA3;
            c2379Lb2.A00 = strDA4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            statusComposerViewModel.A03 = c2379Lb2;
            Rnc rnc4 = (Rnc) r6.get();
            FbUserSession fbUserSession4 = statusComposerViewModel.A00;
            if (fbUserSession4 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            String strA03 = rnc4.A03(fbUserSession4, r4o);
            AudienceType audienceType3 = statusComposerViewModel.A01;
            if (strA03 != null) {
                str = strA03;
                if (audienceType3 != audienceType2) {
                    str = null;
                }
            } else {
                str = null;
            }
            statusComposerViewModel.A0D = str;
            A0B(statusComposerViewModel, strA03);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0227  */
    /* JADX WARN: Code duplicated, block: B:109:0x023e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0249  */
    /* JADX WARN: Code duplicated, block: B:123:0x026d  */
    /* JADX WARN: Code duplicated, block: B:126:0x027a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0282  */
    /* JADX WARN: Code duplicated, block: B:130:0x0290  */
    /* JADX WARN: Code duplicated, block: B:132:0x0299  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:156:0x030c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0314  */
    /* JADX WARN: Code duplicated, block: B:159:0x031a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0326  */
    /* JADX WARN: Code duplicated, block: B:163:0x032e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0340  */
    /* JADX WARN: Code duplicated, block: B:167:0x0346 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x0348  */
    /* JADX WARN: Code duplicated, block: B:172:0x035a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0364  */
    /* JADX WARN: Code duplicated, block: B:175:0x036a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0380 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0382  */
    /* JADX WARN: Code duplicated, block: B:181:0x038a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x038c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0394  */
    /* JADX WARN: Code duplicated, block: B:185:0x0399  */
    /* JADX WARN: Code duplicated, block: B:187:0x039f  */
    /* JADX WARN: Code duplicated, block: B:191:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:193:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:195:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:197:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:203:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:205:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:207:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:208:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:209:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:211:0x0402  */
    /* JADX WARN: Code duplicated, block: B:216:0x0421 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x046a  */
    /* JADX WARN: Code duplicated, block: B:231:0x0472  */
    /* JADX WARN: Code duplicated, block: B:233:0x047b  */
    /* JADX WARN: Code duplicated, block: B:235:0x0483  */
    /* JADX WARN: Code duplicated, block: B:237:0x0491  */
    /* JADX WARN: Code duplicated, block: B:240:0x049e  */
    /* JADX WARN: Code duplicated, block: B:242:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:244:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:247:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:249:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:250:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:252:0x04ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:258:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:260:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:262:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:264:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:265:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:268:0x0500 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x0508  */
    /* JADX WARN: Code duplicated, block: B:274:0x0510  */
    /* JADX WARN: Code duplicated, block: B:276:0x0514  */
    /* JADX WARN: Code duplicated, block: B:278:0x0518  */
    /* JADX WARN: Code duplicated, block: B:280:0x051c  */
    /* JADX WARN: Code duplicated, block: B:282:0x0520  */
    /* JADX WARN: Code duplicated, block: B:284:0x052c  */
    /* JADX WARN: Code duplicated, block: B:287:0x053a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:290:0x0540  */
    /* JADX WARN: Code duplicated, block: B:292:0x0544 A[PHI: r40
      0x0544: PHI (r40v3 boolean) = (r40v0 boolean), (r40v4 boolean) binds: [B:291:0x0542, B:289:0x053e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:297:0x0554  */
    /* JADX WARN: Code duplicated, block: B:300:0x055a  */
    /* JADX WARN: Code duplicated, block: B:303:0x0568  */
    /* JADX WARN: Code duplicated, block: B:305:0x0570  */
    /* JADX WARN: Code duplicated, block: B:307:0x057e  */
    /* JADX WARN: Code duplicated, block: B:310:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:316:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:318:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:319:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:321:0x0608  */
    /* JADX WARN: Code duplicated, block: B:323:0x061e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:93:0x0201  */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:195:0x03c8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:242:0x04a2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:274:0x0510, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:278:0x0518, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:282:0x0520, please report this as an issue */
    public static final void A06(StatusComposerViewModel statusComposerViewModel) {
        5yS r4;
        long j;
        FbUserSession fbUserSession;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        2OW r2;
        boolean z8;
        StatusElementModel.StatusActivityElementModel statusActivityElementModel;
        int iA00;
        0ry r3;
        long j2;
        boolean zA1Y;
        boolean z9;
        2OW r7;
        0ry r5;
        int iOrdinal;
        5yS r0;
        long j3;
        boolean z10;
        0ry r6;
        2OW r8;
        FbUserSession fbUserSession2;
        boolean zA07;
        boolean z11;
        Integer num;
        0MK r9;
        Ro1 ro1;
        FbUserSession fbUserSession3;
        boolean zA1X;
        boolean z12;
        String dateTime;
        boolean z13;
        boolean z14;
        2OW r10;
        boolean zA0N;
        boolean z15;
        boolean zA0O;
        boolean z16;
        Yoq yoq;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean zA0K;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        QJa qJa;
        QJa qJa2;
        2OW r11;
        boolean zA0o;
        Rmz rmzA0W;
        C5332Mmc c5332Mmc;
        0I6 r12;
        Ro1 ro2;
        FbUserSession fbUserSession4;
        0ry r1;
        long j4;
        Ro1 ro3;
        FbUserSession fbUserSession5;
        39H r13;
        FbUserSession fbUserSession6;
        StatusElementModel.StatusActivityElementModel statusActivityElementModel2;
        String str;
        StatusElementModel.StatusActivityElementModel statusActivityElementModel3;
        List listA01 = statusComposerViewModel.A0Y ? statusComposerViewModel.A0F : statusComposerViewModel.A0E;
        if (listA01 == null || listA01.isEmpty()) {
            if (A0K(statusComposerViewModel)) {
                List listA02 = A02(statusComposerViewModel);
                if (statusComposerViewModel.A0H.isEmpty()) {
                    ArrayList arrayListA0z = 001.A0z();
                    Iterator it = listA02.iterator();
                    while (it.hasNext()) {
                        AbstractC1602L6v.A1U(arrayListA0z, it);
                    }
                    ArrayList arrayListA0z2 = 001.A0z();
                    for (Object obj : arrayListA0z) {
                        if (((StatusElementModel.StatusActivityElementModel) obj).A04 == null) {
                            arrayListA0z2.add(obj);
                        }
                    }
                    if (arrayListA0z2.size() == listA02.size() && (!(arrayListA0z2 instanceof Collection) || !arrayListA0z2.isEmpty())) {
                        Iterator it2 = arrayListA0z2.iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            String str2 = ((StatusElementModel.StatusActivityElementModel) it2.next()).A07;
                            if (str2 != null && !QJX.A19(str2) && (i = i + 1) < 0) {
                                3Bc.A0K();
                                throw 0S4.createAndThrow();
                            }
                        }
                        if (i == 1) {
                            19I.A0F(statusComposerViewModel.A0m);
                            if (statusComposerViewModel.A00 == null) {
                                csz.A0x("fbUserSession");
                                throw 0S4.createAndThrow();
                            }
                            int iA07 = 7Br.A07((0ry) 19I.A0F(statusComposerViewModel.A0g), 1);
                            if (iA07 == 1) {
                                r4 = 1B2.A06();
                                j = 72342728336814240L;
                            } else if (iA07 == 0) {
                                r4 = 1B2.A06();
                                j = 72342522183036372L;
                            }
                        }
                    }
                }
                fbUserSession = statusComposerViewModel.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                listA01 = StatusColorPalette.A01(fbUserSession, ((C2518LdT) statusComposerViewModel.A0t.getValue()).A01, statusComposerViewModel.A0H, A02(statusComposerViewModel), statusComposerViewModel.A0W);
            } else {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                0ry r14 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                csz.A0o(r14);
                0ry r15 = 0ry.A05;
                r4 = 1B2.A06();
                j = r14 == r15 ? 72342728334258312L : 72342522179169713L;
            }
            if (18k.A1Y(r4, j)) {
                listA01 = QJa.A00;
            } else {
                fbUserSession = statusComposerViewModel.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                listA01 = StatusColorPalette.A01(fbUserSession, ((C2518LdT) statusComposerViewModel.A0t.getValue()).A01, statusComposerViewModel.A0H, A02(statusComposerViewModel), statusComposerViewModel.A0W);
            }
        }
        Yoq yoq2 = statusComposerViewModel.A0t;
        C2518LdT c2518LdT = (C2518LdT) yoq2.getValue();
        List list = statusComposerViewModel.A0G;
        List list2 = statusComposerViewModel.A0H;
        boolean z28 = statusComposerViewModel.A0W;
        StatusElementType statusElementType = statusComposerViewModel.A08;
        StatusElementModel statusElementModel = statusComposerViewModel.A07;
        0ry r16 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
        0ry r17 = 0ry.A05;
        boolean zA1W = 001.A1W(r16, r17);
        2OW r18 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        FbUserSession fbUserSession7 = statusComposerViewModel.A00;
        if (fbUserSession7 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        boolean zA0J = r18.A0J(fbUserSession7, (0ry) 19I.A0F(statusComposerViewModel.A0g));
        boolean z29 = c2518LdT.A0A;
        boolean z30 = c2518LdT.A0E;
        boolean z31 = c2518LdT.A0G;
        boolean z32 = c2518LdT.A0H;
        boolean z33 = c2518LdT.A0C;
        int i2 = c2518LdT.A00;
        aaE aae = c2518LdT.A01;
        Long l = c2518LdT.A05;
        Float f = c2518LdT.A04;
        boolean z34 = c2518LdT.A09;
        csz.A0q(list, 0);
        csz.A0q(list2, 1);
        Dhg.A1K(yoq2, (Object) null, new C2518LdT(aae, statusElementModel, statusElementType, f, l, list, list2, listA01, i2, z29, z28, z30, z31, zA1W, zA0J, z32, z33, z34));
        boolean zA1Y2 = true;
        if (!statusComposerViewModel.A0Y) {
            StatusElementType statusElementType2 = statusComposerViewModel.A08;
            if (statusElementType2 != null) {
                MS7 ms7 = MS7.$redex_init_class;
                int iOrdinal2 = statusElementType2.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 5) {
                        zA1Y2 = ANR.A1Y(statusComposerViewModel.A0H);
                    } else {
                        zA1Y2 = false;
                    }
                } else if (statusComposerViewModel.A0k()) {
                    zA1Y2 = false;
                }
            } else {
                zA1Y2 = false;
            }
        }
        StatusElementType statusElementType3 = statusComposerViewModel.A08;
        boolean zA1W2 = 001.A1W(statusElementType3, StatusElementType.EMOJI);
        boolean z35 = statusElementType3 == StatusElementType.ACTIVITY;
        if (!zA1W2 && !z35) {
            z = statusComposerViewModel.A0Y;
        }
        StatusElementModel.StatusActivityElementModel statusActivityElementModel4 = statusComposerViewModel.A07;
        if ((statusActivityElementModel4 instanceof StatusElementModel.StatusActivityElementModel) && (statusActivityElementModel3 = statusActivityElementModel4) != null) {
            z2 = statusActivityElementModel3.A04 != null;
        }
        boolean z36 = ((C2518LdT) yoq2.getValue()).A0G;
        if (!z35) {
            z3 = false;
            z4 = false;
            z5 = true;
            if (!z3) {
            }
            z6 = !z2;
            if (!z35) {
            }
            r2 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r2.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (2OW.A05((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                }
            }
            statusActivityElementModel = statusComposerViewModel.A07;
            if (statusActivityElementModel instanceof StatusElementModel.StatusActivityElementModel) {
                iA00 = 0;
            } else {
                iA00 = 0;
            }
            19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r3 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
            5yS r19 = 18k.A0X(r3, 1);
            if (r3 == r17) {
                j2 = 72342728331702385L;
            } else {
                j2 = 72342522173599102L;
            }
            zA1Y = 18k.A1Y(r19, j2);
            z9 = !A0L(statusComposerViewModel);
            if (((0ry) 19I.A0F(statusComposerViewModel.A0g)) == r17) {
                r13 = (39H) 195.A02(164770);
                fbUserSession6 = statusComposerViewModel.A00;
                if (fbUserSession6 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r13.A0W(fbUserSession6)) {
                    r7 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                    if (statusComposerViewModel.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    r5 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                    csz.A0q(r5, 1);
                    if (!r7.A0O(r5)) {
                        iOrdinal = r5.ordinal();
                        if (iOrdinal != 1) {
                            r0 = 1B2.A06();
                            j3 = 72342728337600682L;
                        } else if (iOrdinal == 0) {
                            r0 = 1B2.A06();
                            j3 = 72342522186051063L;
                        }
                        if (18k.A1Y(r0, j3)) {
                        }
                    }
                }
            } else {
                r7 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r5 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                csz.A0q(r5, 1);
                if (!r7.A0O(r5)) {
                    iOrdinal = r5.ordinal();
                    if (iOrdinal != 1) {
                        r0 = 1B2.A06();
                        j3 = 72342728337600682L;
                    } else if (iOrdinal == 0) {
                        r0 = 1B2.A06();
                        j3 = 72342522186051063L;
                    }
                    if (18k.A1Y(r0, j3)) {
                    }
                }
            }
            r6 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
            r8 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            fbUserSession2 = statusComposerViewModel.A00;
            if (r6 == r17) {
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (!2OW.A02()) {
                }
                if (A0K(statusComposerViewModel)) {
                    num = 0Rv.A01;
                } else if (statusComposerViewModel.A0Y) {
                    num = 0Rv.A0C;
                } else {
                    num = 0Rv.A00;
                }
                r9 = statusComposerViewModel.A0j.A00;
                ro1 = (Ro1) r9.get();
                fbUserSession3 = statusComposerViewModel.A00;
                if (fbUserSession3 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                zA1X = false;
                if (ro1.A02()) {
                    zA1X = HqD.A1X(1B2.A06(), 72344231565803148L);
                }
                if (num == 0Rv.A00) {
                    z12 = false;
                    dateTime = "";
                } else {
                    z12 = false;
                    dateTime = "";
                }
                if (statusComposerViewModel.A0Y) {
                    19I.A0F(statusComposerViewModel.A0m);
                    if (statusComposerViewModel.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                    5yS r20 = 18k.A0X(r1, 1);
                    if (r1 == r17) {
                        j4 = 72342728330063967L;
                    } else {
                        j4 = 72342522174844297L;
                    }
                    if (18k.A1Y(r20, j4)) {
                    }
                }
                if (z) {
                    if (z13) {
                    }
                }
                r10 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                zA0N = r10.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g));
                if (!z) {
                }
                zA0O = A0O(statusComposerViewModel, z15);
                if (z15) {
                    ro2 = (Ro1) r9.get();
                    fbUserSession4 = statusComposerViewModel.A00;
                    if (fbUserSession4 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    if (ro2.A03(fbUserSession4)) {
                        z16 = true;
                        A05(statusComposerViewModel);
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                yoq = statusComposerViewModel.A0u;
                if (!z) {
                }
                z18 = statusComposerViewModel.A0a;
                if (!z) {
                    if (zA0N) {
                    }
                }
                if (z14) {
                    if (zA0N) {
                    }
                }
                if (z35) {
                    if (iA00 >= ((C2519LdU) yoq.getValue()).A02) {
                    }
                }
                z22 = statusComposerViewModel.A0Z;
                z23 = statusComposerViewModel.A0V;
                zA0K = A0K(statusComposerViewModel);
                if (z35) {
                    z24 = false;
                    if (!z5) {
                        z25 = false;
                        if (statusComposerViewModel.A0Y) {
                        }
                    }
                    z26 = statusComposerViewModel.A0Y;
                    z27 = statusComposerViewModel.A0O;
                    qJa = statusComposerViewModel.A0F;
                    if (qJa == null) {
                        qJa = QJa.A00;
                    }
                    qJa2 = statusComposerViewModel.A0E;
                    if (qJa2 == null) {
                        qJa2 = QJa.A00;
                    }
                    r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                    if (statusComposerViewModel.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                        zA0o = A0K(statusComposerViewModel);
                    } else {
                        zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                    }
                    Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                    if (!statusComposerViewModel.A0S) {
                        statusComposerViewModel.A0S = true;
                        rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                        c5332Mmc = statusComposerViewModel.A05;
                        if (c5332Mmc == null) {
                            csz.A0x("statusCreationLogger");
                            throw 0S4.createAndThrow();
                        }
                        r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                        if (r12 != null) {
                            r12.ABQ("element_types", A0R(statusComposerViewModel));
                            r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                            StatusElementType statusElementType4 = statusComposerViewModel.A08;
                            r12.ABN("active_element_type", statusElementType4 != null ? statusElementType4.name() : null);
                            r12.report();
                        }
                    }
                    statusComposerViewModel.A0O = true;
                }
                z24 = false;
                if (!z5) {
                    z25 = false;
                    if (statusComposerViewModel.A0Y) {
                    }
                }
                z26 = statusComposerViewModel.A0Y;
                z27 = statusComposerViewModel.A0O;
                qJa = statusComposerViewModel.A0F;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                qJa2 = statusComposerViewModel.A0E;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                    zA0o = A0K(statusComposerViewModel);
                } else {
                    zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                }
                Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                if (!statusComposerViewModel.A0S) {
                    statusComposerViewModel.A0S = true;
                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                    if (r12 != null) {
                        r12.ABQ("element_types", A0R(statusComposerViewModel));
                        r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                        StatusElementType statusElementType5 = statusComposerViewModel.A08;
                        r12.ABN("active_element_type", statusElementType5 != null ? statusElementType5.name() : null);
                        r12.report();
                    }
                }
                statusComposerViewModel.A0O = true;
                z25 = true;
                z26 = statusComposerViewModel.A0Y;
                z27 = statusComposerViewModel.A0O;
                qJa = statusComposerViewModel.A0F;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                qJa2 = statusComposerViewModel.A0E;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                    zA0o = A0K(statusComposerViewModel);
                } else {
                    zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                }
                Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                if (!statusComposerViewModel.A0S) {
                    statusComposerViewModel.A0S = true;
                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                    if (r12 != null) {
                        r12.ABQ("element_types", A0R(statusComposerViewModel));
                        r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                        StatusElementType statusElementType6 = statusComposerViewModel.A08;
                        r12.ABN("active_element_type", statusElementType6 != null ? statusElementType6.name() : null);
                        r12.report();
                    }
                }
                statusComposerViewModel.A0O = true;
            }
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA07 = r8.A07(fbUserSession2);
            if (zA07) {
                ro3 = (Ro1) 19I.A0F(statusComposerViewModel.A0j);
                fbUserSession5 = statusComposerViewModel.A00;
                if (fbUserSession5 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (ro3.A03(fbUserSession5)) {
                }
            }
            if (A0K(statusComposerViewModel)) {
                num = 0Rv.A01;
            } else if (statusComposerViewModel.A0Y) {
                num = 0Rv.A0C;
            } else {
                num = 0Rv.A00;
            }
            r9 = statusComposerViewModel.A0j.A00;
            ro1 = (Ro1) r9.get();
            fbUserSession3 = statusComposerViewModel.A00;
            if (fbUserSession3 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA1X = false;
            if (ro1.A02()) {
                zA1X = HqD.A1X(1B2.A06(), 72344231565803148L);
            }
            if (num == 0Rv.A00) {
                z12 = false;
                dateTime = "";
            } else {
                z12 = false;
                dateTime = "";
            }
            if (statusComposerViewModel.A0Y) {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                5yS r21 = 18k.A0X(r1, 1);
                if (r1 == r17) {
                    j4 = 72342728330063967L;
                } else {
                    j4 = 72342522174844297L;
                }
                if (18k.A1Y(r21, j4)) {
                }
            }
            if (z) {
                if (z13) {
                }
            }
            r10 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA0N = r10.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g));
            if (!z) {
            }
            zA0O = A0O(statusComposerViewModel, z15);
            if (z15) {
                ro2 = (Ro1) r9.get();
                fbUserSession4 = statusComposerViewModel.A00;
                if (fbUserSession4 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (ro2.A03(fbUserSession4)) {
                    z16 = true;
                    A05(statusComposerViewModel);
                } else {
                    z16 = false;
                }
            } else {
                z16 = false;
            }
            yoq = statusComposerViewModel.A0u;
            if (!z) {
            }
            z18 = statusComposerViewModel.A0a;
            if (!z) {
                if (zA0N) {
                }
            }
            if (z14) {
                if (zA0N) {
                }
            }
            if (z35) {
                if (iA00 >= ((C2519LdU) yoq.getValue()).A02) {
                }
            }
            z22 = statusComposerViewModel.A0Z;
            z23 = statusComposerViewModel.A0V;
            zA0K = A0K(statusComposerViewModel);
            if (z35) {
                z24 = false;
                if (!z5) {
                    z25 = false;
                    if (statusComposerViewModel.A0Y) {
                    }
                }
                z26 = statusComposerViewModel.A0Y;
                z27 = statusComposerViewModel.A0O;
                qJa = statusComposerViewModel.A0F;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                qJa2 = statusComposerViewModel.A0E;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                    zA0o = A0K(statusComposerViewModel);
                } else {
                    zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                }
                Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                if (!statusComposerViewModel.A0S) {
                    statusComposerViewModel.A0S = true;
                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                    if (r12 != null) {
                        r12.ABQ("element_types", A0R(statusComposerViewModel));
                        r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                        StatusElementType statusElementType7 = statusComposerViewModel.A08;
                        r12.ABN("active_element_type", statusElementType7 != null ? statusElementType7.name() : null);
                        r12.report();
                    }
                }
                statusComposerViewModel.A0O = true;
            }
            z24 = false;
            if (!z5) {
                z25 = false;
                if (statusComposerViewModel.A0Y) {
                }
            }
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType8 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType8 != null ? statusElementType8.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
            z25 = true;
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType9 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType9 != null ? statusElementType9.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
        }
        2OW r22 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (r22.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            z3 = true;
            z4 = true;
            if (!z36) {
            }
            z6 = !z2;
            if (!z35 && !statusComposerViewModel.A0c) {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                z7 = 2OW.A05((0ry) 19I.A0F(statusComposerViewModel.A0g));
            }
            r2 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r2.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                z8 = 2OW.A05((0ry) 19I.A0F(statusComposerViewModel.A0g));
            }
            statusActivityElementModel = statusComposerViewModel.A07;
            if ((statusActivityElementModel instanceof StatusElementModel.StatusActivityElementModel) || (statusActivityElementModel2 = statusActivityElementModel) == null || (str = statusActivityElementModel2.A07) == null) {
                iA00 = 0;
            } else {
                iA00 = C5412MpT.A00(str);
            }
            19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r3 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
            5yS r110 = 18k.A0X(r3, 1);
            if (r3 == r17) {
                j2 = 72342728331702385L;
            } else {
                j2 = 72342522173599102L;
            }
            zA1Y = 18k.A1Y(r110, j2);
            z9 = !A0L(statusComposerViewModel);
            if (((0ry) 19I.A0F(statusComposerViewModel.A0g)) == r17) {
                r13 = (39H) 195.A02(164770);
                fbUserSession6 = statusComposerViewModel.A00;
                if (fbUserSession6 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r13.A0W(fbUserSession6)) {
                    r7 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                    if (statusComposerViewModel.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    r5 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                    csz.A0q(r5, 1);
                    if (!r7.A0O(r5)) {
                        iOrdinal = r5.ordinal();
                        if (iOrdinal != 1) {
                            r0 = 1B2.A06();
                            j3 = 72342728337600682L;
                        } else if (iOrdinal == 0) {
                            r0 = 1B2.A06();
                            j3 = 72342522186051063L;
                        }
                        z10 = 18k.A1Y(r0, j3);
                    }
                }
            } else {
                r7 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r5 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                csz.A0q(r5, 1);
                if (!r7.A0O(r5)) {
                    iOrdinal = r5.ordinal();
                    if (iOrdinal != 1) {
                        r0 = 1B2.A06();
                        j3 = 72342728337600682L;
                    } else if (iOrdinal == 0) {
                        r0 = 1B2.A06();
                        j3 = 72342522186051063L;
                    }
                    if (18k.A1Y(r0, j3)) {
                    }
                }
            }
            r6 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
            r8 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            fbUserSession2 = statusComposerViewModel.A00;
            if (r6 == r17) {
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (!2OW.A02() && 18k.A1Y(1B2.A06(), 72344369004363886L)) {
                    zA07 = 2OW.A01();
                }
                if (A0K(statusComposerViewModel)) {
                    num = 0Rv.A01;
                } else if (statusComposerViewModel.A0Y) {
                    num = 0Rv.A0C;
                } else {
                    num = 0Rv.A00;
                }
                r9 = statusComposerViewModel.A0j.A00;
                ro1 = (Ro1) r9.get();
                fbUserSession3 = statusComposerViewModel.A00;
                if (fbUserSession3 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                zA1X = false;
                if (ro1.A02() && ((2OW) 18k.A0n(ro1.A02)).A09(fbUserSession3)) {
                    zA1X = HqD.A1X(1B2.A06(), 72344231565803148L);
                }
                if (num == 0Rv.A00 || zA1X) {
                    z12 = false;
                    dateTime = "";
                } else {
                    19I.A0F(statusComposerViewModel.A0m);
                    if (statusComposerViewModel.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    0ry r23 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                    if (18k.A1Y(18k.A0X(r23, 1), r23 == r17 ? 72342728332030070L : 72342522176417179L)) {
                        z12 = true;
                        dateTime = DateUtils.formatDateTime(0ZN.A00(), 19I.A00(statusComposerViewModel.A0d), 524314);
                        csz.A0a(dateTime);
                    } else {
                        z12 = false;
                        dateTime = "";
                    }
                }
                if (statusComposerViewModel.A0Y) {
                    19I.A0F(statusComposerViewModel.A0m);
                    if (statusComposerViewModel.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                    5yS r24 = 18k.A0X(r1, 1);
                    if (r1 == r17) {
                        j4 = 72342728330063967L;
                    } else {
                        j4 = 72342522174844297L;
                    }
                    z13 = 18k.A1Y(r24, j4);
                }
                if (z) {
                    z14 = z13 ? false : true;
                }
                r10 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                zA0N = r10.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g));
                if (!z && !z7) {
                    z15 = statusComposerViewModel.A0Y;
                }
                zA0O = A0O(statusComposerViewModel, z15);
                if (z15) {
                    ro2 = (Ro1) r9.get();
                    fbUserSession4 = statusComposerViewModel.A00;
                    if (fbUserSession4 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    if (ro2.A03(fbUserSession4)) {
                        z16 = true;
                        A05(statusComposerViewModel);
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                yoq = statusComposerViewModel.A0u;
                if (!z && !z5) {
                    z17 = statusComposerViewModel.A0Y;
                }
                z18 = statusComposerViewModel.A0a;
                if (!z) {
                    z19 = zA0N ? false : true;
                }
                if (z14) {
                    z20 = zA0N ? false : true;
                }
                if (z35) {
                    z21 = iA00 >= ((C2519LdU) yoq.getValue()).A02;
                }
                z22 = statusComposerViewModel.A0Z;
                z23 = statusComposerViewModel.A0V;
                zA0K = A0K(statusComposerViewModel);
                if (z35 || z5) {
                    z24 = false;
                    if (!z5) {
                        z25 = false;
                        if (statusComposerViewModel.A0Y) {
                        }
                    }
                    z26 = statusComposerViewModel.A0Y;
                    z27 = statusComposerViewModel.A0O;
                    qJa = statusComposerViewModel.A0F;
                    if (qJa == null) {
                        qJa = QJa.A00;
                    }
                    qJa2 = statusComposerViewModel.A0E;
                    if (qJa2 == null) {
                        qJa2 = QJa.A00;
                    }
                    r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                    if (statusComposerViewModel.A00 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                        zA0o = A0K(statusComposerViewModel);
                    } else {
                        zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                    }
                    Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                    if (!statusComposerViewModel.A0S && !((C2519LdU) yoq.getValue()).A0J && A0J(statusComposerViewModel)) {
                        statusComposerViewModel.A0S = true;
                        rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                        c5332Mmc = statusComposerViewModel.A05;
                        if (c5332Mmc == null) {
                            csz.A0x("statusCreationLogger");
                            throw 0S4.createAndThrow();
                        }
                        r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                        if (r12 != null) {
                            r12.ABQ("element_types", A0R(statusComposerViewModel));
                            r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                            StatusElementType statusElementType10 = statusComposerViewModel.A08;
                            r12.ABN("active_element_type", statusElementType10 != null ? statusElementType10.name() : null);
                            r12.report();
                        }
                    }
                    statusComposerViewModel.A0O = true;
                }
                z24 = true;
                if (z4) {
                    z24 = false;
                    if (!z5) {
                        z25 = false;
                        if (statusComposerViewModel.A0Y) {
                        }
                    }
                } else {
                    z25 = false;
                    if (statusComposerViewModel.A0Y) {
                    }
                }
                z26 = statusComposerViewModel.A0Y;
                z27 = statusComposerViewModel.A0O;
                qJa = statusComposerViewModel.A0F;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                qJa2 = statusComposerViewModel.A0E;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                    zA0o = A0K(statusComposerViewModel);
                } else {
                    zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                }
                Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                if (!statusComposerViewModel.A0S) {
                    statusComposerViewModel.A0S = true;
                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                    if (r12 != null) {
                        r12.ABQ("element_types", A0R(statusComposerViewModel));
                        r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                        StatusElementType statusElementType11 = statusComposerViewModel.A08;
                        r12.ABN("active_element_type", statusElementType11 != null ? statusElementType11.name() : null);
                        r12.report();
                    }
                }
                statusComposerViewModel.A0O = true;
                z25 = true;
                z26 = statusComposerViewModel.A0Y;
                z27 = statusComposerViewModel.A0O;
                qJa = statusComposerViewModel.A0F;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                qJa2 = statusComposerViewModel.A0E;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                    zA0o = A0K(statusComposerViewModel);
                } else {
                    zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                }
                Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                if (!statusComposerViewModel.A0S) {
                    statusComposerViewModel.A0S = true;
                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                    if (r12 != null) {
                        r12.ABQ("element_types", A0R(statusComposerViewModel));
                        r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                        StatusElementType statusElementType12 = statusComposerViewModel.A08;
                        r12.ABN("active_element_type", statusElementType12 != null ? statusElementType12.name() : null);
                        r12.report();
                    }
                }
                statusComposerViewModel.A0O = true;
            }
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA07 = r8.A07(fbUserSession2);
            if (zA07) {
                ro3 = (Ro1) 19I.A0F(statusComposerViewModel.A0j);
                fbUserSession5 = statusComposerViewModel.A00;
                if (fbUserSession5 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                z11 = ro3.A03(fbUserSession5) ? false : true;
            }
            if (A0K(statusComposerViewModel)) {
                num = 0Rv.A01;
            } else if (statusComposerViewModel.A0Y) {
                num = 0Rv.A0C;
            } else {
                num = 0Rv.A00;
            }
            r9 = statusComposerViewModel.A0j.A00;
            ro1 = (Ro1) r9.get();
            fbUserSession3 = statusComposerViewModel.A00;
            if (fbUserSession3 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA1X = false;
            if (ro1.A02()) {
                zA1X = HqD.A1X(1B2.A06(), 72344231565803148L);
            }
            if (num == 0Rv.A00) {
                z12 = false;
                dateTime = "";
            } else {
                z12 = false;
                dateTime = "";
            }
            if (statusComposerViewModel.A0Y) {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                5yS r25 = 18k.A0X(r1, 1);
                if (r1 == r17) {
                    j4 = 72342728330063967L;
                } else {
                    j4 = 72342522174844297L;
                }
                if (18k.A1Y(r25, j4)) {
                }
            }
            if (z) {
                if (z13) {
                }
            }
            r10 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA0N = r10.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g));
            if (!z) {
            }
            zA0O = A0O(statusComposerViewModel, z15);
            if (z15) {
                ro2 = (Ro1) r9.get();
                fbUserSession4 = statusComposerViewModel.A00;
                if (fbUserSession4 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (ro2.A03(fbUserSession4)) {
                    z16 = true;
                    A05(statusComposerViewModel);
                } else {
                    z16 = false;
                }
            } else {
                z16 = false;
            }
            yoq = statusComposerViewModel.A0u;
            if (!z) {
            }
            z18 = statusComposerViewModel.A0a;
            if (!z) {
                if (zA0N) {
                }
            }
            if (z14) {
                if (zA0N) {
                }
            }
            if (z35) {
                if (iA00 >= ((C2519LdU) yoq.getValue()).A02) {
                }
            }
            z22 = statusComposerViewModel.A0Z;
            z23 = statusComposerViewModel.A0V;
            zA0K = A0K(statusComposerViewModel);
            if (z35) {
                z24 = false;
                if (!z5) {
                    z25 = false;
                    if (statusComposerViewModel.A0Y) {
                    }
                }
                z26 = statusComposerViewModel.A0Y;
                z27 = statusComposerViewModel.A0O;
                qJa = statusComposerViewModel.A0F;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                qJa2 = statusComposerViewModel.A0E;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                    zA0o = A0K(statusComposerViewModel);
                } else {
                    zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                }
                Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                if (!statusComposerViewModel.A0S) {
                    statusComposerViewModel.A0S = true;
                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                    if (r12 != null) {
                        r12.ABQ("element_types", A0R(statusComposerViewModel));
                        r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                        StatusElementType statusElementType13 = statusComposerViewModel.A08;
                        r12.ABN("active_element_type", statusElementType13 != null ? statusElementType13.name() : null);
                        r12.report();
                    }
                }
                statusComposerViewModel.A0O = true;
            }
            z24 = false;
            if (!z5) {
                z25 = false;
                if (statusComposerViewModel.A0Y) {
                }
            }
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType14 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType14 != null ? statusElementType14.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
            z25 = true;
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType15 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType15 != null ? statusElementType15.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
        }
        z3 = false;
        z4 = false;
        z5 = true;
        if (!z3) {
        }
        z6 = !z2;
        if (!z35) {
        }
        r2 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (r2.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (2OW.A05((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            }
        }
        statusActivityElementModel = statusComposerViewModel.A07;
        if (statusActivityElementModel instanceof StatusElementModel.StatusActivityElementModel) {
            iA00 = 0;
        } else {
            iA00 = 0;
        }
        19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        r3 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
        5yS r111 = 18k.A0X(r3, 1);
        if (r3 == r17) {
            j2 = 72342728331702385L;
        } else {
            j2 = 72342522173599102L;
        }
        zA1Y = 18k.A1Y(r111, j2);
        z9 = !A0L(statusComposerViewModel);
        if (((0ry) 19I.A0F(statusComposerViewModel.A0g)) == r17) {
            r13 = (39H) 195.A02(164770);
            fbUserSession6 = statusComposerViewModel.A00;
            if (fbUserSession6 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r13.A0W(fbUserSession6)) {
                r7 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r5 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                csz.A0q(r5, 1);
                if (!r7.A0O(r5)) {
                    iOrdinal = r5.ordinal();
                    if (iOrdinal != 1) {
                        r0 = 1B2.A06();
                        j3 = 72342728337600682L;
                    } else if (iOrdinal == 0) {
                        r0 = 1B2.A06();
                        j3 = 72342522186051063L;
                    }
                    if (18k.A1Y(r0, j3)) {
                    }
                }
            }
        } else {
            r7 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r5 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
            csz.A0q(r5, 1);
            if (!r7.A0O(r5)) {
                iOrdinal = r5.ordinal();
                if (iOrdinal != 1) {
                    r0 = 1B2.A06();
                    j3 = 72342728337600682L;
                } else if (iOrdinal == 0) {
                    r0 = 1B2.A06();
                    j3 = 72342522186051063L;
                }
                if (18k.A1Y(r0, j3)) {
                }
            }
        }
        r6 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
        r8 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        fbUserSession2 = statusComposerViewModel.A00;
        if (r6 == r17) {
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (!2OW.A02()) {
            }
            if (A0K(statusComposerViewModel)) {
                num = 0Rv.A01;
            } else if (statusComposerViewModel.A0Y) {
                num = 0Rv.A0C;
            } else {
                num = 0Rv.A00;
            }
            r9 = statusComposerViewModel.A0j.A00;
            ro1 = (Ro1) r9.get();
            fbUserSession3 = statusComposerViewModel.A00;
            if (fbUserSession3 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA1X = false;
            if (ro1.A02()) {
                zA1X = HqD.A1X(1B2.A06(), 72344231565803148L);
            }
            if (num == 0Rv.A00) {
                z12 = false;
                dateTime = "";
            } else {
                z12 = false;
                dateTime = "";
            }
            if (statusComposerViewModel.A0Y) {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                5yS r26 = 18k.A0X(r1, 1);
                if (r1 == r17) {
                    j4 = 72342728330063967L;
                } else {
                    j4 = 72342522174844297L;
                }
                if (18k.A1Y(r26, j4)) {
                }
            }
            if (z) {
                if (z13) {
                }
            }
            r10 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA0N = r10.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g));
            if (!z) {
            }
            zA0O = A0O(statusComposerViewModel, z15);
            if (z15) {
                ro2 = (Ro1) r9.get();
                fbUserSession4 = statusComposerViewModel.A00;
                if (fbUserSession4 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (ro2.A03(fbUserSession4)) {
                    z16 = true;
                    A05(statusComposerViewModel);
                } else {
                    z16 = false;
                }
            } else {
                z16 = false;
            }
            yoq = statusComposerViewModel.A0u;
            if (!z) {
            }
            z18 = statusComposerViewModel.A0a;
            if (!z) {
                if (zA0N) {
                }
            }
            if (z14) {
                if (zA0N) {
                }
            }
            if (z35) {
                if (iA00 >= ((C2519LdU) yoq.getValue()).A02) {
                }
            }
            z22 = statusComposerViewModel.A0Z;
            z23 = statusComposerViewModel.A0V;
            zA0K = A0K(statusComposerViewModel);
            if (z35) {
                z24 = false;
                if (!z5) {
                    z25 = false;
                    if (statusComposerViewModel.A0Y) {
                    }
                }
                z26 = statusComposerViewModel.A0Y;
                z27 = statusComposerViewModel.A0O;
                qJa = statusComposerViewModel.A0F;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                qJa2 = statusComposerViewModel.A0E;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                    zA0o = A0K(statusComposerViewModel);
                } else {
                    zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                }
                Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                if (!statusComposerViewModel.A0S) {
                    statusComposerViewModel.A0S = true;
                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                    if (r12 != null) {
                        r12.ABQ("element_types", A0R(statusComposerViewModel));
                        r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                        StatusElementType statusElementType16 = statusComposerViewModel.A08;
                        r12.ABN("active_element_type", statusElementType16 != null ? statusElementType16.name() : null);
                        r12.report();
                    }
                }
                statusComposerViewModel.A0O = true;
            }
            z24 = false;
            if (!z5) {
                z25 = false;
                if (statusComposerViewModel.A0Y) {
                }
            }
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType17 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType17 != null ? statusElementType17.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
            z25 = true;
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType18 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType18 != null ? statusElementType18.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
        }
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        zA07 = r8.A07(fbUserSession2);
        if (zA07) {
            ro3 = (Ro1) 19I.A0F(statusComposerViewModel.A0j);
            fbUserSession5 = statusComposerViewModel.A00;
            if (fbUserSession5 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (ro3.A03(fbUserSession5)) {
            }
        }
        if (A0K(statusComposerViewModel)) {
            num = 0Rv.A01;
        } else if (statusComposerViewModel.A0Y) {
            num = 0Rv.A0C;
        } else {
            num = 0Rv.A00;
        }
        r9 = statusComposerViewModel.A0j.A00;
        ro1 = (Ro1) r9.get();
        fbUserSession3 = statusComposerViewModel.A00;
        if (fbUserSession3 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        zA1X = false;
        if (ro1.A02()) {
            zA1X = HqD.A1X(1B2.A06(), 72344231565803148L);
        }
        if (num == 0Rv.A00) {
            z12 = false;
            dateTime = "";
        } else {
            z12 = false;
            dateTime = "";
        }
        if (statusComposerViewModel.A0Y) {
            19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
            5yS r27 = 18k.A0X(r1, 1);
            if (r1 == r17) {
                j4 = 72342728330063967L;
            } else {
                j4 = 72342522174844297L;
            }
            if (18k.A1Y(r27, j4)) {
            }
        }
        if (z) {
            if (z13) {
            }
        }
        r10 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        zA0N = r10.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g));
        if (!z) {
        }
        zA0O = A0O(statusComposerViewModel, z15);
        if (z15) {
            ro2 = (Ro1) r9.get();
            fbUserSession4 = statusComposerViewModel.A00;
            if (fbUserSession4 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (ro2.A03(fbUserSession4)) {
                z16 = true;
                A05(statusComposerViewModel);
            } else {
                z16 = false;
            }
        } else {
            z16 = false;
        }
        yoq = statusComposerViewModel.A0u;
        if (!z) {
        }
        z18 = statusComposerViewModel.A0a;
        if (!z) {
            if (zA0N) {
            }
        }
        if (z14) {
            if (zA0N) {
            }
        }
        if (z35) {
            if (iA00 >= ((C2519LdU) yoq.getValue()).A02) {
            }
        }
        z22 = statusComposerViewModel.A0Z;
        z23 = statusComposerViewModel.A0V;
        zA0K = A0K(statusComposerViewModel);
        if (z35) {
            z24 = false;
            if (!z5) {
                z25 = false;
                if (statusComposerViewModel.A0Y) {
                }
            }
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType19 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType19 != null ? statusElementType19.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
        }
        z24 = false;
        if (!z5) {
            z25 = false;
            if (statusComposerViewModel.A0Y) {
            }
        }
        z26 = statusComposerViewModel.A0Y;
        z27 = statusComposerViewModel.A0O;
        qJa = statusComposerViewModel.A0F;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        qJa2 = statusComposerViewModel.A0E;
        if (qJa2 == null) {
            qJa2 = QJa.A00;
        }
        r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            zA0o = A0K(statusComposerViewModel);
        } else {
            zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
        }
        Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
        if (!statusComposerViewModel.A0S) {
            statusComposerViewModel.A0S = true;
            rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
            c5332Mmc = statusComposerViewModel.A05;
            if (c5332Mmc == null) {
                csz.A0x("statusCreationLogger");
                throw 0S4.createAndThrow();
            }
            r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
            if (r12 != null) {
                r12.ABQ("element_types", A0R(statusComposerViewModel));
                r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                StatusElementType statusElementType110 = statusComposerViewModel.A08;
                r12.ABN("active_element_type", statusElementType110 != null ? statusElementType110.name() : null);
                r12.report();
            }
        }
        statusComposerViewModel.A0O = true;
        z25 = true;
        z26 = statusComposerViewModel.A0Y;
        z27 = statusComposerViewModel.A0O;
        qJa = statusComposerViewModel.A0F;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        qJa2 = statusComposerViewModel.A0E;
        if (qJa2 == null) {
            qJa2 = QJa.A00;
        }
        r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            zA0o = A0K(statusComposerViewModel);
        } else {
            zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
        }
        Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
        if (!statusComposerViewModel.A0S) {
            statusComposerViewModel.A0S = true;
            rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
            c5332Mmc = statusComposerViewModel.A05;
            if (c5332Mmc == null) {
                csz.A0x("statusCreationLogger");
                throw 0S4.createAndThrow();
            }
            r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
            if (r12 != null) {
                r12.ABQ("element_types", A0R(statusComposerViewModel));
                r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                StatusElementType statusElementType111 = statusComposerViewModel.A08;
                r12.ABN("active_element_type", statusElementType111 != null ? statusElementType111.name() : null);
                r12.report();
            }
        }
        statusComposerViewModel.A0O = true;
        z5 = false;
        z6 = !z2;
        if (!z35) {
        }
        r2 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (r2.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (2OW.A05((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            }
        }
        statusActivityElementModel = statusComposerViewModel.A07;
        if (statusActivityElementModel instanceof StatusElementModel.StatusActivityElementModel) {
            iA00 = 0;
        } else {
            iA00 = 0;
        }
        19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        r3 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
        5yS r112 = 18k.A0X(r3, 1);
        if (r3 == r17) {
            j2 = 72342728331702385L;
        } else {
            j2 = 72342522173599102L;
        }
        zA1Y = 18k.A1Y(r112, j2);
        z9 = !A0L(statusComposerViewModel);
        if (((0ry) 19I.A0F(statusComposerViewModel.A0g)) == r17) {
            r13 = (39H) 195.A02(164770);
            fbUserSession6 = statusComposerViewModel.A00;
            if (fbUserSession6 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r13.A0W(fbUserSession6)) {
                r7 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r5 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                csz.A0q(r5, 1);
                if (!r7.A0O(r5)) {
                    iOrdinal = r5.ordinal();
                    if (iOrdinal != 1) {
                        r0 = 1B2.A06();
                        j3 = 72342728337600682L;
                    } else if (iOrdinal == 0) {
                        r0 = 1B2.A06();
                        j3 = 72342522186051063L;
                    }
                    if (18k.A1Y(r0, j3)) {
                    }
                }
            }
        } else {
            r7 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r5 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
            csz.A0q(r5, 1);
            if (!r7.A0O(r5)) {
                iOrdinal = r5.ordinal();
                if (iOrdinal != 1) {
                    r0 = 1B2.A06();
                    j3 = 72342728337600682L;
                } else if (iOrdinal == 0) {
                    r0 = 1B2.A06();
                    j3 = 72342522186051063L;
                }
                if (18k.A1Y(r0, j3)) {
                }
            }
        }
        r6 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
        r8 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        fbUserSession2 = statusComposerViewModel.A00;
        if (r6 == r17) {
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (!2OW.A02()) {
            }
            if (A0K(statusComposerViewModel)) {
                num = 0Rv.A01;
            } else if (statusComposerViewModel.A0Y) {
                num = 0Rv.A0C;
            } else {
                num = 0Rv.A00;
            }
            r9 = statusComposerViewModel.A0j.A00;
            ro1 = (Ro1) r9.get();
            fbUserSession3 = statusComposerViewModel.A00;
            if (fbUserSession3 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA1X = false;
            if (ro1.A02()) {
                zA1X = HqD.A1X(1B2.A06(), 72344231565803148L);
            }
            if (num == 0Rv.A00) {
                z12 = false;
                dateTime = "";
            } else {
                z12 = false;
                dateTime = "";
            }
            if (statusComposerViewModel.A0Y) {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                5yS r28 = 18k.A0X(r1, 1);
                if (r1 == r17) {
                    j4 = 72342728330063967L;
                } else {
                    j4 = 72342522174844297L;
                }
                if (18k.A1Y(r28, j4)) {
                }
            }
            if (z) {
                if (z13) {
                }
            }
            r10 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            zA0N = r10.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g));
            if (!z) {
            }
            zA0O = A0O(statusComposerViewModel, z15);
            if (z15) {
                ro2 = (Ro1) r9.get();
                fbUserSession4 = statusComposerViewModel.A00;
                if (fbUserSession4 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (ro2.A03(fbUserSession4)) {
                    z16 = true;
                    A05(statusComposerViewModel);
                } else {
                    z16 = false;
                }
            } else {
                z16 = false;
            }
            yoq = statusComposerViewModel.A0u;
            if (!z) {
            }
            z18 = statusComposerViewModel.A0a;
            if (!z) {
                if (zA0N) {
                }
            }
            if (z14) {
                if (zA0N) {
                }
            }
            if (z35) {
                if (iA00 >= ((C2519LdU) yoq.getValue()).A02) {
                }
            }
            z22 = statusComposerViewModel.A0Z;
            z23 = statusComposerViewModel.A0V;
            zA0K = A0K(statusComposerViewModel);
            if (z35) {
                z24 = false;
                if (!z5) {
                    z25 = false;
                    if (statusComposerViewModel.A0Y) {
                    }
                }
                z26 = statusComposerViewModel.A0Y;
                z27 = statusComposerViewModel.A0O;
                qJa = statusComposerViewModel.A0F;
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                qJa2 = statusComposerViewModel.A0E;
                if (qJa2 == null) {
                    qJa2 = QJa.A00;
                }
                r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                    zA0o = A0K(statusComposerViewModel);
                } else {
                    zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
                }
                Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
                if (!statusComposerViewModel.A0S) {
                    statusComposerViewModel.A0S = true;
                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                    if (r12 != null) {
                        r12.ABQ("element_types", A0R(statusComposerViewModel));
                        r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                        StatusElementType statusElementType112 = statusComposerViewModel.A08;
                        r12.ABN("active_element_type", statusElementType112 != null ? statusElementType112.name() : null);
                        r12.report();
                    }
                }
                statusComposerViewModel.A0O = true;
            }
            z24 = false;
            if (!z5) {
                z25 = false;
                if (statusComposerViewModel.A0Y) {
                }
            }
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType113 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType113 != null ? statusElementType113.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
            z25 = true;
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType114 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType114 != null ? statusElementType114.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
        }
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        zA07 = r8.A07(fbUserSession2);
        if (zA07) {
            ro3 = (Ro1) 19I.A0F(statusComposerViewModel.A0j);
            fbUserSession5 = statusComposerViewModel.A00;
            if (fbUserSession5 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (ro3.A03(fbUserSession5)) {
            }
        }
        if (A0K(statusComposerViewModel)) {
            num = 0Rv.A01;
        } else if (statusComposerViewModel.A0Y) {
            num = 0Rv.A0C;
        } else {
            num = 0Rv.A00;
        }
        r9 = statusComposerViewModel.A0j.A00;
        ro1 = (Ro1) r9.get();
        fbUserSession3 = statusComposerViewModel.A00;
        if (fbUserSession3 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        zA1X = false;
        if (ro1.A02()) {
            zA1X = HqD.A1X(1B2.A06(), 72344231565803148L);
        }
        if (num == 0Rv.A00) {
            z12 = false;
            dateTime = "";
        } else {
            z12 = false;
            dateTime = "";
        }
        if (statusComposerViewModel.A0Y) {
            19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
            5yS r29 = 18k.A0X(r1, 1);
            if (r1 == r17) {
                j4 = 72342728330063967L;
            } else {
                j4 = 72342522174844297L;
            }
            if (18k.A1Y(r29, j4)) {
            }
        }
        if (z) {
            if (z13) {
            }
        }
        r10 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        zA0N = r10.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g));
        if (!z) {
        }
        zA0O = A0O(statusComposerViewModel, z15);
        if (z15) {
            ro2 = (Ro1) r9.get();
            fbUserSession4 = statusComposerViewModel.A00;
            if (fbUserSession4 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (ro2.A03(fbUserSession4)) {
                z16 = true;
                A05(statusComposerViewModel);
            } else {
                z16 = false;
            }
        } else {
            z16 = false;
        }
        yoq = statusComposerViewModel.A0u;
        if (!z) {
        }
        z18 = statusComposerViewModel.A0a;
        if (!z) {
            if (zA0N) {
            }
        }
        if (z14) {
            if (zA0N) {
            }
        }
        if (z35) {
            if (iA00 >= ((C2519LdU) yoq.getValue()).A02) {
            }
        }
        z22 = statusComposerViewModel.A0Z;
        z23 = statusComposerViewModel.A0V;
        zA0K = A0K(statusComposerViewModel);
        if (z35) {
            z24 = false;
            if (!z5) {
                z25 = false;
                if (statusComposerViewModel.A0Y) {
                }
            }
            z26 = statusComposerViewModel.A0Y;
            z27 = statusComposerViewModel.A0O;
            qJa = statusComposerViewModel.A0F;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            qJa2 = statusComposerViewModel.A0E;
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
            if (statusComposerViewModel.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                zA0o = A0K(statusComposerViewModel);
            } else {
                zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
            }
            Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
            if (!statusComposerViewModel.A0S) {
                statusComposerViewModel.A0S = true;
                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
                c5332Mmc = statusComposerViewModel.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                if (r12 != null) {
                    r12.ABQ("element_types", A0R(statusComposerViewModel));
                    r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                    StatusElementType statusElementType115 = statusComposerViewModel.A08;
                    r12.ABN("active_element_type", statusElementType115 != null ? statusElementType115.name() : null);
                    r12.report();
                }
            }
            statusComposerViewModel.A0O = true;
        }
        z24 = false;
        if (!z5) {
            z25 = false;
            if (statusComposerViewModel.A0Y) {
            }
        }
        z26 = statusComposerViewModel.A0Y;
        z27 = statusComposerViewModel.A0O;
        qJa = statusComposerViewModel.A0F;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        qJa2 = statusComposerViewModel.A0E;
        if (qJa2 == null) {
            qJa2 = QJa.A00;
        }
        r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            zA0o = A0K(statusComposerViewModel);
        } else {
            zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
        }
        Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
        if (!statusComposerViewModel.A0S) {
            statusComposerViewModel.A0S = true;
            rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
            c5332Mmc = statusComposerViewModel.A05;
            if (c5332Mmc == null) {
                csz.A0x("statusCreationLogger");
                throw 0S4.createAndThrow();
            }
            r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
            if (r12 != null) {
                r12.ABQ("element_types", A0R(statusComposerViewModel));
                r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                StatusElementType statusElementType116 = statusComposerViewModel.A08;
                r12.ABN("active_element_type", statusElementType116 != null ? statusElementType116.name() : null);
                r12.report();
            }
        }
        statusComposerViewModel.A0O = true;
        z25 = true;
        z26 = statusComposerViewModel.A0Y;
        z27 = statusComposerViewModel.A0O;
        qJa = statusComposerViewModel.A0F;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        qJa2 = statusComposerViewModel.A0E;
        if (qJa2 == null) {
            qJa2 = QJa.A00;
        }
        r11 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        if (statusComposerViewModel.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (r11.A0N((0ry) 19I.A0F(statusComposerViewModel.A0g))) {
            zA0o = A0K(statusComposerViewModel);
        } else {
            zA0o = 002.A0o(statusComposerViewModel.A0W ? 1 : 0);
        }
        Dhg.A1K(yoq, (Object) null, new C2519LdU(statusComposerViewModel.A01, statusComposerViewModel.A03, num, dateTime, statusComposerViewModel.A0D, qJa, qJa2, statusComposerViewModel.A0I, iA00, 60, 40, z17, z12, z15, zA0O, z19, z20, zA0N, zA1Y2, z21, zA1W2, zA1W2, z24, z22, z23, zA0K, z25, z8, z4, z6, z26, z27, z13, zA0o, z9, zA1Y, z10, zA1X, zA1X, zA1X, 001.A1W((0ry) 19I.A0F(statusComposerViewModel.A0g), r17), z11, z16, z18));
        if (!statusComposerViewModel.A0S) {
            statusComposerViewModel.A0S = true;
            rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModel.A0e);
            c5332Mmc = statusComposerViewModel.A05;
            if (c5332Mmc == null) {
                csz.A0x("statusCreationLogger");
                throw 0S4.createAndThrow();
            }
            r12 = rmzA0W.A01("status_share_disabled_with_content", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
            if (r12 != null) {
                r12.ABQ("element_types", A0R(statusComposerViewModel));
                r12.ABO("is_creation_default_state", statusComposerViewModel.A0W);
                StatusElementType statusElementType117 = statusComposerViewModel.A08;
                r12.ABN("active_element_type", statusElementType117 != null ? statusElementType117.name() : null);
                r12.report();
            }
        }
        statusComposerViewModel.A0O = true;
    }

    public static final void A07(StatusComposerViewModel statusComposerViewModel) {
        List list = statusComposerViewModel.A0G;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel) obj;
            if (!(statusActivityElementModel instanceof StatusElementModel.StatusActivityElementModel) || statusActivityElementModel.A00 == null) {
                arrayListA0z.add(obj);
            }
        }
        if (arrayListA0z.size() != statusComposerViewModel.A0G.size()) {
            A0D(statusComposerViewModel, arrayListA0z);
        }
    }

    public static final void A08(StatusComposerViewModel statusComposerViewModel) {
        Yoq yoq = statusComposerViewModel.A0u;
        C2519LdU c2519LdU = (C2519LdU) yoq.getValue();
        boolean z = c2519LdU.A0Z;
        boolean z2 = statusComposerViewModel.A0a;
        if (z != z2) {
            boolean z3 = c2519LdU.A0T;
            boolean z4 = c2519LdU.A0P;
            String str = c2519LdU.A06;
            boolean z5 = c2519LdU.A0M;
            boolean z6 = c2519LdU.A0e;
            boolean z7 = c2519LdU.A0S;
            boolean z8 = c2519LdU.A0Q;
            boolean z9 = c2519LdU.A0U;
            boolean z10 = c2519LdU.A0I;
            boolean z11 = c2519LdU.A0N;
            boolean z12 = c2519LdU.A0V;
            boolean z13 = c2519LdU.A0R;
            boolean z14 = c2519LdU.A0L;
            boolean z15 = c2519LdU.A0K;
            boolean z16 = c2519LdU.A0E;
            boolean z17 = c2519LdU.A0D;
            boolean z18 = c2519LdU.A0H;
            boolean z19 = c2519LdU.A0F;
            boolean z20 = c2519LdU.A0G;
            boolean z21 = c2519LdU.A0B;
            boolean z22 = c2519LdU.A0O;
            boolean z23 = c2519LdU.A0C;
            Integer num = c2519LdU.A05;
            boolean z24 = c2519LdU.A0W;
            List list = c2519LdU.A09;
            List list2 = c2519LdU.A08;
            int i = c2519LdU.A00;
            int i2 = c2519LdU.A01;
            int i3 = c2519LdU.A02;
            boolean z25 = c2519LdU.A0J;
            boolean z26 = c2519LdU.A0b;
            boolean z27 = c2519LdU.A0a;
            boolean z28 = c2519LdU.A0c;
            boolean z29 = c2519LdU.A0f;
            boolean z30 = c2519LdU.A0g;
            boolean z31 = c2519LdU.A0h;
            boolean z32 = c2519LdU.A0d;
            boolean z33 = c2519LdU.A0Y;
            boolean z34 = c2519LdU.A0X;
            AudienceType audienceType = c2519LdU.A03;
            C2379Lb2 c2379Lb2 = c2519LdU.A04;
            String str2 = c2519LdU.A07;
            List list3 = c2519LdU.A0A;
            csz.A0f(str);
            AbstractC1603L6w.A1Q(num, list, list2, audienceType, list3);
            Dhh.A1I(yoq, new C2519LdU(audienceType, c2379Lb2, num, str, str2, list, list2, list3, i, i2, i3, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23, z24, z25, z26, z27, z28, z29, z30, z31, z32, z33, z34, z2));
        }
    }

    public static final void A09(StatusComposerViewModel statusComposerViewModel, StatusElementModel.StatusEmojiElementModel statusEmojiElementModel) {
        csz.A0q(statusEmojiElementModel, 0);
        ArrayList arrayListA1F = QJb.A1F(statusComposerViewModel.A0H);
        QJc.A1x(arrayListA1F, C6611NOi.A03(statusEmojiElementModel, 57));
        if (arrayListA1F.size() <= 3) {
            statusComposerViewModel.A0H = arrayListA1F;
            A06(statusComposerViewModel);
        }
        A0E(statusComposerViewModel, statusComposerViewModel.A0H.size() >= 3 ? QJa.A00 : A03(statusComposerViewModel, statusComposerViewModel.A0I), false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0A(StatusComposerViewModel statusComposerViewModel, Integer num) throws 0S4 {
        ArrayList arrayListA1F = QJb.A1F(statusComposerViewModel.A0G);
        0V3[] r0 = StatusElementModel.StatusActivityElementModel.A0B;
        arrayListA1F.add(new StatusElementModel.StatusActivityElementModel((StatusElementType) null, num, (Integer) null, (String) null, (String) null, (String) null, (String) null, 18l.A0f(), (List) null, true, true));
        A0D(statusComposerViewModel, arrayListA1F);
        C5332Mmc c5332Mmc = statusComposerViewModel.A05;
        if (c5332Mmc == null) {
            csz.A0x("statusCreationLogger");
            throw 0S4.createAndThrow();
        }
        EnumC4243MHs enumC4243MHs = EnumC4243MHs.A0Y;
        MHS mhsA04 = C5332Mmc.A04(num);
        String str = c5332Mmc.A02;
        if (str != null) {
            0K2 r1 = C5332Mmc.A01(c5332Mmc);
            if (r1.isSampled()) {
                AbstractC1602L6v.A1F(enumC4243MHs, r1, str);
                AbstractC1601L6u.A1N(mhsA04, r1);
            }
        }
    }

    public static final void A0B(StatusComposerViewModel statusComposerViewModel, String str) {
        if (str != null) {
            1F2 r2 = 1Ef.A01(1EX.A02());
            NHX nhx = new NHX(statusComposerViewModel, str, null, 16);
            1Eu r5 = 1Eu.A00;
            Integer num = 0Rv.A00;
            7Yu r3 = 1G9.A01(num, r5, nhx, r2);
            statusComposerViewModel.A0M = r3;
            1G9.A03(num, r5, new NIB(r3, statusComposerViewModel, (5Bx) null, 77), ViewModelKt.getViewModelScope(statusComposerViewModel));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
    
        if (r0 == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (r2.A0F(r1, (X.0ry) X.19I.A0F(r7.A0g)) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (r7.A0Q != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        r7.A0Q = true;
        r3 = r7.A0h.A00;
        r0 = (X.Xgc) r3.get();
        r2 = r7.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r2 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        X.csz.A0x("fbUserSession");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        ((X.K1c) X.19I.A0F(r0.A01)).A01(r2);
        r5 = (X.Xgc) r3.get();
        r4 = r7.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        if (r4 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        X.csz.A0x("fbUserSession");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        if (r5.A03.get() != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        X.1G9.A06(X.1EX.A03(X.1EW.A05), new X.VvD(r4, r5, (X.5Bx) null, 54), X.1EX.A08());
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
    
        r7.A0b = X.1G9.A05(new X.NHd(r7, r8, null, r9), androidx.lifecycle.ViewModelKt.getViewModelScope(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void A0C(com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel r7, java.lang.String r8, boolean r9) throws X.0S4 {
        /*
            r3 = 0
            X.5Jf r0 = r7.A0b
            r6 = 0
            if (r0 == 0) goto L9
            r0.AUe(r6)
        L9:
            X.5Jf r0 = r7.A0N
            if (r0 == 0) goto L10
            r0.AUe(r6)
        L10:
            boolean r0 = A0N(r7, r8)
            if (r9 == 0) goto L26
            if (r0 != 0) goto L4a
        L18:
            X.4NT r0 = X.4NS.A0N()
            r7.A0L = r0
            X.QJa r0 = X.QJa.A00
            r7.A0K = r0
            A0E(r7, r0, r3)
            return
        L26:
            if (r0 == 0) goto L18
            X.19I r0 = r7.A0m
            java.lang.Object r2 = X.19I.A0F(r0)
            X.2OW r2 = (X.2OW) r2
            com.facebook.auth.usersession.FbUserSession r1 = r7.A00
            if (r1 != 0) goto L3c
            X.18k.A1I()
        L37:
            X.0S4 r0 = X.0S4.createAndThrow()
            throw r0
        L3c:
            X.19I r0 = r7.A0g
            java.lang.Object r0 = X.19I.A0F(r0)
            X.0ry r0 = (X.0ry) r0
            boolean r0 = r2.A0F(r1, r0)
            if (r0 == 0) goto L18
        L4a:
            boolean r0 = r7.A0Q
            if (r0 != 0) goto L9b
            r0 = 1
            r7.A0Q = r0
            X.19I r0 = r7.A0h
            X.0MK r3 = r0.A00
            java.lang.Object r0 = r3.get()
            X.Xgc r0 = (X.Xgc) r0
            com.facebook.auth.usersession.FbUserSession r2 = r7.A00
            java.lang.String r1 = "fbUserSession"
            if (r2 != 0) goto L66
            X.csz.A0x(r1)
            goto L37
        L66:
            X.19I r0 = r0.A01
            java.lang.Object r0 = X.19I.A0F(r0)
            X.K1c r0 = (X.K1c) r0
            r0.A01(r2)
            java.lang.Object r5 = r3.get()
            X.Xgc r5 = (X.Xgc) r5
            com.facebook.auth.usersession.FbUserSession r4 = r7.A00
            if (r4 != 0) goto L7f
            X.csz.A0x(r1)
            goto L37
        L7f:
            java.util.concurrent.atomic.AtomicReference r0 = r5.A03
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L9b
            X.1F2 r3 = X.1EX.A08()
            X.1EW r0 = X.1EW.A05
            X.3CK r2 = X.1EX.A03(r0)
            r1 = 54
            X.VvD r0 = new X.VvD
            r0.<init>(r4, r5, r6, r1)
            X.1G9.A06(r2, r0, r3)
        L9b:
            X.5zU r1 = androidx.lifecycle.ViewModelKt.getViewModelScope(r7)
            X.NHd r0 = new X.NHd
            r0.<init>(r7, r8, r6, r9)
            X.1Gc r0 = X.1G9.A05(r0, r1)
            r7.A0b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel.A0C(com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel, java.lang.String, boolean):void");
    }

    public static final void A0D(StatusComposerViewModel statusComposerViewModel, List list) {
        csz.A0q(list, 0);
        if (list.size() <= 3) {
            statusComposerViewModel.A0G = list;
            if (statusComposerViewModel.A0W && A0J(statusComposerViewModel)) {
                statusComposerViewModel.A0W = false;
            }
            A04(statusComposerViewModel);
            A06(statusComposerViewModel);
        }
    }

    public static final void A0E(StatusComposerViewModel statusComposerViewModel, List list, boolean z) {
        if (csz.areEqual(statusComposerViewModel.A0I, list)) {
            return;
        }
        statusComposerViewModel.A0I = list;
        if (z && !list.isEmpty()) {
            C5332Mmc c5332Mmc = statusComposerViewModel.A05;
            if (c5332Mmc == null) {
                csz.A0x("statusCreationLogger");
                throw 0S4.createAndThrow();
            }
            EnumC4243MHs enumC4243MHs = EnumC4243MHs.A0D;
            int size = list.size();
            MHS mhs = MHS.AFTER_FINISHING_TYPING;
            String str = c5332Mmc.A02;
            if (str != null) {
                0K2 r2 = C5332Mmc.A01(c5332Mmc);
                if (r2.isSampled()) {
                    AbstractC1602L6v.A1F(enumC4243MHs, r2, str);
                    r2.A8Y("emoji_ghost_charm_suggestion_count", Long.valueOf(size));
                    if (!list.isEmpty()) {
                        r2.AAF("emoji_ghost_charm_glyphs", list);
                    }
                    AbstractC1601L6u.A1N(mhs, r2);
                }
            }
        }
        A06(statusComposerViewModel);
    }

    public static final void A0F(StatusComposerViewModel statusComposerViewModel, Function0 function0, boolean z, boolean z2, boolean z3) {
        Dhh.A1Q(statusComposerViewModel.A0N);
        statusComposerViewModel.A0N = 1G9.A05(new StatusComposerViewModel$scheduleWeightedGhostCharm$1(statusComposerViewModel, null, function0, z, z2, z3), ViewModelKt.getViewModelScope(statusComposerViewModel));
    }

    public static final void A0G(List list) {
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((StatusElementModel$StatusAudioElementModel) it.next()).A03;
            if (str != null) {
                arrayListA0z.add(str);
            }
        }
        if (arrayListA0z.isEmpty()) {
            return;
        }
        L8I.A0S(arrayListA0z, 1EX.A00(), 1EX.A08(), 78);
    }

    public static final boolean A0H(StatusComposerViewModel statusComposerViewModel) {
        if (statusComposerViewModel.A0W) {
            return false;
        }
        List list = statusComposerViewModel.A0G;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (A0Q(AbstractC1600L6t.A0X(it))) {
                    return false;
                }
            }
        }
        List list2 = statusComposerViewModel.A0G;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            AbstractC1603L6w.A1W(arrayListA0z, it2);
        }
        return !arrayListA0z.isEmpty() && arrayListA0z.size() < 3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final boolean A0I(StatusComposerViewModel statusComposerViewModel) throws 0S4 {
        5yS r2;
        long j;
        String str = A11;
        FbUserSessionImpl fbUserSessionImpl = statusComposerViewModel.A00;
        if (fbUserSessionImpl == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (csz.areEqual(str, fbUserSessionImpl.A00)) {
            return false;
        }
        2OW r5 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
        FbUserSession fbUserSession = statusComposerViewModel.A00;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        0ry r3 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
        csz.A0q(r3, 1);
        if (!r5.A0E(fbUserSession, r3) || !r5.A0N(r3) || !2OW.A03(fbUserSession, r3)) {
            return false;
        }
        int iOrdinal = r3.ordinal();
        if (iOrdinal == 1) {
            r2 = 1B2.A06();
            j = 72344369004494960L;
        } else {
            if (iOrdinal != 0) {
                return false;
            }
            r2 = 1B2.A06();
            j = 72343325327439554L;
        }
        return 18k.A1Y(r2, j);
    }

    public static final boolean A0J(StatusComposerViewModel statusComposerViewModel) {
        List list = statusComposerViewModel.A0G;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                StatusElementModel.StatusActivityElementModel statusActivityElementModelA0X = AbstractC1600L6t.A0X(it);
                if (!(statusActivityElementModelA0X instanceof StatusElementModel.StatusActivityElementModel)) {
                    return true;
                }
                StatusElementModel.StatusActivityElementModel statusActivityElementModel = statusActivityElementModelA0X;
                if (!statusActivityElementModel.A09) {
                    if (statusActivityElementModel.A04 != null) {
                        return true;
                    }
                    String str = statusActivityElementModel.A07;
                    if (str != null && str.length() != 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0K(StatusComposerViewModel statusComposerViewModel) {
        if (statusComposerViewModel.A0W) {
            return false;
        }
        return ANR.A1Y(statusComposerViewModel.A0H) || A0J(statusComposerViewModel);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final boolean A0L(StatusComposerViewModel statusComposerViewModel) throws 0S4 {
        0ry r3 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
        0ry r2 = 0ry.A05;
        19I.A0F(statusComposerViewModel.A0m);
        FbUserSession fbUserSession = statusComposerViewModel.A00;
        if (r3 == r2) {
            if (fbUserSession != null) {
                return 18k.A1Y(1B2.A06(), 72342728328163401L);
            }
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (fbUserSession != null) {
            return 18k.A1Y(1B2.A06(), 72342522171370855L);
        }
        csz.A0x("fbUserSession");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final boolean A0M(StatusComposerViewModel statusComposerViewModel, StatusElementModel.StatusActivityElementModel statusActivityElementModel, String str, boolean z) throws 0S4 {
        if (!statusActivityElementModel.A09 && C5412MpT.A00(str) >= ((C2519LdU) statusComposerViewModel.A0u.getValue()).A01) {
            List list = statusComposerViewModel.A0G;
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC1603L6w.A1W(arrayListA0z, it);
            }
            if (arrayListA0z.size() == 1 && A0H(statusComposerViewModel)) {
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                0ry r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                csz.A0q(r1, 1);
                if (18k.A1Y(1B2.A06(), r1 == 0ry.A05 ? 72342728332357755L : 72342522176744864L)) {
                    if (!z) {
                        2OW r2 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                        FbUserSession fbUserSession = statusComposerViewModel.A00;
                        if (fbUserSession == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        if (r2.A0G(fbUserSession, (0ry) 19I.A0F(statusComposerViewModel.A0g))) {
                            return false;
                        }
                    }
                    A0A(statusComposerViewModel, 0Rv.A00);
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A0N(StatusComposerViewModel statusComposerViewModel, String str) {
        if (!QJX.A19(str) && statusComposerViewModel.A0H.size() < 3) {
            List list = statusComposerViewModel.A0G;
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC1603L6w.A1W(arrayListA0z, it);
            }
            if (arrayListA0z.size() == 1 && (QJb.A0x(arrayListA0z) instanceof StatusElementModel.StatusActivityElementModel)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final boolean A0O(StatusComposerViewModel statusComposerViewModel, boolean z) throws 0S4 {
        if (!z) {
            return false;
        }
        19I.A0F(statusComposerViewModel.A0m);
        FbUserSession fbUserSession = statusComposerViewModel.A00;
        if (fbUserSession != null) {
            return 2OW.A03(fbUserSession, (0ry) 19I.A0F(statusComposerViewModel.A0g)) && !18m.A1V(statusComposerViewModel.A0A, false);
        }
        18k.A1I();
        throw 0S4.createAndThrow();
    }

    public static final boolean A0P(StatusElementModel.StatusActivityElementModel statusActivityElementModel, String str, String str2) {
        if (statusActivityElementModel.A0A && str == null) {
            return str2 == null || str2.length() == 0;
        }
        return false;
    }

    public static final boolean A0Q(StatusElementModel statusElementModel) {
        return (statusElementModel instanceof StatusElementModel.StatusActivityElementModel) && ((StatusElementModel.StatusActivityElementModel) statusElementModel).A09;
    }

    public static final String[] A0R(StatusComposerViewModel statusComposerViewModel) {
        List list = statusComposerViewModel.A0G;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA02.add(AbstractC1600L6t.A0X(it).A00.name());
        }
        return 001.A1b(arrayListA02, 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    public final StatusElementModel A0S(StatusElementModel statusElementModel) throws 0S4 {
        boolean z;
        Object next;
        Integer num;
        String str;
        csz.A0q(statusElementModel, 0);
        StatusElementType statusElementType = this.A08;
        StatusElementType statusElementType2 = StatusElementType.ACTIVITY;
        if (statusElementType != statusElementType2) {
            this.A08 = statusElementType2;
            z = true;
        } else {
            z = false;
        }
        if (this.A0W) {
            this.A0W = false;
            z = true;
        }
        StatusElementModel.StatusActivityElementModel statusActivityElementModel = null;
        if (csz.areEqual(this.A07, statusElementModel)) {
            if (z) {
            }
            return statusActivityElementModel;
        }
        StatusElementModel.StatusActivityElementModel statusActivityElementModel2 = this.A07;
        if (statusActivityElementModel2 instanceof StatusElementModel.StatusActivityElementModel) {
            StatusElementModel.StatusActivityElementModel statusActivityElementModel3 = statusActivityElementModel2;
            if (!csz.areEqual(statusActivityElementModel3.A06, statusElementModel instanceof StatusElementModel.StatusActivityElementModel ? ((StatusElementModel.StatusActivityElementModel) statusElementModel).A06 : null) && statusActivityElementModel3.A04 == null && ((str = statusActivityElementModel3.A07) == null || str.length() == 0)) {
                List list = this.A0G;
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj : list) {
                    ANS.A1I(((StatusElementModel) obj).A01(), statusActivityElementModel3.A06, obj, arrayListA0z);
                }
                this.A0G = arrayListA0z;
            } else {
                statusActivityElementModel2 = null;
            }
        } else {
            statusActivityElementModel2 = null;
        }
        Iterator it = this.A0G.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!csz.areEqual(((StatusElementModel) next).A01(), statusElementModel.A01()));
        StatusElementModel statusElementModel2 = (StatusElementModel) next;
        if (statusElementModel2 != null) {
            statusElementModel = statusElementModel2;
        }
        if (statusElementModel instanceof StatusElementModel.StatusActivityElementModel) {
            StatusElementModel.StatusActivityElementModel statusActivityElementModel4 = (StatusElementModel.StatusActivityElementModel) statusElementModel;
            if (statusActivityElementModel4.A09 && statusActivityElementModel4.A0A && (num = statusActivityElementModel4.A01) != null) {
                C5332Mmc c5332Mmc = this.A05;
                if (c5332Mmc == null) {
                    csz.A0x("statusCreationLogger");
                    throw 0S4.createAndThrow();
                }
                EnumC4243MHs enumC4243MHs = EnumC4243MHs.A0Z;
                MHS mhsA04 = C5332Mmc.A04(num);
                String str2 = c5332Mmc.A02;
                if (str2 != null) {
                    0K2 r1 = C5332Mmc.A01(c5332Mmc);
                    if (r1.isSampled()) {
                        AbstractC1602L6v.A1F(enumC4243MHs, r1, str2);
                        AbstractC1601L6u.A1N(mhsA04, r1);
                    }
                }
            }
        }
        this.A07 = statusElementModel;
        statusActivityElementModel = statusActivityElementModel2;
        A06(this);
        return statusActivityElementModel;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    public final Object A0T(5Bx r7) {
        NGT ngt;
        boolean z;
        if (r7 instanceof NGT) {
            ngt = (NGT) r7;
            if (ngt.$t == 1) {
                int i = ngt.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngt.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngt = new NGT(this, r7, 1);
                }
            } else {
                ngt = new NGT(this, r7, 1);
            }
        } else {
            ngt = new NGT(this, r7, 1);
        }
        Object objA02 = ngt.A01;
        1HI r3 = 1HI.A02;
        int i2 = ngt.A00;
        if (i2 == 0) {
            04M.A01(objA02);
            if (A0I(this)) {
                L8I l8iA0R = L8I.A0R(this, null, 79);
                ngt.A00 = 1;
                objA02 = 7Hy.A02(ngt, l8iA0R, 2000L);
                if (objA02 == r3) {
                    return r3;
                }
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA02);
        Boolean bool = (Boolean) objA02;
        if (bool != null) {
            z = !bool.booleanValue();
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final ArrayList A0U() {
        List list = this.A0G;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1603L6w.A1W(arrayListA0z, it);
        }
        return QJb.A1D(this.A0H, arrayListA0z);
    }

    public final void A0V() {
        this.A0b = AbstractC1602L6v.A18(this.A0b);
        this.A0L = 4NS.A0N();
        QJa qJa = QJa.A00;
        this.A0K = qJa;
        A0E(this, qJa, false);
    }

    public final void A0W() {
        Yoq yoq = this.A0r;
        if (yoq.getValue() == MBL.AWAITING_SURFACE_COMPLETION) {
            Dhh.A1I(yoq, MBL.COMPLETED_PENDING_VIEW);
        }
    }

    public final void A0X() {
        if (this.A0W) {
            A0D(this, QJa.A00);
            if (this.A0W) {
                this.A0W = false;
                A06(this);
            }
        }
    }

    public final void A0Y() {
        if (this.A0G.isEmpty() && this.A0H.isEmpty() && this.A08 != StatusElementType.EMOJI) {
            A0D(this, Collections.singletonList(A00(this)));
            if (!this.A0W) {
                this.A0W = true;
                A06(this);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void A0Z() throws 0S4 {
        if (this.A0c || this.A08 != StatusElementType.ACTIVITY) {
            return;
        }
        19I.A0F(this.A0m);
        if (this.A00 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        if (2OW.A05((0ry) 19I.A0F(this.A0g))) {
            19I.A0F(this.A0m);
            if (this.A00 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            0ry r1 = (0ry) 19I.A0F(this.A0g);
            csz.A0q(r1, 1);
            if (18k.A1Y(1B2.A06(), r1 == 0ry.A05 ? 72342728335962263L : 72342522181463490L)) {
                this.A0c = true;
                A06(this);
            }
        }
    }

    public final void A0a() {
        Rnc rnc = (Rnc) 19I.A0F(this.A0i);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        rnc.A04(fbUserSession, (AudienceSelection) null, R4O.A04);
        this.A0J = null;
        this.A0D = null;
        this.A0M = null;
        this.A0U = true;
        AudienceType audienceType = this.A01;
        AudienceType audienceType2 = MVF.A00;
        if (audienceType == audienceType2 && this.A03 == null) {
            return;
        }
        this.A01 = audienceType2;
        this.A03 = null;
        A06(this);
    }

    public final void A0b(StatusActivityModel statusActivityModel, StatusElementModel statusElementModel, String str) {
        String str2;
        String str3;
        String str4;
        if (statusElementModel == null || !(statusElementModel instanceof StatusElementModel.StatusActivityElementModel)) {
            return;
        }
        StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel.StatusActivityElementModel) statusElementModel;
        if (statusActivityModel != null) {
            str2 = statusActivityModel.A02;
            str3 = statusActivityModel.A01;
        } else {
            str2 = null;
            str3 = null;
        }
        String str5 = statusActivityElementModel.A07;
        boolean zA0P = A0P(statusActivityElementModel, str2, str5);
        String str6 = statusActivityElementModel.A06;
        List list = statusActivityElementModel.A08;
        boolean z = statusActivityElementModel.A0A;
        Integer num = statusActivityElementModel.A01;
        Integer num2 = statusActivityElementModel.A02;
        StatusElementType statusElementType = statusActivityElementModel.A00;
        csz.A0h(str6);
        StatusElementModel.StatusActivityElementModel statusActivityElementModel2 = new StatusElementModel.StatusActivityElementModel(statusElementType, num, num2, str2, str3, str, str5, str6, list, zA0P, z);
        A0e(statusElementModel, statusActivityElementModel2);
        String str7 = statusActivityElementModel.A06;
        StatusElementModel statusElementModel2 = this.A07;
        if (csz.areEqual(str7, statusElementModel2 != null ? statusElementModel2.A01() : null) || (statusActivityElementModel2.A04 == null && ((str4 = statusActivityElementModel2.A07) == null || str4.length() == 0))) {
            A0d(statusActivityElementModel2);
        }
        A0V();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008a  */
    public final void A0c(StatusElementModel statusElementModel) {
        boolean z;
        boolean z2 = true;
        Dhh.A1Q(this.A0N);
        if (!this.A0W && !this.A0G.isEmpty()) {
            List list = this.A0G;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!A0Q(AbstractC1600L6t.A0X(it))) {
                        z2 = false;
                        break;
                    }
                }
            }
        }
        QJa qJa = this.A0W ? QJa.A00 : this.A0G;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it2 = qJa.iterator();
        while (it2.hasNext()) {
            AbstractC1603L6w.A1W(arrayListA0z, it2);
        }
        ArrayList arrayListA11 = 001.A11(arrayListA0z);
        if (AbstractC1600L6t.A0A(statusElementModel, arrayListA11) <= 3) {
            this.A0G = arrayListA11;
            this.A0W = false;
            boolean z3 = statusElementModel instanceof StatusElementModel.StatusActivityElementModel;
            if (z3) {
                this.A07 = statusElementModel;
                this.A08 = StatusElementType.ACTIVITY;
            }
            A04(this);
            A06(this);
            if (!z2 || z3 || (statusElementModel instanceof StatusElementModel.StatusEmojiElementModel) || this.A0G.size() >= 3) {
                return;
            }
            boolean z4 = statusElementModel instanceof StatusElementModel.StatusPhotoElementModel;
            if (!(statusElementModel instanceof StatusElementModel.StatusMusicElementModel)) {
                z = statusElementModel instanceof StatusElementModel$StatusAudioElementModel;
            }
            A0F(this, null, z4, z, false);
        }
    }

    public final void A0d(StatusElementModel statusElementModel) {
        if (csz.areEqual(this.A07, statusElementModel)) {
            return;
        }
        this.A07 = statusElementModel;
        A06(this);
    }

    public final void A0e(StatusElementModel statusElementModel, StatusElementModel statusElementModel2) {
        csz.A0n(statusElementModel);
        ArrayList arrayListA1F = QJb.A1F(this.A0G);
        Iterator it = arrayListA1F.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (csz.areEqual(AbstractC1600L6t.A0X(it).A01(), statusElementModel.A01())) {
                if (i != -1) {
                    arrayListA1F.set(i, statusElementModel2);
                    A0D(this, arrayListA1F);
                    return;
                }
                return;
            }
            i++;
        }
    }

    public final void A0f(StatusElementType statusElementType) {
        if (this.A08 != statusElementType) {
            this.A08 = statusElementType;
            A06(this);
        }
    }

    public final void A0g(String str) {
        csz.A0q(str, 0);
        0V3[] r0 = StatusElementModel.StatusEmojiElementModel.A02;
        StatusElementModel.StatusEmojiElementModel statusEmojiElementModel = new StatusElementModel.StatusEmojiElementModel(str, 18l.A0f());
        ArrayList arrayListA1F = QJb.A1F(this.A0H);
        if (AbstractC1600L6t.A0A(statusEmojiElementModel, arrayListA1F) <= 3) {
            this.A0H = arrayListA1F;
            A06(this);
        }
        A0X();
        A0E(this, this.A0H.size() >= 3 ? QJa.A00 : A03(this, this.A0I), false);
    }

    public final void A0h(String str) {
        C5832MwG c5832MwG;
        csz.A0n(str);
        C4321MKs c4321MKs = this.A04;
        if (str.equals((c4321MKs == null || (c5832MwG = c4321MKs.A01) == null) ? null : c5832MwG.A03)) {
            this.A04 = null;
        }
    }

    public final void A0i(String str, List list) {
        Object next;
        csz.A0n(str);
        List list2 = this.A0G;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AbstractC1602L6v.A1U(arrayListA0z, it);
        }
        Iterator it2 = arrayListA0z.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!str.equals(((StatusElementModel.StatusActivityElementModel) next).A06));
        StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel.StatusActivityElementModel) next;
        if (statusActivityElementModel != null) {
            0V3[] r0 = StatusElementModel.StatusActivityElementModel.A0B;
            StatusElementModel.StatusActivityElementModel statusActivityElementModelA0V = AbstractC1603L6w.A0V(statusActivityElementModel, list);
            A0e(statusActivityElementModel, statusActivityElementModelA0V);
            String str2 = statusActivityElementModelA0V.A06;
            StatusElementModel statusElementModel = this.A07;
            if (csz.areEqual(str2, statusElementModel != null ? statusElementModel.A01() : null)) {
                A0d(statusActivityElementModelA0V);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void A0j(boolean z) throws 0S4 {
        if (this.A0Y) {
            List list = this.A0F;
            if (list == null || list.isEmpty()) {
                list = null;
            }
            this.A0E = list;
            this.A0Y = false;
            this.A0O = z;
            this.A0F = null;
            A0Y();
            A06(this);
            C5332Mmc c5332Mmc = this.A05;
            if (c5332Mmc == null) {
                csz.A0x("statusCreationLogger");
                throw 0S4.createAndThrow();
            }
            c5332Mmc.A0C(this.A0E);
        }
    }

    public final boolean A0k() {
        String str;
        if (this.A0W) {
            return false;
        }
        Iterator it = this.A0G.iterator();
        while (it.hasNext()) {
            StatusElementModel.StatusActivityElementModel statusActivityElementModelA0X = AbstractC1600L6t.A0X(it);
            if (statusActivityElementModelA0X instanceof StatusElementModel.StatusActivityElementModel) {
                StatusElementModel.StatusActivityElementModel statusActivityElementModel = statusActivityElementModelA0X;
                if (!statusActivityElementModel.A09 && statusActivityElementModel.A04 == null && ((str = statusActivityElementModel.A07) == null || str.length() == 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final boolean A0l() throws 0S4 {
        Ro1 ro1 = (Ro1) 19I.A0F(this.A0j);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            return ro1.A03(fbUserSession);
        }
        18k.A1I();
        throw 0S4.createAndThrow();
    }

    public void onCleared() {
        if (!this.A0T) {
            ArrayList arrayListA0U = A0U();
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj : arrayListA0U) {
                if (obj instanceof StatusElementModel$StatusAudioElementModel) {
                    arrayListA0z.add(obj);
                }
            }
            A0G(arrayListA0z);
        }
        5Jf r1 = this.A0b;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        Dhg.A1J(this.A0q, true);
        BroadcastReceiver broadcastReceiver = this.A09;
        if (broadcastReceiver != null) {
            0ZN.A00().unregisterReceiver(broadcastReceiver);
        }
        this.A09 = null;
    }
}
