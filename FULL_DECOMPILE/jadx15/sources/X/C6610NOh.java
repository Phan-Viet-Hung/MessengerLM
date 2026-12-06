package X;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.text.Layout;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fds.FDSListCell;
import com.facebook.fds.bottomsheet.FDSBottomSheet;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.fds.text.FDSText;
import com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.voice.attachments.VoiceAttachmentPickerSheet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceConnectionStateUpdateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoicePlaySoundEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import com.fbpay.w3c.CardDetails;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6610NOh extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6610NOh(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    public static 1Rt A00(1Rt r1, Object obj, int i) {
        return 20Y.A0T(r1, new C6610NOh(obj, i));
    }

    public static Object A01(Object obj, C6610NOh c6610NOh) {
        csz.A0n(obj);
        return c6610NOh.A00;
    }

    public static Function1 A02(2Gk r1, Object obj, int i) {
        Function1 function1A01 = 2Vi.A01(r1, new C6610NOh(obj, i));
        r1.A07();
        return function1A01;
    }

    public static C6610NOh A03(Object obj, int i) {
        return new C6610NOh(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:289:0x0a36 A[PHI: r0 r1
      0x0a36: PHI (r0v350 java.lang.Object) = 
      (r0v320 java.lang.Object)
      (r0v0 java.lang.Object)
      (r0v0 java.lang.Object)
      (r0v0 java.lang.Object)
      (r0v0 java.lang.Object)
      (r0v351 java.lang.Object)
     binds: [B:232:0x086b, B:229:0x084b, B:226:0x0823, B:288:0x0a34, B:213:0x0755, B:212:0x074a] A[DONT_GENERATE, DONT_INLINE]
      0x0a36: PHI (r1v370 X.5nA) = (r1v344 X.5nA), (r1v346 X.5nA), (r1v352 X.5nA), (r1v363 X.5nA), (r1v369 X.5nA), (r1v372 X.5nA) binds: [B:232:0x086b, B:229:0x084b, B:226:0x0823, B:288:0x0a34, B:213:0x0755, B:212:0x074a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:336:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:341:0x0bd8  */
    /* JADX WARN: Code duplicated, block: B:351:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:353:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:368:0x0cd5  */
    /* JADX WARN: Code duplicated, block: B:372:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:484:0x0f68  */
    /* JADX WARN: Code duplicated, block: B:49:0x013d  */
    /* JADX WARN: Code duplicated, block: B:533:0x1082  */
    /* JADX WARN: Code duplicated, block: B:535:0x1089  */
    /* JADX WARN: Code duplicated, block: B:584:0x11a6  */
    /* JADX WARN: Code duplicated, block: B:627:0x12b2  */
    /* JADX WARN: Code duplicated, block: B:633:0x12c7  */
    /* JADX WARN: Code duplicated, block: B:635:0x12cd  */
    /* JADX WARN: Code duplicated, block: B:712:0x143b  */
    /* JADX WARN: Code duplicated, block: B:719:0x145d  */
    /* JADX WARN: Code duplicated, block: B:721:0x1463  */
    /* JADX WARN: Code duplicated, block: B:741:0x1508  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v71, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4, 0Up {
        int i;
        boolean zA00;
        int iA01;
        ContactEntryModel contactEntryModel;
        boolean z;
        emx emxVar;
        Integer num;
        boolean z2;
        LinearLayout linearLayout;
        Hnd hnd;
        AiVoiceConnectionStateUpdateEvent aiVoiceConnectionStateUpdateEvent;
        Hnd hnd2;
        Integer num2;
        SendMessageEvent aiVoicePlaySoundEvent;
        LinearLayout linearLayout2;
        boolean z3;
        5zE r3;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        int i2;
        C2491Lcz c2491Lcz;
        7HZ r4;
        int i3;
        InterfaceC6742NTk interfaceC6742NTk;
        37n r0;
        String str;
        LinearLayout linearLayout3;
        Runnable n8e;
        String str2;
        Hnd hnd3;
        AiVoiceConnectionStateUpdateEvent aiVoiceConnectionStateUpdateEvent2;
        Hnd hnd4;
        Integer num3;
        ActivateCameraEvent aiVoicePlaySoundEvent2;
        ActivateCameraEvent activateCameraEventA01;
        Function0 function0;
        EnumC4147MDq enumC4147MDq;
        Object value;
        boolean z4;
        boolean z5;
        String str3;
        Yod yod;
        boolean z6;
        boolean z7;
        boolean z8;
        String str4;
        boolean z9;
        boolean z10;
        Object value2;
        NQU nqu;
        Yod yod2;
        boolean z11;
        String str5;
        int i4;
        boolean z12;
        String str6;
        boolean z13;
        String strValueOf;
        int i5;
        String str7;
        Integer num4;
        7HZ r5;
        Function1 function1;
        boolean z14;
        5nA r1;
        Object objValueOf;
        Intent intent;
        09v r2;
        Object next;
        String strA06;
        int iA02;
        int i6;
        C1800LFs c1800LFs;
        FtQ ftQ;
        gbW gbw;
        View.OnClickListener onClickListenerCSz;
        View.OnClickListener onClickListenerCSz2;
        FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity;
        ?? r6;
        Object c4470MQv = obj;
        try {
            switch (this.$t) {
                case 0:
                    return Integer.valueOf((int) TypedValue.applyDimension(1, 001.A00(c4470MQv), 7Bs.A0D((Context) this.A00)));
                case TonePalette.NEUTRAL /* 1 */:
                case 19:
                case 20:
                case 51:
                case 65:
                case 89:
                case 91:
                case 151:
                    function0 = (Function0) this.A00;
                    function0.invoke();
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    C3611Lvs c3611Lvs = (C3611Lvs) this.A00;
                    Ead ead = c3611Lvs.A03;
                    if (ead != null) {
                        float fA03 = 1.0f - (1Zw.A03(ead.A00, 0.0f, 1.0f) / 0.6f);
                        if (fA03 < 0.0f || fA03 <= 0.0f) {
                            c3611Lvs.A05.invoke(C1799LFr.A00);
                        }
                    }
                    return Unit.INSTANCE;
                case 3:
                    c1800LFs = (C1800LFs) this.A00;
                    FtS ftS = c1800LFs.A00;
                    if (ftS != null && (onClickListenerCSz2 = ftS.CSz()) != null) {
                        onClickListenerCSz2.onClick(null);
                    }
                    ftQ = c1800LFs.A02;
                    if (ftQ != null) {
                        gbw = gbW.A04;
                        ftQ.EB0(gbw, 0Rv.A00);
                    }
                    c1800LFs.A1O();
                    return Unit.INSTANCE;
                case 4:
                    c1800LFs = (C1800LFs) this.A00;
                    FtS ftS2 = c1800LFs.A01;
                    if (ftS2 != null && (onClickListenerCSz = ftS2.CSz()) != null) {
                        onClickListenerCSz.onClick(null);
                    }
                    ftQ = c1800LFs.A02;
                    if (ftQ != null) {
                        gbw = gbW.A06;
                        ftQ.EB0(gbw, 0Rv.A00);
                    }
                    c1800LFs.A1O();
                    return Unit.INSTANCE;
                case 5:
                    1Rz r7 = (1Rz) c4470MQv;
                    C2910LkY c2910LkY = (C2910LkY) A01(r7, this);
                    emx emxVar2 = c2910LkY.A00;
                    List list = c2910LkY.A01;
                    csz.A0n(emxVar2);
                    csz.A0o(list);
                    C2656LgS c2656LgS = new C2656LgS();
                    c2656LgS.A00 = emxVar2;
                    c2656LgS.A01 = list;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r7.A00(c2656LgS);
                    AbstractC1601L6u.A1O(c2910LkY.A00, r7);
                    return Unit.INSTANCE;
                case 6:
                    Uic uic = (Uic) c4470MQv;
                    ((C3186Lp0) A01(uic, this)).A00.setValue(uic.A00());
                    return Unit.INSTANCE;
                case 7:
                case 10:
                case 13:
                case 14:
                case 17:
                case 24:
                case 25:
                case 26:
                case 27:
                case 29:
                case 34:
                case 38:
                case 41:
                case 46:
                default:
                    Fv3.A1Y(this.A00, c4470MQv);
                    return Unit.INSTANCE;
                case 8:
                    iA02 = 001.A00(c4470MQv);
                    function1 = ((C3186Lp0) this.A00).A0F;
                    objValueOf = Integer.valueOf(iA02);
                    function1.invoke(objValueOf);
                    return Unit.INSTANCE;
                case 9:
                    1Rz r8 = (1Rz) c4470MQv;
                    csz.A0q(r8, 0);
                    long j = C3526LuV.A06;
                    d7p d7pVar = (d7p) this.A00;
                    r8.A00(new C3526LuV(d7pVar.A01, null, C6557NMf.A02(d7pVar, 6), false, false, false));
                    String strA00 = AbstractC4450MQa.A00(d7pVar.A01, 4HW.A14(r8));
                    if (strA00 == null) {
                        i6 = 7Uc.A00(d7pVar.A01.A0F, eGv.A0T, true) ? 2132017245 : 2132017244;
                    }
                    emx emxVar3 = d7pVar.A01;
                    2Qs r9 = 2Qs.A08;
                    r8.A00(new C3307Lqx(emxVar3, r9, strA00, i6));
                    if (eef.A02(d7pVar.A01)) {
                        r8.A00(new C3307Lqx(d7pVar.A01, r9, null, 2132017219));
                    }
                    AbstractC1601L6u.A1O(d7pVar.A01, r8);
                    return Unit.INSTANCE;
                case 11:
                    iA02 = 001.A00(c4470MQv);
                    function1 = ((C3141LoH) this.A00).A08;
                    objValueOf = Integer.valueOf(iA02);
                    function1.invoke(objValueOf);
                    return Unit.INSTANCE;
                case 12:
                    Uic uic2 = (Uic) c4470MQv;
                    ((C3187Lp1) A01(uic2, this)).A00.setValue(uic2.A00());
                    return Unit.INSTANCE;
                case 15:
                    iA02 = 001.A00(c4470MQv);
                    function1 = ((C3187Lp1) this.A00).A0E;
                    objValueOf = Integer.valueOf(iA02);
                    function1.invoke(objValueOf);
                    return Unit.INSTANCE;
                case 16:
                    Uic uic3 = (Uic) c4470MQv;
                    ((C3131Lo7) A01(uic3, this)).A00.setValue(uic3.A00());
                    return Unit.INSTANCE;
                case 18:
                    ((C2985Lll) this.A00).A01.postValue(Integer.valueOf(001.A00(c4470MQv)));
                    return Unit.INSTANCE;
                case 21:
                    Uic uic4 = (Uic) c4470MQv;
                    Fv6.A1H(uic4, A01(uic4, this));
                    return Unit.INSTANCE;
                case 22:
                    Uic uic5 = (Uic) c4470MQv;
                    Fv6.A1H(uic5, A01(uic5, this));
                    return Unit.INSTANCE;
                case 23:
                    Uic uic6 = (Uic) c4470MQv;
                    Fv6.A1H(uic6, A01(uic6, this));
                    return Unit.INSTANCE;
                case 28:
                    Uic uic7 = (Uic) c4470MQv;
                    Fv6.A1H(uic7, A01(uic7, this));
                    return Unit.INSTANCE;
                case 30:
                    Uic uic8 = (Uic) c4470MQv;
                    Fv6.A1H(uic8, A01(uic8, this));
                    return Unit.INSTANCE;
                case 31:
                    Uic uic9 = (Uic) c4470MQv;
                    Fv6.A1H(uic9, A01(uic9, this));
                    return Unit.INSTANCE;
                case 32:
                    function0 = ((C2836LjM) this.A00).A02;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 33:
                    ((C3132Lo8) A01(c4470MQv, this)).A09.invoke(c4470MQv);
                    return Unit.INSTANCE;
                case 35:
                    ((C3132Lo8) this.A00).A04.setValue(Integer.valueOf(001.A00(c4470MQv)));
                    return Unit.INSTANCE;
                case 36:
                    1Rz r10 = (1Rz) c4470MQv;
                    1Rt r11 = 2H1.A0L(Fv3.A0S(r10, 0), Fv5.A0u());
                    C2837LjN c2837LjN = (C2837LjN) this.A00;
                    ArrayList arrayListA0z = 001.A0z();
                    emx emxVar4 = c2837LjN.A02;
                    int i7 = c2837LjN.A00;
                    Integer numValueOf = Integer.valueOf(C4850Mch.A00(emxVar4.A0O, 1js.A1h));
                    2Qs r12 = 2Qs.A08;
                    csz.A0n(emxVar4);
                    C3306Lqw c3306Lqw = new C3306Lqw();
                    c3306Lqw.A01 = emxVar4;
                    c3306Lqw.A00 = i7;
                    c3306Lqw.A02 = r12;
                    c3306Lqw.A03 = numValueOf;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3306Lqw);
                    r10.A00(new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                    return Unit.INSTANCE;
                case 37:
                    ((C3114Lnq) A01(c4470MQv, this)).A07.invoke(c4470MQv);
                    return Unit.INSTANCE;
                case 39:
                    iA02 = 001.A00(c4470MQv);
                    function1 = ((C3114Lnq) this.A00).A08;
                    objValueOf = Integer.valueOf(iA02);
                    function1.invoke(objValueOf);
                    return Unit.INSTANCE;
                case 40:
                    ((C3066Ln4) A01(c4470MQv, this)).A07.invoke(c4470MQv);
                    return Unit.INSTANCE;
                case 42:
                    Fv3.A1R((2Vu) this.A00, 001.A00(c4470MQv));
                    return Unit.INSTANCE;
                case 43:
                    1Rz r13 = (1Rz) c4470MQv;
                    1Rt r14 = 2H1.A0L(Fv3.A0S(r13, 0), Fv5.A0u());
                    C2913Lkb c2913Lkb = (C2913Lkb) this.A00;
                    ArrayList arrayListA0z2 = 001.A0z();
                    emx emxVar5 = c2913Lkb.A03;
                    int i8 = c2913Lkb.A00;
                    2Qs r15 = 2Qs.A08;
                    csz.A0n(emxVar5);
                    C3306Lqw c3306Lqw2 = new C3306Lqw();
                    c3306Lqw2.A01 = emxVar5;
                    c3306Lqw2.A00 = i8;
                    c3306Lqw2.A02 = r15;
                    c3306Lqw2.A03 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3306Lqw2);
                    r13.A00(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    return Unit.INSTANCE;
                case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                    function0 = ((C2737Lhl) this.A00).A02;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 45:
                    contactEntryModel = (ContactEntryModel) c4470MQv;
                    z = false;
                    csz.A0q(contactEntryModel, 0);
                    emxVar = ((C2914Lkc) this.A00).A00;
                    num = 0Rv.A01;
                    return new C3268LqK(contactEntryModel, emxVar, num, z);
                case 47:
                    C3392LsK c3392LsK = (C3392LsK) this.A00;
                    if (c3392LsK.A05 && !c3392LsK.A06) {
                        function0 = c3392LsK.A04;
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                case 48:
                    function0 = ((C2916Lke) this.A00).A03;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 49:
                    C3367Lrv c3367Lrv = (C3367Lrv) this.A00;
                    long j2 = C3367Lrv.A05;
                    function0 = c3367Lrv.A04;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 50:
                    1PO r16 = (1PO) c4470MQv;
                    csz.A0q(r16, 0);
                    2Vu r17 = (2Vu) this.A00;
                    if (AbstractC1601L6u.A05(r16) != 0) {
                        z2 = AbstractC1601L6u.A05(r16) == 2;
                    }
                    Fv4.A1H(r17, z2);
                    return false;
                case 52:
                    C3403LsV c3403LsV = (C3403LsV) this.A00;
                    long j3 = C3403LsV.A07;
                    function0 = c3403LsV.A06;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 53:
                    contactEntryModel = (ContactEntryModel) c4470MQv;
                    z = false;
                    csz.A0q(contactEntryModel, 0);
                    C3098Lna c3098Lna = (C3098Lna) this.A00;
                    emxVar = c3098Lna.A01;
                    num = c3098Lna.A02;
                    return new C3268LqK(contactEntryModel, emxVar, num, z);
                case 54:
                    function1 = ((C3067Ln5) this.A00).A06;
                    iA02 = 18n.A01((Number) c4470MQv);
                    objValueOf = Integer.valueOf(iA02);
                    function1.invoke(objValueOf);
                    return Unit.INSTANCE;
                case 55:
                    function0 = ((C2738Lhm) this.A00).A01;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 56:
                    MWZ mwz = (MWZ) c4470MQv;
                    C3173Lon c3173Lon = (C3173Lon) A01(mwz, this);
                    String str8 = c3173Lon.A00.A0I().A06.A01;
                    if (!mwz.A00 && !QJX.A19(c3173Lon.A04) && !emu.A0B(emu.A04((ContactValuesModel) null, c3173Lon.A04, c3173Lon.A05, c3173Lon.A06, (String) null, (String) null, (String) null, str8))) {
                        function1 = c3173Lon.A0A;
                        z14 = true;
                        objValueOf = Boolean.valueOf(z14);
                        function1.invoke(objValueOf);
                    }
                    return Unit.INSTANCE;
                case 57:
                    MWZ mwz2 = (MWZ) c4470MQv;
                    C3173Lon c3173Lon2 = (C3173Lon) A01(mwz2, this);
                    String str9 = c3173Lon2.A00.A0I().A06.A01;
                    if (!mwz2.A00 && !QJX.A19(c3173Lon2.A05) && !emu.A0D(emu.A04((ContactValuesModel) null, c3173Lon2.A04, c3173Lon2.A05, c3173Lon2.A06, (String) null, (String) null, (String) null, str9), c3173Lon2.A05)) {
                        function1 = c3173Lon2.A0B;
                        z14 = true;
                        objValueOf = Boolean.valueOf(z14);
                        function1.invoke(objValueOf);
                    }
                    return Unit.INSTANCE;
                case 58:
                    MWZ mwz3 = (MWZ) c4470MQv;
                    C3173Lon c3173Lon3 = (C3173Lon) A01(mwz3, this);
                    CardDetails cardDetailsA04 = emu.A04((ContactValuesModel) null, c3173Lon3.A04, c3173Lon3.A05, c3173Lon3.A06, (String) null, (String) null, (String) null, c3173Lon3.A00.A0I().A06.A01);
                    if (!mwz3.A00 && !QJX.A19(c3173Lon3.A06) && !MQY.A00(cardDetailsA04.A07, cardDetailsA04.A08)) {
                        function1 = c3173Lon3.A0C;
                        z14 = true;
                        objValueOf = Boolean.valueOf(z14);
                        function1.invoke(objValueOf);
                    }
                    return Unit.INSTANCE;
                case 59:
                    CardDetails cardDetails = (CardDetails) c4470MQv;
                    csz.A0q(cardDetails, 0);
                    C3411Lsd c3411Lsd = (C3411Lsd) this.A00;
                    emx emxVar6 = c3411Lsd.A00;
                    boolean z15 = false;
                    if (ehz.A03(emxVar6, false) && eAM.A00(emxVar6, cardDetails)) {
                        z15 = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z15);
                    boolean z16 = c3411Lsd.A01;
                    boolean z17 = c3411Lsd.A02;
                    csz.A0n(emxVar6);
                    csz.A0o(cardDetails);
                    C2986Llm c2986Llm = new C2986Llm();
                    c2986Llm.A00 = emxVar6;
                    c2986Llm.A01 = cardDetails;
                    c2986Llm.A02 = boolValueOf;
                    c2986Llm.A03 = z16;
                    c2986Llm.A04 = z17;
                    c2986Llm.A05 = false;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c2986Llm;
                case 60:
                    Udt udt = (Udt) c4470MQv;
                    csz.A0n(udt);
                    if (udt.A00 == 6) {
                        C3486Ltq c3486Ltq = (C3486Ltq) this.A00;
                        if (c3486Ltq.A03) {
                            Function0 function2 = c3486Ltq.A02;
                            function2.invoke();
                            zA00 = true;
                        }
                        return Boolean.valueOf(zA00);
                    }
                    zA00 = false;
                    return Boolean.valueOf(zA00);
                case 61:
                    C3301Lqr c3301Lqr = (C3301Lqr) this.A00;
                    long j4 = C3301Lqr.A04;
                    function0 = c3301Lqr.A02;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 62:
                    C3370Lry c3370Lry = (C3370Lry) this.A00;
                    Typeface typeface = C3370Lry.A0H;
                    function0 = c3370Lry.A03;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 63:
                    C3597Lve c3597Lve = (C3597Lve) this.A00;
                    Typeface typeface2 = C3597Lve.A0L;
                    function0 = c3597Lve.A06;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 64:
                    C3597Lve c3597Lve2 = (C3597Lve) this.A00;
                    Typeface typeface3 = C3597Lve.A0L;
                    function0 = c3597Lve2.A05;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 66:
                    Handler handler = C3250Lq2.A02;
                    C3250Lq2 c3250Lq2 = (C3250Lq2) this.A00;
                    handler.postDelayed(new RunnableC6244N7x(c3250Lq2), 200L);
                    c3250Lq2.A00.A1O();
                    return Unit.INSTANCE;
                case 67:
                    FtS ftS3 = (FtS) c4470MQv;
                    C2739Lhn c2739Lhn = (C2739Lhn) A01(ftS3, this);
                    C3393LsL.A03(c2739Lhn.A00, c2739Lhn.A01, ftS3);
                    return Unit.INSTANCE;
                case 68:
                    FtS ftS4 = (FtS) c4470MQv;
                    C2740Lho c2740Lho = (C2740Lho) A01(ftS4, this);
                    C3393LsL.A03(c2740Lho.A00, c2740Lho.A01, ftS4);
                    return Unit.INSTANCE;
                case 69:
                    FtS ftS5 = (FtS) c4470MQv;
                    C2741Lhp c2741Lhp = (C2741Lhp) A01(ftS5, this);
                    C3393LsL.A03(c2741Lhp.A00, c2741Lhp.A01, ftS5);
                    return Unit.INSTANCE;
                case 70:
                    FtS ftS6 = (FtS) c4470MQv;
                    C2743Lhr c2743Lhr = (C2743Lhr) A01(ftS6, this);
                    C3393LsL.A03(c2743Lhr.A00, c2743Lhr.A01, ftS6);
                    return Unit.INSTANCE;
                case 71:
                    1R7 r18 = Fv3.A0L(c4470MQv);
                    View.OnClickListener onClickListener = ((C2610Lfh) this.A00).A00;
                    if (onClickListener != null) {
                        onClickListener.onClick(r18.A00());
                    }
                    return Unit.INSTANCE;
                case 72:
                    View.OnClickListener onClickListener2 = ((C2660LgW) this.A00).A00;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(null);
                    }
                    return Unit.INSTANCE;
                case 73:
                    C3427Lst c3427Lst = (C3427Lst) this.A00;
                    long j5 = C3427Lst.A08;
                    function0 = c3427Lst.A07;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 74:
                    C3427Lst c3427Lst2 = (C3427Lst) this.A00;
                    long j6 = C3427Lst.A08;
                    function0 = c3427Lst2.A06;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 75:
                    C5541MrY c5541MrY = (C5541MrY) this.A00;
                    FtQ ftQ2 = c5541MrY.A04;
                    if (ftQ2 != null) {
                        ftQ2.EB0(gbW.A1y, 0Rv.A00);
                    }
                    d8D.A06(c5541MrY.A05);
                    return Unit.INSTANCE;
                case 76:
                    ((LFD) this.A00).A00 = 001.A1V(c4470MQv);
                    return Unit.INSTANCE;
                case 77:
                    boolean z18 = !001.A1V(c4470MQv);
                    Function1 function3 = ((C2611Lfi) this.A00).A00;
                    Boolean boolValueOf2 = Boolean.valueOf(z18);
                    function3.invoke(boolValueOf2);
                    return boolValueOf2;
                case 78:
                    C6608NOf.A02((2Vu) this.A00, 6);
                    return Unit.INSTANCE;
                case 79:
                    1Rz r19 = (1Rz) c4470MQv;
                    Iterator it = ((List) A01(r19, this)).iterator();
                    while (it.hasNext()) {
                        r19.A00((1Jx) it.next());
                    }
                    return Unit.INSTANCE;
                case 80:
                    1Rz r20 = (1Rz) c4470MQv;
                    List list2 = (List) A01(r20, this);
                    int i9 = 0;
                    for (Object obj2 : list2) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        String str10 = (String) obj2;
                        if (i9 % 2 == 0) {
                            String strA0y = 18k.A0y(list2, i10);
                            csz.A0n(str10);
                            C2661LgX c2661LgX = new C2661LgX();
                            c2661LgX.A00 = str10;
                            c2661LgX.A01 = strA0y;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r20.A00(c2661LgX);
                        }
                        i9 = i10;
                    }
                    return Unit.INSTANCE;
                case 81:
                    function0 = ((C3341LrV) this.A00).A03;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                case 82:
                    function0 = ((C3341LrV) this.A00).A04;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 83:
                    long jA04 = 001.A04(c4470MQv);
                    C3341LrV c3341LrV = (C3341LrV) this.A00;
                    if (c3341LrV.A02.A03) {
                        iA01 = -16777216;
                    } else {
                        ValueAnimator valueAnimator = c3341LrV.A01;
                        valueAnimator.setDuration(3000L);
                        valueAnimator.setCurrentPlayTime(jA04);
                        iA01 = 4HX.A01(valueAnimator);
                    }
                    return Integer.valueOf(iA01);
                case 84:
                    return Fv3.A0t(AbstractC1602L6v.A1Z(this.A00));
                case 85:
                    C3038Lmc c3038Lmc = (C3038Lmc) this.A00;
                    InterfaceC6955Nak interfaceC6955Nak = c3038Lmc.A02;
                    List list3 = c3038Lmc.A05;
                    3mt r110 = (3mt) 19I.A0F(c3038Lmc.A03);
                    boolean zA1Q = 18m.A1Q(interfaceC6955Nak, list3);
                    ArrayList arrayListA0m = Dhh.A0m(r110, 2);
                    Iterator it2 = interfaceC6955Nak.CA7().iterator();
                    int i11 = 0;
                    int i12 = 0;
                    while (it2.hasNext()) {
                        InterfaceC6916Na7 interfaceC6916Na7AEY = ((NU8) it2.next()).AEY();
                        String strValueOf2 = String.valueOf(interfaceC6916Na7AEY.CxK());
                        String strValueOf3 = String.valueOf(interfaceC6916Na7AEY.CYJ());
                        String strValueOf4 = String.valueOf(interfaceC6916Na7AEY.getValue());
                        Iterator it3 = list3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                RcF rcF = (RcF) next;
                                if (!strValueOf2.equals(rcF.A04) || !strValueOf3.equals(rcF.A06)) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        RcF rcF2 = (RcF) next;
                        if (rcF2 == null) {
                            i12++;
                        } else {
                            long jA00 = rcF2.A00();
                            int i13 = (int) ((jA00 >>> 48) & 63);
                            if (i13 == 0) {
                                strA06 = r110.A06(jA00);
                                csz.A0a(strA06);
                            } else if (i13 == zA1Q) {
                                strA06 = String.valueOf(r110.A08(jA00));
                            } else if (i13 == 2) {
                                strA06 = String.valueOf(r110.A04(jA00));
                            } else if (i13 == 3 || i13 != 4) {
                                strA06 = r110.A06(jA00);
                                csz.A0a(strA06);
                            } else {
                                strA06 = String.valueOf(r110.A02(jA00));
                            }
                            if (strA06.equals(strValueOf4)) {
                                i11++;
                            } else {
                                C2414Lbb c2414Lbb = new C2414Lbb();
                                c2414Lbb.A00 = rcF2;
                                c2414Lbb.A01 = strValueOf4;
                                c2414Lbb.A03 = strValueOf2;
                                c2414Lbb.A02 = strValueOf3;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0m.add(c2414Lbb);
                            }
                        }
                    }
                    ArrayList arrayListA0z3 = 001.A0z();
                    Iterator it4 = interfaceC6955Nak.CmW().iterator();
                    while (it4.hasNext()) {
                        InterfaceC6917Na8 interfaceC6917Na8AEZ = ((NU9) it4.next()).AEZ();
                        String strValueOf5 = String.valueOf(interfaceC6917Na8AEZ.DO5());
                        String strValueOf6 = String.valueOf(interfaceC6917Na8AEZ.Bf8());
                        String strValueOf7 = String.valueOf(interfaceC6917Na8AEZ.BKE());
                        C2395LbI c2395LbI = new C2395LbI();
                        c2395LbI.A02 = strValueOf5;
                        c2395LbI.A01 = strValueOf6;
                        c2395LbI.A00 = strValueOf7;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z3.add(c2395LbI);
                    }
                    C2413Lba c2413Lba = new C2413Lba();
                    c2413Lba.A00 = i11;
                    c2413Lba.A02 = arrayListA0m;
                    c2413Lba.A03 = arrayListA0z3;
                    c2413Lba.A01 = i12;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (arrayListA0m.isEmpty() && c2413Lba.A03.isEmpty() && c3038Lmc.A04.isEmpty()) {
                        Context context = c3038Lmc.A00;
                        csz.A0q(context, 0);
                        Context applicationContext = context.getApplicationContext();
                        csz.A0p(applicationContext);
                        new 05q(applicationContext).A00.areNotificationsEnabled();
                        Toast.makeText(applicationContext, "All settings already match", 0).show();
                    } else {
                        StringBuilder sbA0q = 001.A0q();
                        List<C2414Lbb> list4 = c2413Lba.A02;
                        if (!list4.isEmpty()) {
                            sbA0q.append("MobileConfig overrides:");
                            for (C2414Lbb c2414Lbb2 : list4) {
                                sbA0q.append("\n");
                                sbA0q.append(StringFormatUtil.formatStrLocaleSafe("MC: %s.%s → %s", c2414Lbb2.A03, c2414Lbb2.A02, c2414Lbb2.A01));
                            }
                        }
                        List<C2395LbI> list5 = c2413Lba.A03;
                        if (!list5.isEmpty()) {
                            if (sbA0q.length() > 0) {
                                sbA0q.append("\n\n");
                            }
                            sbA0q.append("Quick Experiment overrides:");
                            for (C2395LbI c2395LbI2 : list5) {
                                sbA0q.append("\n");
                                sbA0q.append(StringFormatUtil.formatStrLocaleSafe("QE: %s → %s/%s", c2395LbI2.A02, c2395LbI2.A01, c2395LbI2.A00));
                            }
                        }
                        int i14 = c2413Lba.A01;
                        if (i14 > 0) {
                            sbA0q.append(StringFormatUtil.formatStrLocaleSafe("\n\nSkipped: %d unknown MC(s)", Integer.valueOf(i14)));
                        }
                        if (!list5.isEmpty()) {
                            sbA0q.append("\n\nNote: QE overrides are async (server-side).");
                        }
                        String string = sbA0q.toString();
                        Sq5 sq5 = new Sq5(c3038Lmc.A00);
                        sq5.A0c("Override All Settings?");
                        sq5.A0b(string);
                        sq5.A0X(new DialogInterfaceOnClickListenerC5366MnC(c3038Lmc, c2413Lba, 0), "Override");
                        sq5.A0S(DialogInterfaceOnClickListenerC5373MnJ.A00, R.string.cancel);
                        sq5.A0d(zA1Q);
                        sq5.A0E();
                    }
                    return Unit.INSTANCE;
                case 86:
                    r1 = (5nA) this.A00;
                    c4470MQv = new 1R7();
                    r1.A00(c4470MQv);
                    return Unit.INSTANCE;
                case 87:
                    r1 = (5nA) A01(c4470MQv, this);
                    r1.A00(c4470MQv);
                    return Unit.INSTANCE;
                case 88:
                    1R7 r21 = Fv3.A0L(c4470MQv);
                    FDSListCell fDSListCell = (FDSListCell) this.A00;
                    Function1 function4 = fDSListCell.A0I;
                    boolean z19 = !fDSListCell.A0B.booleanValue();
                    View viewA00 = r21.A00();
                    MK1 mk1 = new MK1();
                    mk1.A01 = z19;
                    mk1.A00 = viewA00;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function4.invoke(mk1);
                    return Unit.INSTANCE;
                case 90:
                    function0 = ((LHS) this.A00).A02.A02;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 92:
                    r1 = ((LGX) A01(c4470MQv, this)).A00;
                    if (r1 != null) {
                        r1.A00(c4470MQv);
                    }
                    return Unit.INSTANCE;
                case 93:
                    4MF r22 = (4MF) c4470MQv;
                    return r22.A0A((5LO) A01(r22, this));
                case 94:
                    4MF r23 = (4MF) c4470MQv;
                    return Fv7.A0w(r23.A03((5vf) A01(r23, this)));
                case 95:
                    4MF r24 = (4MF) c4470MQv;
                    return AbstractC1603L6w.A0W(r24, (69D) A01(r24, this));
                case 96:
                    ((Uut) this.A00).A05();
                    return Unit.INSTANCE;
                case 97:
                    LHU lhu = (LHU) A01(c4470MQv, this);
                    AtomicInteger atomicInteger = LHU.A09;
                    return Integer.valueOf(lhu.A07.indexOf(c4470MQv));
                case 98:
                    ((C5619Msp) ((NQP) this.A00)).A00.A00();
                    return Unit.INSTANCE;
                case 99:
                    ((C5618Mso) ((NQO) this.A00)).A00.A00();
                    return Unit.INSTANCE;
                case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                    NQO nqo = (NQO) this.A00;
                    if (nqo != null) {
                        ((C5618Mso) nqo).A00.A00();
                    }
                    return Unit.INSTANCE;
                case 101:
                    1RE r25 = (1RE) c4470MQv;
                    csz.A0q(r25, 0);
                    r25.A02(new fe9(0), new Object[]{Unit.INSTANCE});
                    C3689Lx9 c3689Lx9 = (C3689Lx9) this.A00;
                    L7H.A03(r25, c3689Lx9, new Object[]{Float.valueOf(c3689Lx9.A00)}, 4);
                    r25.A02(new cz8(c3689Lx9, 5), new Object[]{c3689Lx9.A02, c3689Lx9.A01, Boolean.valueOf(c3689Lx9.A05), Boolean.valueOf(c3689Lx9.A06)});
                    return Unit.INSTANCE;
                case 102:
                    Fv3.A1Y(A01(c4470MQv, this), c4470MQv);
                    return Unit.INSTANCE;
                case 103:
                    ((2Vu) this.A00).A02(EnumC4091MBl.COMPLETED);
                    return Unit.INSTANCE;
                case 104:
                    csz.A0q(c4470MQv, 0);
                    LH4 lh4 = (LH4) this.A00;
                    String str11 = lh4.A01;
                    5Hc r26 = lh4.A00;
                    1js r111 = 1js.A2C;
                    C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false);
                    Float fValueOf = Float.valueOf(2.0f);
                    MXY mxy = new MXY();
                    mxy.A00 = null;
                    mxy.A01 = fValueOf;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return new FDSText(r111, null, r26, mxy, MBF.ON_SURFACE, c2496Ld7, str11);
                case 105:
                    r1 = ((LHF) A01(c4470MQv, this)).A04;
                    r1.A00(c4470MQv);
                    return Unit.INSTANCE;
                case 106:
                    r1 = ((LHF) A01(c4470MQv, this)).A05;
                    if (r1 != null) {
                        r1.A00(c4470MQv);
                    }
                    return Unit.INSTANCE;
                case 107:
                    String strA0u = ANR.A0u(c4470MQv);
                    MWX mwx = new MWX();
                    mwx.A00 = strA0u;
                    ((5nA) this.A00).A00(mwx);
                    return Unit.INSTANCE;
                case 108:
                    r1 = 61V.A05(1K0.A03, (2Ae) A01(c4470MQv, this), C3816LzD.class, "FDSMultiSelectPatternSection", (Object[]) null, 1760039696);
                    r1.A00(c4470MQv);
                    return Unit.INSTANCE;
                case 109:
                    r1 = ((C2988Llo) this.A00).A02.A00;
                    if (r1 != null) {
                        c4470MQv = new C4470MQv();
                        r1.A00(c4470MQv);
                    }
                    return Unit.INSTANCE;
                case 110:
                    C5115MhF c5115MhF = (C5115MhF) c4470MQv;
                    ANT.A1A(c5115MhF);
                    AbstractC1820LGm abstractC1820LGm = (AbstractC1820LGm) this.A00;
                    CharSequence charSequence = abstractC1820LGm.A0B;
                    if (charSequence != null) {
                        c5115MhF.A03().A0D(new 0Ia(32, charSequence));
                    }
                    CharSequence charSequence2 = abstractC1820LGm.A0C;
                    if (charSequence2 != null) {
                        Fv7.A1A(c5115MhF.A03(), charSequence2);
                    }
                    int i15 = 0;
                    for (Object obj3 : abstractC1820LGm.A0E) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        c5115MhF.A03().A0D(new 0Ia(i15 + 268435456, (CharSequence) ((02y) obj3).first));
                        i15 = i16;
                    }
                    return Unit.INSTANCE;
                case 111:
                    MZN mzn = (MZN) c4470MQv;
                    csz.A0q(mzn, 0);
                    5nA r27 = ((AbstractC1820LGm) this.A00).A07;
                    zA00 = true;
                    if (r27 != null) {
                        r27.A00(new Object[]{mzn}[0]);
                    }
                    if (18k.A1Y(AbstractC1603L6w.A0S(), 72340658152807052L)) {
                        AbstractC5180MiP.A02(mzn.A00(), MDZ.LONG_PRESS);
                    }
                    return Boolean.valueOf(zA00);
                case 112:
                    Uqe uqe = (Uqe) c4470MQv;
                    02y r28 = (02y) QJb.A13(((AbstractC1820LGm) A01(uqe, this)).A0E, uqe.A00 - 268435456);
                    if (r28 == null || (function2 = (Function0) r28.second) == null) {
                        zA00 = Uqe.A00(uqe);
                    } else {
                        function2.invoke();
                        zA00 = true;
                    }
                    return Boolean.valueOf(zA00);
                case 113:
                    MZN mzn2 = (MZN) c4470MQv;
                    csz.A0q(mzn2, 0);
                    zA00 = true;
                    ((5nA) this.A00).A00(new Object[]{mzn2}[0]);
                    if (18k.A1Y(AbstractC1602L6v.A0h(), 72340658152807052L)) {
                        AbstractC5180MiP.A02(mzn2.A00(), MDZ.LONG_PRESS);
                    }
                    if (18k.A1Y(AbstractC1602L6v.A0h(), 72339837814313211L)) {
                        1Cs.A02(131084);
                        FbUserSession fbUserSessionA0F = 4HX.A0F();
                        0K2 r29 = 1Nf.A00(fbUserSessionA0F).A5Z("fds_pressed_state_long_click");
                        if (r29.isSampled()) {
                            String strA0B = ((2HS) 4HW.A0u(fbUserSessionA0F, 1, 65621)).A0B((ZonePolicy) null);
                            if (strA0B == null) {
                                strA0B = "";
                            }
                            String strA03 = ((2JD) 195.A02(16679)).A03();
                            long jA01 = AbstractC4473MQy.A00();
                            r29.A9w("nav_chain", strA0B);
                            r29.A9w(000.A00(170), strA03);
                            r29.A8Y(000.A00(11), Long.valueOf(jA01));
                            r29.EAs();
                        }
                    }
                    return Boolean.valueOf(zA00);
                case 114:
                    C5115MhF c5115MhF2 = (C5115MhF) c4470MQv;
                    ANT.A1A(c5115MhF2);
                    AbstractC1820LGm abstractC1820LGm2 = (AbstractC1820LGm) this.A00;
                    CharSequence charSequence3 = abstractC1820LGm2.A0B;
                    if (charSequence3 != null) {
                        c5115MhF2.A03().A0D(new 0Ia(32, charSequence3));
                    }
                    CharSequence charSequence4 = abstractC1820LGm2.A0C;
                    if (charSequence4 != null) {
                        Fv7.A1A(c5115MhF2.A03(), charSequence4);
                    }
                    int i17 = 0;
                    for (Object obj4 : abstractC1820LGm2.A0E) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        c5115MhF2.A03().A0D(new 0Ia(i17 + 268435456, (CharSequence) ((02y) obj4).first));
                        i17 = i18;
                    }
                    return Unit.INSTANCE;
                case 115:
                    C5115MhF c5115MhF3 = (C5115MhF) c4470MQv;
                    C5115MhF.A00(c5115MhF3);
                    Object parent = c5115MhF3.A01().getParent();
                    csz.A0t(parent, 18j.A00(2));
                    View view = (View) parent;
                    if (((LHW) this.A00).A01 == null) {
                        c5115MhF3.A03().A02.setLabeledBy(view.findViewWithTag("search_icon"));
                    }
                    return Unit.INSTANCE;
                case 116:
                    return Integer.valueOf(((List) A01(c4470MQv, this)).indexOf(c4470MQv));
                case 117:
                    1R7 r30 = Fv3.A0L(c4470MQv);
                    5nA r31 = (5nA) this.A00;
                    if (r31 != null) {
                        MXN mxn = new MXN();
                        mxn.A00 = r30.A00();
                        mxn.A01 = true;
                        r31.A00(mxn);
                    }
                    return Unit.INSTANCE;
                case 118:
                    FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity2 = (FBGamingDMAOptoutSheetActivity) this.A00;
                    if (fBGamingDMAOptoutSheetActivity2.A00 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    String strA01 = MobileConfigUnsafeContext.A01(1B2.A09(), 36873776047849713L);
                    fBGamingDMAOptoutSheetActivity = fBGamingDMAOptoutSheetActivity2;
                    if (strA01 != null) {
                        fBGamingDMAOptoutSheetActivity = fBGamingDMAOptoutSheetActivity2;
                        if (strA01.length() != 0) {
                            intent = new Intent("android.intent.action.VIEW", 09E.A04(strA01));
                            r2 = 4HX.A0T().A02();
                            r6 = fBGamingDMAOptoutSheetActivity2;
                            r2.A0A((Context) r6, intent);
                            ((FbFragmentActivity) this.A00).finish();
                        }
                        return Unit.INSTANCE;
                    }
                    fBGamingDMAOptoutSheetActivity.finish();
                    return Unit.INSTANCE;
                case 119:
                    FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity3 = (FBGamingDMAOptoutSheetActivity) this.A00;
                    if (fBGamingDMAOptoutSheetActivity3.A00 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    String strA02 = MobileConfigUnsafeContext.A01(1B2.A09(), 36879449652069379L);
                    fBGamingDMAOptoutSheetActivity = fBGamingDMAOptoutSheetActivity3;
                    if (strA02 != null) {
                        fBGamingDMAOptoutSheetActivity = fBGamingDMAOptoutSheetActivity3;
                        if (strA02.length() != 0) {
                            intent = new Intent("android.intent.action.VIEW", 09E.A04(strA02));
                            r2 = 4HX.A0T().A06().A0L("FACEBOOK_GAMING_DMA");
                            r6 = fBGamingDMAOptoutSheetActivity3;
                            r2.A0A((Context) r6, intent);
                            ((FbFragmentActivity) this.A00).finish();
                        }
                        return Unit.INSTANCE;
                    }
                    fBGamingDMAOptoutSheetActivity.finish();
                    return Unit.INSTANCE;
                case 120:
                    MWU mwu = (MWU) this.A00;
                    FDSBottomSheet fDSBottomSheet = mwu.A00;
                    if (fDSBottomSheet != null) {
                        fDSBottomSheet.A02();
                    }
                    mwu.A00 = null;
                    return Unit.INSTANCE;
                case 121:
                    ((MWU) this.A00).A00 = null;
                    return Unit.INSTANCE;
                case 122:
                    LHp.A03((LHp) this.A00);
                    return Unit.INSTANCE;
                case 123:
                    3hQ r32 = (3hQ) c4470MQv;
                    function1 = (Function1) A01(r32, this);
                    objValueOf = r32.A01;
                    if (objValueOf == null) {
                        throw 001.A0O("ErrorEvent must have an exception");
                    }
                    function1.invoke(objValueOf);
                    return Unit.INSTANCE;
                case 124:
                    1RE r33 = AbstractC1601L6u.A0j(c4470MQv);
                    C3687Lx7 c3687Lx7 = (C3687Lx7) this.A00;
                    r33.A00(Integer.valueOf(c3687Lx7.A01), AbstractC1600L6t.A0u(), NKR.A00);
                    r33.A00(Float.valueOf(c3687Lx7.A00), ANR.A0i(), NKS.A00);
                    L7H.A03(r33, c3687Lx7, new Object[]{Boolean.valueOf(c3687Lx7.A05), Boolean.valueOf(c3687Lx7.A06), Boolean.valueOf(c3687Lx7.A03), Boolean.valueOf(c3687Lx7.A04)}, 5);
                    return Unit.INSTANCE;
                case 125:
                    csz.A0n(c4470MQv);
                    return Unit.INSTANCE;
                case 126:
                    r1 = ((C3553Luw) A01(c4470MQv, this)).A01;
                    if (r1 != null) {
                        r1.A00(c4470MQv);
                    }
                    return Unit.INSTANCE;
                case 127:
                    RecyclerView recyclerView = (RecyclerView) c4470MQv;
                    if (recyclerView != null) {
                        ((WF7) this.A00).A05(recyclerView);
                    }
                    return Unit.INSTANCE;
                case 128:
                    C2989Llp c2989Llp = (C2989Llp) this.A00;
                    c2989Llp.A03.invoke(c2989Llp.A00);
                    return Unit.INSTANCE;
                case 129:
                    if (obj != null) {
                        function1 = (Function1) this.A00;
                        z14 = false;
                        objValueOf = Boolean.valueOf(z14);
                        function1.invoke(objValueOf);
                    }
                    return Unit.INSTANCE;
                case 130:
                    C3447LtD c3447LtD = (C3447LtD) this.A00;
                    L7W l7w = C3447LtD.A0B;
                    function0 = c3447LtD.A09;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 131:
                    Fv3.A1W(this.A00);
                    return Unit.INSTANCE;
                case 132:
                    String strA04 = 18j.A00(2221);
                    LruCache lruCache = 09E.A00;
                    Uri uri = Uri.parse(strA04);
                    csz.A0a(uri);
                    Dhh.A0V().A0A(Fv3.A06(this.A00), 4HW.A0F(uri));
                    return Unit.INSTANCE;
                case 133:
                case 134:
                    C3451LtH c3451LtH = (C3451LtH) this.A00;
                    ((H8j) 18k.A0n(c3451LtH.A02)).A01(7HZ.A05, c3451LtH.A01);
                    return Unit.INSTANCE;
                case 135:
                    C3618Lvz c3618Lvz = (C3618Lvz) this.A00;
                    MQP mqp = c3618Lvz.A08;
                    long j7 = c3618Lvz.A00;
                    String str12 = c3618Lvz.A0H;
                    String str13 = c3618Lvz.A0D;
                    int i19 = c3618Lvz.A01;
                    MH9 mh9 = c3618Lvz.A06;
                    JGj jGjA0D = AbstractC1603L6w.A0D(c3618Lvz.A0B);
                    String str14 = c3618Lvz.A0E;
                    C3822LzK c3822LzK = (C3822LzK) mqp;
                    c3822LzK.A0B.getValue();
                    FbUserSession fbUserSession2 = c3822LzK.A02;
                    AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c3822LzK.A05;
                    if (aiBotPickerEntryPointResolver != null) {
                        r5 = aiBotPickerEntryPointResolver.A00;
                        if (r5 == null) {
                            r5 = aiBotPickerEntryPointResolver.A01;
                        }
                    } else {
                        r5 = null;
                    }
                    C5334Mme.A01(jGjA0D, r5, mh9, fbUserSession2, str12, str13, str14, i19, j7);
                    return Unit.INSTANCE;
                case 136:
                    1RE r34 = AbstractC1601L6u.A0j(c4470MQv);
                    r34.A01 = true;
                    C3641LwN c3641LwN = (C3641LwN) this.A00;
                    L7H.A03(r34, c3641LwN, new Object[]{c3641LwN.A01, c3641LwN.A02}, 6);
                    return Unit.INSTANCE;
                case 137:
                    1RE r35 = AbstractC1601L6u.A0j(c4470MQv);
                    C3649LwV c3649LwV = (C3649LwV) this.A00;
                    L7H.A03(r35, c3649LwV, new Object[]{c3649LwV.A02, c3649LwV.A03}, 7);
                    return Unit.INSTANCE;
                case 138:
                    1RE r36 = AbstractC1601L6u.A0j(c4470MQv);
                    r36.A01 = true;
                    C3642LwO c3642LwO = (C3642LwO) this.A00;
                    L7H.A03(r36, c3642LwO, new Object[]{c3642LwO.A01, c3642LwO.A02}, 8);
                    return Unit.INSTANCE;
                case 139:
                    function0 = ((C3142LoI) this.A00).A09;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 140:
                    return ((C3142LoI) this.A00).A07;
                case 141:
                    function0 = ((C3343LrX) this.A00).A03;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 142:
                    function0 = ((C3150LoQ) this.A00).A09;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 143:
                    function0 = ((C3150LoQ) this.A00).A0B;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 144:
                    function0 = ((C3150LoQ) this.A00).A0A;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 145:
                    1xS r37 = (1xS) c4470MQv;
                    csz.A0n(r37);
                    return 18n.A0Y("_", AbstractC1601L6u.A13(((AbstractC4281MJe) r37.A01).A00.hashCode()), r37.A00 == ((C2511LdM) this.A00).A04.size() - 1);
                case 146:
                    MOY moy = (MOY) c4470MQv;
                    csz.A0q(moy, 0);
                    C2991Llr c2991Llr = (C2991Llr) this.A00;
                    AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = c2991Llr.A01;
                    int i20 = moy.A00;
                    int i21 = moy.A01;
                    int i22 = moy.A02;
                    AbstractC4281MJe abstractC4281MJe = (AbstractC4281MJe) QJb.A13(((C2511LdM) aiBotImmersivePreviewTabViewModel.A0C.getValue()).A04, i20);
                    C2495Ld6 c2495Ld6 = (abstractC4281MJe == null || !(abstractC4281MJe instanceof C3826LzO)) ? null : ((C3826LzO) abstractC4281MJe).A00;
                    C5313MmG c5313MmGA00 = AiBotImmersivePreviewTabViewModel.A00(aiBotImmersivePreviewTabViewModel);
                    7HZ r38 = aiBotImmersivePreviewTabViewModel.A01;
                    C2495Ld6 c2495Ld6A06 = aiBotImmersivePreviewTabViewModel.A06();
                    String str15 = c2495Ld6A06 != null ? c2495Ld6A06.A0I : null;
                    String str16 = c2495Ld6 != null ? c2495Ld6.A0I : null;
                    C2495Ld6 c2495Ld6A07 = aiBotImmersivePreviewTabViewModel.A06();
                    String str17 = c2495Ld6A07 != null ? c2495Ld6A07.A0D : null;
                    String str18 = c2495Ld6 != null ? c2495Ld6.A0D : null;
                    int i23 = ((C2511LdM) aiBotImmersivePreviewTabViewModel.A0D.getValue()).A00;
                    Integer numValueOf2 = Integer.valueOf(i20);
                    String str19 = aiBotImmersivePreviewTabViewModel.A07.A05;
                    Integer numValueOf3 = Integer.valueOf(i21);
                    Integer numValueOf4 = Integer.valueOf(i22);
                    boolean zA05 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel);
                    C2495Ld6 c2495Ld6A08 = aiBotImmersivePreviewTabViewModel.A06();
                    if (c2495Ld6A08 != null) {
                        z9 = c2495Ld6A08.A0e;
                    }
                    C2495Ld6 c2495Ld6A09 = aiBotImmersivePreviewTabViewModel.A06();
                    if (c2495Ld6A09 != null) {
                        z10 = c2495Ld6A09.A00();
                    }
                    C5313MmG.A05(r38, c5313MmGA00, null, "preview_screen_ai_swiped", str19, C5313MmG.A03(zA05, z9, z10), 4NS.A0M(new 02y[]{02y.A00("source_agent_index", String.valueOf(i23)), 02y.A00("destination_agent_index", 4HW.A13(numValueOf2)), 02y.A00("source_persona_id", str15), 02y.A00("destination_persona_id", str16), 02y.A00("source_activity_id", str17), 02y.A00("destination_activity_id", str18), 02y.A00("x_offset", 4HW.A13(numValueOf3)), 02y.A00("y_offset", 4HW.A13(numValueOf4))}));
                    if (c2495Ld6 != null) {
                        ThreadKey threadKey2 = c2495Ld6.A0B;
                        boolean zA1C = threadKey2.A1C();
                        Mm9 mm9 = (Mm9) 19I.A0F(aiBotImmersivePreviewTabViewModel.A05);
                        if (zA1C) {
                            strValueOf = c2495Ld6.A0D;
                            i5 = 283782661;
                            if (AbstractC1602L6v.A0n(mm9.A02).isMarkerOn(283782661, false)) {
                                str7 = "end_scroll_ai_activity_id";
                                AbstractC1602L6v.A0n(mm9.A02).markerAnnotate(i5, str7, strValueOf);
                                if (AbstractC1602L6v.A0n(mm9.A02).isMarkerOn(i5, false)) {
                                    if (csz.areEqual(mm9.A03, strValueOf)) {
                                        num4 = 0Rv.A0C;
                                    } else {
                                        num4 = 0Rv.A00;
                                    }
                                    Mm9.A02(mm9, num4, i5);
                                }
                            }
                        } else {
                            strValueOf = String.valueOf(threadKey2.A02);
                            i5 = 283782661;
                            if (AbstractC1602L6v.A0n(mm9.A02).isMarkerOn(283782661, false)) {
                                str7 = "end_scroll_ai_bot_id";
                                AbstractC1602L6v.A0n(mm9.A02).markerAnnotate(i5, str7, strValueOf);
                                if (AbstractC1602L6v.A0n(mm9.A02).isMarkerOn(i5, false)) {
                                    if (csz.areEqual(mm9.A03, strValueOf)) {
                                        num4 = 0Rv.A00;
                                    } else {
                                        num4 = 0Rv.A0C;
                                    }
                                    Mm9.A02(mm9, num4, i5);
                                }
                            }
                        }
                    }
                    Yoq yoq = aiBotImmersivePreviewTabViewModel.A0C;
                    do {
                        value2 = yoq.getValue();
                        C2511LdM c2511LdM = (C2511LdM) value2;
                        nqu = c2511LdM.A02;
                        yod2 = c2511LdM.A04;
                        z11 = c2511LdM.A05;
                        str5 = c2511LdM.A03;
                        i4 = c2511LdM.A01;
                        z12 = c2511LdM.A06;
                        csz.A0q(nqu, 0);
                        csz.A0o(yod2);
                    } while (!yoq.AYl(value2, new C2511LdM(nqu, str5, yod2, i20, i4, z11, z12)));
                    aiBotImmersivePreviewTabViewModel.A0E = false;
                    C2511LdM c2511LdM2 = (C2511LdM) yoq.getValue();
                    if (i20 >= c2511LdM2.A04.size() - c2511LdM2.A01 && (str6 = c2511LdM2.A03) != null && str6.length() != 0) {
                        NQU nqu2 = c2511LdM2.A02;
                        if (!(nqu2 instanceof C5755Mv1)) {
                            z13 = nqu2 instanceof C5756Mv2;
                        }
                        if (!z13) {
                            1G9.A07(NIB.A02(aiBotImmersivePreviewTabViewModel, null, 19), ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModel));
                        }
                    }
                    function0 = c2991Llr.A05;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 147:
                    function0 = ((C3413Lsf) this.A00).A07;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 148:
                    function0 = ((C3413Lsf) this.A00).A05;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 149:
                    function0 = ((C3413Lsf) this.A00).A03;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 150:
                    5aO r39 = (5aO) c4470MQv;
                    csz.A0q(r39, 0);
                    C3413Lsf c3413Lsf = (C3413Lsf) this.A00;
                    20X r112 = 1Rt.A02;
                    ArrayList arrayListA0z4 = 001.A0z();
                    long jA0E = 2J6.A0E();
                    1S9 r40 = 1S9.A06(jA0E);
                    1S9 r41 = Fv5.A0m();
                    long jA09 = 2J6.A09();
                    1Rt r210 = 2H1.A0s(r112, r40, r41, 1S9.A06(jA09));
                    ArrayList arrayListA0z5 = 001.A0z();
                    Integer num5 = 0Rv.A01;
                    String strA0I = 2ZT.A0I(r39, 2132037715);
                    Integer num6 = 0Rv.A0C;
                    C5078Mgb c5078MgbA00 = C5078Mgb.A00(strA0I, null, num6);
                    1js r42 = 1js.A2C;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    MBF mbf = MBF.ON_SURFACE;
                    Integer num7 = 0Rv.A00;
                    arrayListA0z5.add(new LHX(alignment, r42, null, null, null, null, c5078MgbA00, null, mbf, null, null, null, num5, num7, false, true));
                    arrayListA0z4.add(new 2IP(r210, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                    C5078Mgb c5078MgbA01 = C5078Mgb.A00(2ZT.A0I(r39, 2132037714), null, num7);
                    int iOrdinal = c3413Lsf.A01.ordinal();
                    if (iOrdinal == 0) {
                        i = 2132037712;
                    } else if (iOrdinal == 2) {
                        i = 2132037711;
                    } else if (iOrdinal == 1) {
                        i = 2132037713;
                    } else {
                        if (iOrdinal != 3) {
                            throw 18k.A1A();
                        }
                        i = 2132037710;
                    }
                    C2454LcL c2454LcL = new C2454LcL(2ZT.A0I(r39, i), num5);
                    ady adyVar = ady.A5t;
                    MCd mCd = MCd.A02;
                    EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
                    C5594MsQ c5594MsQ = new C5594MsQ();
                    c5594MsQ.A00 = adyVar;
                    c5594MsQ.A02 = mCd;
                    c5594MsQ.A01 = enumC4250MHz;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C6610NOh c6610NOhA03 = A03(c3413Lsf, 147);
                    EnumC4107MCb enumC4107MCb = EnumC4107MCb.A02;
                    1js r211 = 1js.A2N;
                    CallerContext callerContext = CallerContext.A08;
                    arrayListA0z4.add(new FDSListCell(callerContext, null, enumC4107MCb, null, c5594MsQ, r211, null, null, c5078MgbA01, c2454LcL, null, null, num5, num7, num7, num7, num7, c6610NOhA03, null, true));
                    MigColorScheme migColorScheme = c3413Lsf.A00;
                    Fv4.A1J((1Rt) null, migColorScheme, arrayListA0z4, 0);
                    C5078Mgb c5078MgbA02 = C5078Mgb.A00(2ZT.A0I(r39, 2132037707), null, num7);
                    C5594MsQ c5594MsQ2 = new C5594MsQ();
                    c5594MsQ2.A00 = adyVar;
                    c5594MsQ2.A02 = mCd;
                    c5594MsQ2.A01 = enumC4250MHz;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z4.add(new FDSListCell(callerContext, null, enumC4107MCb, null, c5594MsQ2, r211, null, null, c5078MgbA02, null, null, null, num5, num7, num7, num7, num7, A03(c3413Lsf, 148), null, true));
                    Fv4.A1J((1Rt) null, migColorScheme, arrayListA0z4, 0);
                    C5078Mgb c5078MgbA03 = C5078Mgb.A00(2ZT.A0I(r39, 2132037704), null, num7);
                    C5594MsQ c5594MsQ3 = new C5594MsQ();
                    c5594MsQ3.A00 = adyVar;
                    c5594MsQ3.A02 = mCd;
                    c5594MsQ3.A01 = enumC4250MHz;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    1Rt r113 = Fv6.A0h(r112, AbstractC1601L6u.A0i(new FDSListCell(callerContext, null, enumC4107MCb, null, c5594MsQ3, r211, null, null, c5078MgbA03, null, null, null, num5, num7, num7, num7, num7, A03(c3413Lsf, 149), null, true), arrayListA0z4, jA0E), Fv5.A0o(), jA09);
                    ArrayList arrayListA0z6 = 001.A0z();
                    arrayListA0z6.add(new LHX(Layout.Alignment.ALIGN_NORMAL, r42, null, null, null, null, C5078Mgb.A00(2ZT.A0I(r39, 2132039522), null, num6), null, mbf, null, null, null, num5, num7, false, true));
                    arrayListA0z4.add(new 2IP(r113, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                    arrayListA0z4.add(C3413Lsf.A03(null, 2ZT.A0I(r39, 2132037705), C1629L7w.A03(c3413Lsf, 1)));
                    Fv4.A1J((1Rt) null, migColorScheme, arrayListA0z4, 0);
                    arrayListA0z4.add(C3413Lsf.A03(null, 2ZT.A0I(r39, 2132039527), C1629L7w.A03(c3413Lsf, 2)));
                    Fv4.A1J((1Rt) null, migColorScheme, arrayListA0z4, 0);
                    arrayListA0z4.add(C3413Lsf.A03(1js.A18, 2ZT.A0I(r39, 2132037693), C1629L7w.A03(c3413Lsf, 3)));
                    return new 2IP(r112, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
                case 152:
                    java.util.Map map = (java.util.Map) c4470MQv;
                    J3m j3m = (J3m) A01(map, this);
                    C5277Ml4 c5277Ml4 = (C5277Ml4) j3m.A08.getValue();
                    FbUserSession fbUserSessionA01 = J3m.A01(j3m);
                    String str20 = J3m.A02(j3m).A04;
                    csz.A0n(fbUserSessionA01);
                    csz.A0o(str20);
                    C5277Ml4.A00(EnumC4244MHt.A0t, fbUserSessionA01, c5277Ml4, str20, null);
                    Hvb hvbA02 = J3m.A02(j3m);
                    Object obj5 = map.get("saved_custom_privacy_type");
                    if (!(obj5 instanceof String)) {
                        obj5 = null;
                    }
                    if (!"MEMU_SPECIFIC_FRIENDS".equals(obj5) && !"SPECIFIC_FRIENDS".equals(obj5)) {
                        Object obj6 = map.get("type");
                        if ((obj6 instanceof String) && (str4 = (String) obj6) != null) {
                            int iHashCode = str4.hashCode();
                            if (iHashCode != -1313660149) {
                                if (iHashCode != -600094315) {
                                    if (iHashCode == 281977195 && str4.equals("everyone")) {
                                        enumC4147MDq = EnumC4147MDq.A02;
                                    }
                                } else if (str4.equals("friends")) {
                                    enumC4147MDq = EnumC4147MDq.A03;
                                }
                            } else if (str4.equals("only_me")) {
                                enumC4147MDq = EnumC4147MDq.A04;
                            }
                            return Unit.INSTANCE;
                        }
                        0sS.A0F("MemuSettingFragmentViewModel", "Could not parse permission from privacy payload, fetching from server");
                        hvbA02.A03();
                        return Unit.INSTANCE;
                    }
                    enumC4147MDq = EnumC4147MDq.A05;
                    Yoq yoq2 = hvbA02.A08;
                    do {
                        value = yoq2.getValue();
                        IqR iqR = (IqR) value;
                        z4 = iqR.A04;
                        z5 = iqR.A05;
                        str3 = iqR.A01;
                        yod = iqR.A02;
                        z6 = iqR.A07;
                        z7 = iqR.A03;
                        z8 = iqR.A06;
                        csz.A0g(yod);
                    } while (!yoq2.AYl(value, new IqR(enumC4147MDq, str3, yod, z4, z5, z6, z7, z8)));
                    return Unit.INSTANCE;
                case 153:
                    csz.A0q(c4470MQv, 0);
                    1Rt r43 = null;
                    return new C3688Lx8(r43, new C5158Mhx(((C3151LoR) this.A00).A01, null, null, null, false, false, true, false, false, false), r43, r43, r43, r43, 125);
                case 154:
                    function0 = ((C3151LoR) this.A00).A09;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 155:
                    function0 = ((C3151LoR) this.A00).A0A;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 156:
                    function0 = ((C3151LoR) this.A00).A07;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 157:
                    function0 = ((C3151LoR) this.A00).A08;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 158:
                    function0 = ((C2844LjU) this.A00).A03;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 159:
                    function0 = ((C2844LjU) this.A00).A02;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 160:
                    function0 = ((C3143LoJ) this.A00).A09;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 161:
                    function0 = ((C3143LoJ) this.A00).A08;
                    function0.invoke();
                    return Unit.INSTANCE;
                case 162:
                    Object obj7 = ((04J) c4470MQv).value;
                    if (obj7 instanceof 04K) {
                        obj7 = null;
                    }
                    C5212Mjo c5212Mjo = (C5212Mjo) obj7;
                    if (c5212Mjo != null) {
                        C5985Mym c5985Mym = (C5985Mym) this.A00;
                        MJK mjk = c5212Mjo.A00;
                        if (mjk instanceof C4040M9l) {
                            int i24 = C5985Mym.A0l;
                            5zE r44 = AbstractC1602L6v.A0r(c5985Mym);
                            FbUserSession fbUserSession3 = c5985Mym.A06;
                            ThreadKey threadKey3 = c5985Mym.A0L;
                            C2491Lcz c2491Lcz2 = c5985Mym.A0J;
                            7HZ r45 = C2491Lcz.A00(c2491Lcz2);
                            int i25 = !c2491Lcz2.A0B ? 1 : 0;
                            VoiceCardFragment voiceCardFragmentA02 = C5985Mym.A02(c5985Mym);
                            String str21 = voiceCardFragmentA02 != null ? VoiceCardFragment.A02(voiceCardFragmentA02).A0I : null;
                            String string2 = c2491Lcz2.A08;
                            37n r46 = 4IE.A00();
                            String str22 = r46 != null ? r46.A03 : null;
                            csz.A0q(fbUserSession3, 0);
                            4So r114 = 4So.A02;
                            String strA0j = threadKey3 != null ? 18m.A0j(threadKey3) : null;
                            if (string2 == null) {
                                string2 = r44.A00.A04.toString();
                            }
                            C1776LEo c1776LEo = new C1776LEo();
                            c1776LEo.A07("local_call_id", str22);
                            5zE.A06(r45, r114, c1776LEo, fbUserSession3, false, "keyboard", (String) null, strA0j, str21, string2, 0, 36, i25);
                            C5985Mym.A0B(c5985Mym);
                            C5985Mym.A0F(c5985Mym, true);
                            c5985Mym.A0g = true;
                        } else if (mjk.equals(C4044M9p.A00)) {
                            int i26 = C5985Mym.A0l;
                            if (c5985Mym.A0N == 5M9.A05) {
                                C5985Mym.A0D(c5985Mym);
                            }
                        } else if (!mjk.equals(C4041M9m.A00) && !mjk.equals(C4042M9n.A00) && !mjk.equals(C4043M9o.A00)) {
                            if (!mjk.equals(C4045M9q.A00)) {
                                throw 18k.A1A();
                            }
                            int i27 = C5985Mym.A0l;
                            LinearLayout linearLayout4 = c5985Mym.A04;
                            if (linearLayout4 != null) {
                                linearLayout4.post(new N8E(c5985Mym));
                            }
                        }
                        MJL mjl = c5212Mjo.A01;
                        if (mjl instanceof MA5) {
                            int i28 = C5985Mym.A0l;
                            interfaceC6742NTk = c5985Mym.A0M;
                            if (interfaceC6742NTk != null) {
                                interfaceC6742NTk.Ao5();
                            }
                        } else if (mjl instanceof MA1) {
                            C5985Mym.A0B(c5985Mym);
                            C5985Mym.A06(null, c5985Mym, 5M9.A02);
                        } else {
                            if (mjl instanceof MA3) {
                                C5985Mym.A06(null, c5985Mym, 5M9.A02);
                                MA3 ma3 = (MA3) mjl;
                                if (ma3.A00 != 5MI.A02) {
                                    String str23 = ma3.A02;
                                    String str24 = ma3.A01;
                                    hnd4 = c5985Mym.A0O;
                                    AlO alO = new AlO();
                                    alO.A02 = str23;
                                    alO.A01(5wy.A00, new BDw(0Rv.A0u, (Long) null, str24, (String) null, (String) null, (String) null, false));
                                    activateCameraEventA01 = SendMessageEvent.A01(alO, "unknown");
                                } else if (C5267Mkt.A01(c5985Mym.A06)) {
                                    hnd4 = c5985Mym.A0O;
                                    aiVoicePlaySoundEvent2 = new ActivateCameraEvent(false);
                                } else {
                                    19I.A0F(c5985Mym.A0B);
                                    if (18k.A1Y(18l.A0N(c5985Mym.A06, 0), 36318707315586913L)) {
                                        String str25 = ma3.A02;
                                        hnd4 = c5985Mym.A0O;
                                        csz.A0n(str25);
                                        hnd4.AmZ(new InsertTextEvent(str25));
                                        activateCameraEventA01 = new ActivateCameraEvent(false);
                                    } else {
                                        String str26 = ma3.A02;
                                        String str27 = ma3.A01;
                                        hnd4 = c5985Mym.A0O;
                                        AlO alO2 = new AlO();
                                        alO2.A02 = str26;
                                        alO2.A01(5wy.A00, new BDw(0Rv.A0u, (Long) null, str27, (String) null, (String) null, (String) null, false));
                                        activateCameraEventA01 = SendMessageEvent.A01(alO2, "unknown");
                                    }
                                }
                                hnd4.AmZ(activateCameraEventA01);
                            } else if (mjl instanceof MAA) {
                                int i29 = C5985Mym.A0l;
                                linearLayout3 = c5985Mym.A04;
                                if (linearLayout3 != null) {
                                    n8e = new N8E(c5985Mym);
                                    linearLayout3.post(n8e);
                                }
                            } else if (mjl instanceof MA7) {
                                int i30 = C5985Mym.A0l;
                                c5985Mym.A0P.E8v(c5985Mym.A07, c5985Mym.A06, c5985Mym.A0L, 4HV.A00(1138), 1030);
                            } else if (mjl instanceof MA4) {
                                int i31 = C5985Mym.A0l;
                                ML5 ml5 = (ML5) c5985Mym.A0W.getValue();
                                Fragment fragment = ml5.A00;
                                if (fragment.isAdded()) {
                                    0YG r47 = 18l.A0E(fragment);
                                    if (!r47.A1W() && r47.A0a("VoiceAttachmentPickerSheet") == null) {
                                        1ww r48 = (1ww) ml5.A02.invoke();
                                        C1629L7w c1629L7wA03 = C1629L7w.A03(r48, 11);
                                        VoiceAttachmentPickerSheet voiceAttachmentPickerSheet = new VoiceAttachmentPickerSheet();
                                        voiceAttachmentPickerSheet.A02 = C6616NOn.A02(c1629L7wA03, ml5, 36);
                                        voiceAttachmentPickerSheet.A01 = C1629L7w.A03(c1629L7wA03, 12);
                                        if (r48 != null) {
                                            r48.Fdh(6);
                                        }
                                        try {
                                            voiceAttachmentPickerSheet.A1L(r47, "VoiceAttachmentPickerSheet");
                                        } catch (IllegalStateException unused) {
                                            c1629L7wA03.invoke();
                                        }
                                    }
                                }
                                break;
                            } else if (!mjl.equals(MA6.A00)) {
                                if (mjl instanceof C4047M9s) {
                                    int i32 = C5985Mym.A0l;
                                    ((5ly) 19I.A0F(c5985Mym.A0A)).A03();
                                    z3 = ((C4047M9s) mjl).A00;
                                    r3 = AbstractC1602L6v.A0r(c5985Mym);
                                    fbUserSession = c5985Mym.A06;
                                    threadKey = c5985Mym.A0L;
                                    i2 = c5985Mym.A0N.A01() ? 55 : 36;
                                    c2491Lcz = c5985Mym.A0J;
                                    r4 = C2491Lcz.A00(c2491Lcz);
                                    i3 = !c2491Lcz.A0B ? 1 : 0;
                                    VoiceCardFragment voiceCardFragmentA03 = C5985Mym.A02(c5985Mym);
                                    String str28 = voiceCardFragmentA03 != null ? VoiceCardFragment.A02(voiceCardFragmentA03).A0I : null;
                                    String str29 = c2491Lcz.A08;
                                    r0 = 4IE.A00();
                                    if (r0 != null) {
                                        str = r0.A03;
                                    } else {
                                        str = null;
                                    }
                                    r3.A0b(r4, fbUserSession, threadKey, str28, str29, str, i2, i3, z3);
                                } else if (mjl.equals(C4052M9x.A00)) {
                                    int i33 = C5985Mym.A0l;
                                    AbstractC1602L6v.A1H(c5985Mym.A0A);
                                    C5985Mym.A0A(c5985Mym);
                                } else if (mjl instanceof C4049M9u) {
                                    String str30 = ((C4049M9u) mjl).A00;
                                    int i34 = C5985Mym.A0l;
                                    5zE r49 = AbstractC1602L6v.A0r(c5985Mym);
                                    FbUserSession fbUserSession4 = c5985Mym.A06;
                                    ThreadKey threadKey4 = c5985Mym.A0L;
                                    C2491Lcz c2491Lcz3 = c5985Mym.A0J;
                                    7HZ r50 = C2491Lcz.A00(c2491Lcz3);
                                    int i35 = !c2491Lcz3.A0B ? 1 : 0;
                                    VoiceCardFragment voiceCardFragmentA04 = C5985Mym.A02(c5985Mym);
                                    r49.A0Y(r50, fbUserSession4, threadKey4, voiceCardFragmentA04 != null ? VoiceCardFragment.A02(voiceCardFragmentA04).A0I : null, str30, c2491Lcz3.A08, i35);
                                    if ("deny".equals(str30)) {
                                        C5985Mym.A09(c5985Mym);
                                    } else if (c5985Mym.A0N.A01() && (linearLayout3 = c5985Mym.A04) != null) {
                                        n8e = new N8F(c5985Mym);
                                        linearLayout3.post(n8e);
                                    }
                                } else if (mjl.equals(C4054M9z.A00)) {
                                    int i36 = C5985Mym.A0l;
                                    AbstractC1602L6v.A1H(c5985Mym.A0A);
                                    5zE r51 = AbstractC1602L6v.A0r(c5985Mym);
                                    FbUserSession fbUserSession5 = c5985Mym.A06;
                                    ThreadKey threadKey5 = c5985Mym.A0L;
                                    C2491Lcz c2491Lcz4 = c5985Mym.A0J;
                                    7HZ r52 = C2491Lcz.A00(c2491Lcz4);
                                    int i37 = !c2491Lcz4.A0B ? 1 : 0;
                                    VoiceCardFragment voiceCardFragmentA05 = C5985Mym.A02(c5985Mym);
                                    r51.A0U(r52, fbUserSession5, threadKey5, voiceCardFragmentA05 != null ? VoiceCardFragment.A02(voiceCardFragmentA05).A0I : null, c2491Lcz4.A08, i37);
                                } else {
                                    boolean z20 = mjl instanceof C4048M9t;
                                    if (z20 || (mjl instanceof C4046M9r) || mjl.equals(C4050M9v.A00) || mjl.equals(C4051M9w.A00)) {
                                        if (z20) {
                                            str2 = ((C4048M9t) mjl).A00 ? "mute_input_icon" : "unmute_input_icon";
                                        } else if (mjl instanceof C4046M9r) {
                                            str2 = ((C4046M9r) mjl).A00 ? "mute_output_icon" : "unmute_output_icon";
                                        } else if (mjl.equals(C4050M9v.A00)) {
                                            str2 = "voice_controls_image_button";
                                        } else {
                                            str2 = mjl.equals(C4051M9w.A00) ? "voice_controls_stop_button" : null;
                                        }
                                        if (str2 != null) {
                                            int i38 = C5985Mym.A0l;
                                            5zE r53 = AbstractC1602L6v.A0r(c5985Mym);
                                            FbUserSession fbUserSession6 = c5985Mym.A06;
                                            ThreadKey threadKey6 = c5985Mym.A0L;
                                            C2491Lcz c2491Lcz5 = c5985Mym.A0J;
                                            7HZ r54 = C2491Lcz.A00(c2491Lcz5);
                                            int i39 = c2491Lcz5.A0B ? 0 : 6;
                                            String str31 = c2491Lcz5.A08;
                                            37n r55 = 4IE.A00();
                                            r53.A0Z(r54, fbUserSession6, threadKey6, str2, str31, r55 != null ? r55.A03 : null, i39);
                                        }
                                    } else if (!mjl.equals(C4053M9y.A00)) {
                                        if (mjl instanceof MA8) {
                                            int i40 = C5985Mym.A0l;
                                            hnd4 = c5985Mym.A0O;
                                            num3 = 0Rv.A00;
                                        } else if (mjl instanceof MA9) {
                                            int i41 = C5985Mym.A0l;
                                            hnd4 = c5985Mym.A0O;
                                            num3 = 0Rv.A01;
                                        } else {
                                            if (!(mjl instanceof MA2)) {
                                                throw 18k.A1A();
                                            }
                                            C5249Mkb c5249MkbA01 = C5985Mym.A01(c5985Mym);
                                            AbstractC4520MSx abstractC4520MSx = ((MA2) mjl).A00;
                                            csz.A0q(abstractC4520MSx, 0);
                                            C2521Ldm c2521LdmA01 = C2521Ldm.A01(c5249MkbA01.A00, abstractC4520MSx, null, null, null, 895, false, false, false, false, false, false);
                                            c5249MkbA01.A00 = c2521LdmA01;
                                            5db r56 = c5249MkbA01.A01;
                                            if (r56 != null) {
                                                r56.A00(c2521LdmA01);
                                            }
                                            if (abstractC4520MSx instanceof M4Y) {
                                                switch (((M4Y) abstractC4520MSx).A00.intValue()) {
                                                    case 0:
                                                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                                    case 3:
                                                        hnd3 = c5985Mym.A0O;
                                                        aiVoiceConnectionStateUpdateEvent2 = new AiVoiceConnectionStateUpdateEvent(false, false, false);
                                                        hnd3.AmZ(aiVoiceConnectionStateUpdateEvent2);
                                                        break;
                                                    case TonePalette.NEUTRAL /* 1 */:
                                                        C5985Mym.A09(c5985Mym);
                                                        break;
                                                    case 4:
                                                        hnd3 = c5985Mym.A0O;
                                                        aiVoiceConnectionStateUpdateEvent2 = new AiVoiceConnectionStateUpdateEvent(true, false, false);
                                                        hnd3.AmZ(aiVoiceConnectionStateUpdateEvent2);
                                                        break;
                                                    case 5:
                                                        break;
                                                    default:
                                                        throw 18k.A1A();
                                                }
                                            } else {
                                                if (abstractC4520MSx instanceof C3914M4e) {
                                                    hnd3 = c5985Mym.A0O;
                                                    aiVoiceConnectionStateUpdateEvent2 = new AiVoiceConnectionStateUpdateEvent(true, false, false);
                                                } else {
                                                    boolean z21 = abstractC4520MSx instanceof C3910M4a;
                                                    hnd3 = c5985Mym.A0O;
                                                    aiVoiceConnectionStateUpdateEvent2 = z21 ? new AiVoiceConnectionStateUpdateEvent(true, false, true) : new AiVoiceConnectionStateUpdateEvent(true, true, true);
                                                }
                                                hnd3.AmZ(aiVoiceConnectionStateUpdateEvent2);
                                            }
                                            if ((abstractC4520MSx instanceof C3911M4b) && c5985Mym.A0N == 5M9.A04) {
                                                int i210 = C5985Mym.A0l;
                                                linearLayout3 = c5985Mym.A04;
                                                if (linearLayout3 != null) {
                                                    n8e = new N8E(c5985Mym);
                                                    linearLayout3.post(n8e);
                                                }
                                            }
                                        }
                                        aiVoicePlaySoundEvent2 = new AiVoicePlaySoundEvent();
                                        ((AiVoicePlaySoundEvent) aiVoicePlaySoundEvent2).A00 = num3;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                }
                            }
                            activateCameraEventA01 = (ComposerEvent) aiVoicePlaySoundEvent2;
                            hnd4.AmZ(activateCameraEventA01);
                        }
                    }
                    return Unit.INSTANCE;
                case 163:
                case 167:
                    ANR.A1M(this.A00, c4470MQv);
                    return Unit.INSTANCE;
                case 164:
                    Dhg.A1I(c4470MQv);
                    C5985Mym c5985Mym2 = (C5985Mym) this.A00;
                    int i42 = C5985Mym.A0l;
                    c5985Mym2.A0M.Fkg(0.03f);
                    return Unit.INSTANCE;
                case 165:
                    List list6 = (List) c4470MQv;
                    C5985Mym c5985Mym3 = (C5985Mym) A01(list6, this);
                    int i43 = C5985Mym.A0l;
                    ((H86) c5985Mym3.A0X.getValue()).A00(list6);
                    return Unit.INSTANCE;
                case 166:
                    Object obj8 = ((04J) c4470MQv).value;
                    if (obj8 instanceof 04K) {
                        obj8 = null;
                    }
                    C5212Mjo c5212Mjo2 = (C5212Mjo) obj8;
                    if (c5212Mjo2 != null) {
                        C5984Myl c5984Myl = (C5984Myl) this.A00;
                        MJK mjk2 = c5212Mjo2.A00;
                        if (mjk2 instanceof C4040M9l) {
                            C5984Myl.A07(c5984Myl, true);
                            c5984Myl.A0U = true;
                        } else if (mjk2.equals(C4044M9p.A00)) {
                            int i44 = C5984Myl.A0a;
                            if (c5984Myl.A0H == 5M9.A05) {
                                C5984Myl.A05(c5984Myl);
                            }
                        } else if (!mjk2.equals(C4041M9m.A00) && !mjk2.equals(C4042M9n.A00) && !mjk2.equals(C4043M9o.A00)) {
                            if (!mjk2.equals(C4045M9q.A00)) {
                                throw 18k.A1A();
                            }
                            int i45 = C5984Myl.A0a;
                            LinearLayout linearLayout5 = c5984Myl.A02;
                            if (linearLayout5 != null) {
                                linearLayout5.post(new N8G(c5984Myl));
                            }
                        }
                        MJL mjl2 = c5212Mjo2.A01;
                        if (mjl2 instanceof MA5) {
                            int i46 = C5984Myl.A0a;
                            interfaceC6742NTk = c5984Myl.A0G;
                            if (interfaceC6742NTk != null) {
                                interfaceC6742NTk.Ao5();
                            }
                        } else if (!(mjl2 instanceof MA1)) {
                            if (mjl2 instanceof MA3) {
                                c5984Myl.Fyu(5M9.A02);
                                MA3 ma4 = (MA3) mjl2;
                                String str32 = ma4.A02;
                                String str33 = ma4.A01;
                                hnd2 = c5984Myl.A0I;
                                AlO alO3 = new AlO();
                                alO3.A02 = str32;
                                alO3.A01(5wy.A00, new BDw(0Rv.A0u, (Long) null, str33, (String) null, (String) null, (String) null, false));
                                aiVoicePlaySoundEvent = SendMessageEvent.A01(alO3, "unknown");
                            } else if (mjl2 instanceof MAA) {
                                int i47 = C5984Myl.A0a;
                                linearLayout = c5984Myl.A02;
                                if (linearLayout != null) {
                                    linearLayout.post(new N8G(c5984Myl));
                                }
                            } else if (!(mjl2 instanceof MA7) && !(mjl2 instanceof MA4) && !mjl2.equals(MA6.A00)) {
                                if (mjl2 instanceof C4047M9s) {
                                    int i48 = C5984Myl.A0a;
                                    ((5ly) 19I.A0F(c5984Myl.A08)).A03();
                                    z3 = ((C4047M9s) mjl2).A00;
                                    r3 = (5zE) 19I.A0F(c5984Myl.A07);
                                    fbUserSession = c5984Myl.A04;
                                    threadKey = c5984Myl.A0F;
                                    i2 = c5984Myl.A0H.A01() ? 55 : 36;
                                    c2491Lcz = c5984Myl.A0E;
                                    r4 = C2491Lcz.A00(c2491Lcz);
                                    i3 = !c2491Lcz.A0B ? 1 : 0;
                                    String str210 = c2491Lcz.A08;
                                    r0 = 4IE.A00();
                                    if (r0 != null) {
                                        str = r0.A03;
                                    } else {
                                        str = null;
                                    }
                                    r3.A0b(r4, fbUserSession, threadKey, str28, str210, str, i2, i3, z3);
                                } else if (mjl2.equals(C4052M9x.A00)) {
                                    int i49 = C5984Myl.A0a;
                                    AbstractC1602L6v.A1H(c5984Myl.A08);
                                    C5984Myl.A04(c5984Myl);
                                } else if (mjl2 instanceof C4049M9u) {
                                    String str34 = ((C4049M9u) mjl2).A00;
                                    int i50 = C5984Myl.A0a;
                                    5zE r57 = (5zE) 19I.A0F(c5984Myl.A07);
                                    FbUserSession fbUserSession7 = c5984Myl.A04;
                                    ThreadKey threadKey7 = c5984Myl.A0F;
                                    C2491Lcz c2491Lcz6 = c5984Myl.A0E;
                                    r57.A0Y(C2491Lcz.A00(c2491Lcz6), fbUserSession7, threadKey7, (String) null, str34, c2491Lcz6.A08, !c2491Lcz6.A0B ? 1 : 0);
                                    if (c5984Myl.A0H.A01() && (linearLayout2 = c5984Myl.A02) != null) {
                                        linearLayout2.post(new N8H(c5984Myl));
                                    }
                                    if ("deny".equals(str34)) {
                                        c5984Myl.A0T = false;
                                    }
                                } else if (mjl2.equals(C4054M9z.A00)) {
                                    int i51 = C5984Myl.A0a;
                                    AbstractC1602L6v.A1H(c5984Myl.A08);
                                    5zE r58 = (5zE) 19I.A0F(c5984Myl.A07);
                                    FbUserSession fbUserSession8 = c5984Myl.A04;
                                    ThreadKey threadKey8 = c5984Myl.A0F;
                                    C2491Lcz c2491Lcz7 = c5984Myl.A0E;
                                    r58.A0U(C2491Lcz.A00(c2491Lcz7), fbUserSession8, threadKey8, (String) null, c2491Lcz7.A08, !c2491Lcz7.A0B ? 1 : 0);
                                } else if (!(mjl2 instanceof C4048M9t) && !(mjl2 instanceof C4046M9r) && !mjl2.equals(C4050M9v.A00) && !mjl2.equals(C4051M9w.A00) && !mjl2.equals(C4053M9y.A00)) {
                                    if (mjl2 instanceof MA8) {
                                        int i52 = C5984Myl.A0a;
                                        hnd2 = c5984Myl.A0I;
                                        num2 = 0Rv.A00;
                                    } else if (mjl2 instanceof MA9) {
                                        int i53 = C5984Myl.A0a;
                                        hnd2 = c5984Myl.A0I;
                                        num2 = 0Rv.A01;
                                    } else {
                                        if (!(mjl2 instanceof MA2)) {
                                            throw 18k.A1A();
                                        }
                                        AbstractC4520MSx abstractC4520MSx2 = ((MA2) mjl2).A00;
                                        if (abstractC4520MSx2 instanceof M4Y) {
                                            switch (((M4Y) abstractC4520MSx2).A00.intValue()) {
                                                case 0:
                                                case TonePalette.NEUTRAL /* 1 */:
                                                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                                case 3:
                                                    int i54 = C5984Myl.A0a;
                                                    hnd = c5984Myl.A0I;
                                                    aiVoiceConnectionStateUpdateEvent = new AiVoiceConnectionStateUpdateEvent(false, false, false);
                                                    hnd.AmZ(aiVoiceConnectionStateUpdateEvent);
                                                    break;
                                                case 4:
                                                    int i55 = C5984Myl.A0a;
                                                    hnd = c5984Myl.A0I;
                                                    aiVoiceConnectionStateUpdateEvent = new AiVoiceConnectionStateUpdateEvent(true, false, false);
                                                    hnd.AmZ(aiVoiceConnectionStateUpdateEvent);
                                                    break;
                                                case 5:
                                                    break;
                                                default:
                                                    throw 18k.A1A();
                                            }
                                        } else {
                                            if (abstractC4520MSx2 instanceof C3914M4e) {
                                                int i56 = C5984Myl.A0a;
                                                hnd = c5984Myl.A0I;
                                                aiVoiceConnectionStateUpdateEvent = new AiVoiceConnectionStateUpdateEvent(true, false, false);
                                            } else {
                                                boolean z22 = abstractC4520MSx2 instanceof C3910M4a;
                                                int i57 = C5984Myl.A0a;
                                                hnd = c5984Myl.A0I;
                                                aiVoiceConnectionStateUpdateEvent = z22 ? new AiVoiceConnectionStateUpdateEvent(true, false, true) : new AiVoiceConnectionStateUpdateEvent(true, true, true);
                                            }
                                            hnd.AmZ(aiVoiceConnectionStateUpdateEvent);
                                        }
                                        if (abstractC4520MSx2 instanceof C3911M4b) {
                                            int i58 = C5984Myl.A0a;
                                            if (c5984Myl.A0H == 5M9.A04) {
                                                int i410 = C5984Myl.A0a;
                                                linearLayout = c5984Myl.A02;
                                                if (linearLayout != null) {
                                                    linearLayout.post(new N8G(c5984Myl));
                                                }
                                            }
                                        }
                                    }
                                    aiVoicePlaySoundEvent = new AiVoicePlaySoundEvent();
                                    ((AiVoicePlaySoundEvent) aiVoicePlaySoundEvent).A00 = num2;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                            }
                            hnd2.AmZ(aiVoicePlaySoundEvent);
                        }
                    }
                    return Unit.INSTANCE;
                case 168:
                    Dhg.A1I(c4470MQv);
                    C5984Myl c5984Myl2 = (C5984Myl) this.A00;
                    int i59 = C5984Myl.A0a;
                    c5984Myl2.A0G.Fkg(0.03f);
                    return Unit.INSTANCE;
                case 169:
                    if (!18m.A1V(c4470MQv, false)) {
                        C5984Myl c5984Myl3 = (C5984Myl) this.A00;
                        int i60 = C5984Myl.A0a;
                        if (c5984Myl3.A01 == null || c5984Myl3.A03 == null) {
                            c5984Myl3.Aei(5M9.A04, 100.0f);
                        }
                        5M9 r59 = 5M9.A04;
                        c5984Myl3.A0H = r59;
                        Fragment fragment2 = c5984Myl3.A03;
                        AbstractC1603L6w.A0v(fragment2 instanceof VoiceCardFragment ? 1 : 0, fragment2);
                        c5984Myl3.A0I.AmZ(new AiVoiceSessionStatusUpdateEvent(true, false));
                        C5249Mkb.A01(c5984Myl3, true);
                        LinearLayout linearLayout6 = c5984Myl3.A02;
                        if (linearLayout6 != null) {
                            linearLayout6.post(new N8G(c5984Myl3));
                        }
                        C5984Myl.A06(c5984Myl3, r59);
                        c5984Myl3.FuG(false);
                    }
                    return Unit.INSTANCE;
            }
        } catch (Exception unused2) {
        }
    }
}
