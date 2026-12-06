package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.unifiedintent.MEmuProfileManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHm extends Vuz implements fum {
    public final int $t = 1;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHm(InterfaceC6707NSb interfaceC6707NSb, NRE nre, MEmuProfileManager mEmuProfileManager, 5Bx r5) {
        super(2, r5);
        this.A09 = mEmuProfileManager;
        this.A08 = nre;
        this.A01 = interfaceC6707NSb;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        if (this.$t == 0) {
            NHm nHm = new NHm((AiThreadIdentifier) this.A08, (AiBotImmersiveRepository) this.A09, r6);
            nHm.A01 = obj;
            return nHm;
        }
        MEmuProfileManager mEmuProfileManager = (MEmuProfileManager) this.A09;
        NHm nHm2 = new NHm((InterfaceC6707NSb) this.A01, (NRE) this.A08, mEmuProfileManager, r6);
        nHm2.A02 = obj;
        return nHm2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:123:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Code duplicated, block: B:52:0x0178  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c1 A[Catch: NullPointerException -> 0x04c0, InterruptedException -> 0x04c6, ExecutionException -> 0x04cc, TryCatch #3 {InterruptedException -> 0x04c6, NullPointerException -> 0x04c0, ExecutionException -> 0x04cc, blocks: (B:54:0x0194, B:56:0x01c1, B:57:0x01c5, B:59:0x01c9), top: B:119:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c9 A[Catch: NullPointerException -> 0x04c0, InterruptedException -> 0x04c6, ExecutionException -> 0x04cc, TryCatch #3 {InterruptedException -> 0x04c6, NullPointerException -> 0x04c0, ExecutionException -> 0x04cc, blocks: (B:54:0x0194, B:56:0x01c1, B:57:0x01c5, B:59:0x01c9), top: B:119:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x0228  */
    /* JADX WARN: Code duplicated, block: B:75:0x022c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0232  */
    /* JADX WARN: Code duplicated, block: B:82:0x0321  */
    /* JADX WARN: Code duplicated, block: B:84:0x0335  */
    /* JADX WARN: Code duplicated, block: B:92:0x0378  */
    /* JADX WARN: Code duplicated, block: B:95:0x03a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:98:0x03b1  */
    public final Object invokeSuspend(Object obj) {
        ThreadKey threadKeyA1C;
        Throwable thA00;
        ThreadKey threadKey;
        C2495Ld6 c2495Ld6;
        Yoq yoq;
        AiThreadIdentifier aiThreadIdentifier;
        Object value;
        ArrayList arrayListA02;
        NQU nqu;
        String str;
        C2502LdD c2502LdD;
        int i;
        String message;
        C2495Ld6 c2495Ld6A00;
        AiBotImmersiveRepository aiBotImmersiveRepository;
        String str2;
        boolean z;
        Mm9 mm9;
        boolean z2;
        Number number;
        AiThreadIdentifier aiThreadIdentifier2;
        Iterator it;
        Object next;
        5Oq r3;
        5Oq r4;
        List list;
        EnumC4147MDq enumC4147MDq;
        Object objAQi;
        EnumC4147MDq enumC4147MDq2;
        boolean zA1V;
        Yoq yoq2;
        Object value2;
        C5129MhT c5129MhT;
        EnumC4147MDq enumC4147MDq3;
        Object objA00 = obj;
        if (this.$t != 0) {
            5zU r12 = (5zU) this.A02;
            1HI r1 = 1HI.A02;
            int i2 = this.A00;
            if (i2 != 0) {
                if (i2 == 1) {
                    r4 = (5Oq) this.A05;
                    r3 = (5Oq) this.A04;
                    04M.A01(objA00);
                } else if (i2 == 2) {
                    list = (List) this.A06;
                    r4 = (5Oq) this.A05;
                    04M.A01(objA00);
                    enumC4147MDq = (EnumC4147MDq) objA00;
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = null;
                    this.A05 = null;
                    this.A06 = list;
                    this.A07 = enumC4147MDq;
                    this.A00 = 3;
                    objAQi = r4.AQi(this);
                    if (objAQi != r1) {
                        return r1;
                    }
                    enumC4147MDq2 = enumC4147MDq;
                    objA00 = objAQi;
                } else {
                    if (i2 != 3) {
                        throw 18k.A0i();
                    }
                    enumC4147MDq2 = (EnumC4147MDq) this.A07;
                    list = (List) this.A06;
                    04M.A01(objA00);
                }
                zA1V = 001.A1V(objA00);
                yoq2 = ((MEmuProfileManager) this.A09).A03;
                do {
                    value2 = yoq2.getValue();
                    c5129MhT = (C5129MhT) value2;
                    if (enumC4147MDq2 == null) {
                        enumC4147MDq3 = c5129MhT.A00;
                    } else {
                        enumC4147MDq3 = enumC4147MDq2;
                    }
                } while (!yoq2.AYl(value2, C5129MhT.A00(enumC4147MDq3, list, false, zA1V)));
            } else {
                04M.A01(objA00);
                Object obj2 = this.A08;
                NIF nif = new NIF(obj2, null, 10);
                1Eu r9 = 1Eu.A00;
                7Yu r7 = 1G9.A02(r9, nif, r12);
                r3 = 1G9.A02(r9, new NIF(obj2, null, 9), r12);
                r4 = 1G9.A02(r9, NIA.A01(this.A01, this.A09, null, 85), r12);
                this.A02 = null;
                this.A03 = null;
                this.A04 = r3;
                this.A05 = r4;
                this.A00 = 1;
                objA00 = r7.AQi(this);
                if (objA00 == r1) {
                    return r1;
                }
            }
            List list2 = (List) objA00;
            this.A02 = null;
            this.A03 = null;
            this.A04 = null;
            this.A05 = r4;
            this.A06 = list2;
            this.A00 = 2;
            Object objAQi2 = r3.AQi(this);
            if (objAQi2 == r1) {
                return r1;
            }
            list = list2;
            objA00 = objAQi2;
            enumC4147MDq = (EnumC4147MDq) objA00;
            this.A02 = null;
            this.A03 = null;
            this.A04 = null;
            this.A05 = null;
            this.A06 = list;
            this.A07 = enumC4147MDq;
            this.A00 = 3;
            objAQi = r4.AQi(this);
            if (objAQi != r1) {
                return r1;
            }
            enumC4147MDq2 = enumC4147MDq;
            objA00 = objAQi;
            zA1V = 001.A1V(objA00);
            yoq2 = ((MEmuProfileManager) this.A09).A03;
            do {
                value2 = yoq2.getValue();
                c5129MhT = (C5129MhT) value2;
                if (enumC4147MDq2 == null) {
                    enumC4147MDq3 = c5129MhT.A00;
                } else {
                    enumC4147MDq3 = enumC4147MDq2;
                }
            } while (!yoq2.AYl(value2, C5129MhT.A00(enumC4147MDq3, list, false, zA1V)));
        } else {
            boolean zBooleanValue = false;
            long jLongValue = 0;
            Sen sen = (Sen) this.A01;
            1HI r2 = 1HI.A02;
            try {
                switch (this.A00) {
                    case 0:
                        04M.A01(objA00);
                        aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A09;
                        AiThreadIdentifier aiThreadIdentifier3 = (AiThreadIdentifier) this.A08;
                        c2495Ld6A00 = aiBotImmersiveRepository.A03.A00(aiThreadIdentifier3.A00() ? String.valueOf(aiThreadIdentifier3.A01) : String.valueOf(aiThreadIdentifier3.A00.A02));
                        if (c2495Ld6A00 == null) {
                            AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository.A04;
                            0ZN.A00();
                            FbUserSession fbUserSession = aiBotImmersiveRepository.A00;
                            ThreadKey threadKey2 = aiThreadIdentifier3.A00;
                            String strValueOf = String.valueOf(aiThreadIdentifier3.A01);
                            csz.A0q(fbUserSession, 1);
                            csz.A0f(threadKey2);
                            2Cy r5 = 2Cx.A00(new NH0(fbUserSession, threadKey2, aiBotImmersivePreviewFetchService, strValueOf, null, 0, true));
                            this.A01 = sen;
                            this.A02 = null;
                            this.A00 = 1;
                            objA00 = 2qk.A02(this, r5);
                            if (objA00 == r2) {
                                return r2;
                            }
                            aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A09;
                            MO5 mo5 = aiBotImmersiveRepository.A03;
                            List list3 = ((C2502LdD) objA00).A02;
                            mo5.A02(list3);
                            aiThreadIdentifier2 = (AiThreadIdentifier) this.A08;
                            it = list3.iterator();
                            do {
                                if (it.hasNext()) {
                                    next = it.next();
                                } else {
                                    next = null;
                                }
                                c2495Ld6A00 = (C2495Ld6) next;
                                if (c2495Ld6A00 != null) {
                                    str2 = c2495Ld6A00.A0D;
                                    if (str2 != null) {
                                        long j = Long.parseLong(str2);
                                        2FU r8 = (2FU) aiBotImmersiveRepository.A01.DRE();
                                        ImmutableList immutableListCopyOf = ImmutableList.copyOf(c2495Ld6A00.A0S);
                                        String str3 = c2495Ld6A00.A0H;
                                        try {
                                            Gj5 gj5 = (Gj5) 19I.A0F(2FU.A00(r8).A08);
                                            5He r10 = ((MailboxFeature) gj5).mMailboxApiHandleMetaProvider.Amp(0);
                                            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(r10);
                                            18m.A15(mailboxFutureImpl, r10, new VEE(gj5, mailboxFutureImpl, str3, immutableListCopyOf, j), false);
                                            Uba uba = (Uba) mailboxFutureImpl.get();
                                            number = uba.A01;
                                            if (number != null) {
                                                jLongValue = number.longValue();
                                            } else {
                                                jLongValue = -1;
                                            }
                                            Boolean bool = uba.A00;
                                            zBooleanValue = bool != null ? bool.booleanValue() : false;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            z = true;
                                        } catch (InterruptedException e) {
                                            throw 001.A0Y(e);
                                        } catch (NullPointerException e2) {
                                            throw 001.A0Y(e2);
                                        } catch (ExecutionException e3) {
                                            throw 001.A0Y(e3);
                                        }
                                    } else {
                                        z = false;
                                    }
                                    mm9 = (Mm9) 18k.A0n(aiBotImmersiveRepository.A02);
                                    if (z) {
                                        z2 = !zBooleanValue;
                                        mm9.A0B(!z2);
                                        if (z2 || !002.A0n((jLongValue > (-1L) ? 1 : (jLongValue == (-1L) ? 0 : -1)))) {
                                            ((Mm9) 18k.A0n(aiBotImmersiveRepository.A02)).A07("thread_creation_start");
                                            this.A01 = sen;
                                            this.A02 = null;
                                            this.A03 = c2495Ld6A00;
                                            this.A04 = null;
                                            this.A05 = null;
                                            this.A00 = 4;
                                            objA00 = AiBotImmersiveRepository.A00(c2495Ld6A00, aiBotImmersiveRepository, this);
                                            if (objA00 == r2) {
                                                return r2;
                                            }
                                            threadKeyA1C = (ThreadKey) objA00;
                                            thA00 = 04J.A00(threadKeyA1C);
                                            if (thA00 != null) {
                                                Mm9 mm10 = (Mm9) 18k.A0n(((AiBotImmersiveRepository) this.A09).A02);
                                                message = thA00.getMessage();
                                                mm10.A07 = false;
                                                if (message == null) {
                                                    message = "";
                                                }
                                                mm10.A08("thread_creation_failed", message);
                                                Mm9.A02(mm10, 0Rv.A01, 283779575);
                                                c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                                this.A01 = null;
                                                this.A02 = null;
                                                this.A03 = null;
                                                this.A04 = null;
                                                this.A05 = null;
                                                this.A06 = null;
                                                i = 5;
                                            } else {
                                                threadKey = threadKeyA1C instanceof 04K ? null : threadKeyA1C;
                                                if (threadKey != null) {
                                                    AiBotImmersiveRepository aiBotImmersiveRepository2 = (AiBotImmersiveRepository) this.A09;
                                                    ((Mm9) 18k.A0n(aiBotImmersiveRepository2.A02)).A05();
                                                    String str4 = c2495Ld6A00.A0I;
                                                    String str5 = c2495Ld6A00.A0D;
                                                    Uri uri = c2495Ld6A00.A05;
                                                    Uri uri2 = c2495Ld6A00.A03;
                                                    Uri uri3 = c2495Ld6A00.A02;
                                                    String str6 = c2495Ld6A00.A0H;
                                                    String str7 = c2495Ld6A00.A0K;
                                                    int i3 = c2495Ld6A00.A01;
                                                    boolean z3 = c2495Ld6A00.A0d;
                                                    boolean z4 = c2495Ld6A00.A0Z;
                                                    GCo gCo = c2495Ld6A00.A0A;
                                                    String str8 = c2495Ld6A00.A0L;
                                                    5ve r6 = c2495Ld6A00.A08;
                                                    String str9 = c2495Ld6A00.A0E;
                                                    String str10 = c2495Ld6A00.A0J;
                                                    String str11 = c2495Ld6A00.A0P;
                                                    String str12 = c2495Ld6A00.A0Q;
                                                    String str13 = c2495Ld6A00.A0R;
                                                    String str14 = c2495Ld6A00.A0F;
                                                    String str15 = c2495Ld6A00.A0G;
                                                    String str16 = c2495Ld6A00.A0M;
                                                    String str17 = c2495Ld6A00.A0N;
                                                    String str18 = c2495Ld6A00.A0O;
                                                    boolean z5 = c2495Ld6A00.A0f;
                                                    boolean z6 = c2495Ld6A00.A0e;
                                                    List list4 = c2495Ld6A00.A0T;
                                                    int i4 = c2495Ld6A00.A00;
                                                    List list5 = c2495Ld6A00.A0S;
                                                    java.util.Map map = c2495Ld6A00.A0U;
                                                    JG2 jg2 = c2495Ld6A00.A09;
                                                    acE ace = c2495Ld6A00.A07;
                                                    boolean z7 = c2495Ld6A00.A0a;
                                                    boolean z8 = c2495Ld6A00.A0b;
                                                    Uri uri4 = c2495Ld6A00.A06;
                                                    Uri uri5 = c2495Ld6A00.A04;
                                                    02y r11 = c2495Ld6A00.A0W;
                                                    02y r13 = c2495Ld6A00.A0V;
                                                    Integer num = c2495Ld6A00.A0C;
                                                    boolean z9 = c2495Ld6A00.A0Y;
                                                    boolean z10 = c2495Ld6A00.A0c;
                                                    boolean z11 = c2495Ld6A00.A0X;
                                                    boolean z12 = c2495Ld6A00.A0g;
                                                    AbstractC1604L6x.A0y(str6, gCo, list4, list5, map);
                                                    c2495Ld6 = new C2495Ld6(uri, uri2, uri3, uri4, uri5, ace, r6, jg2, gCo, threadKey, num, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, list4, list5, map, r11, r13, i3, i4, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12);
                                                    aiBotImmersiveRepository2.A03.A01(c2495Ld6);
                                                    yoq = aiBotImmersiveRepository2.A0A;
                                                    aiThreadIdentifier = (AiThreadIdentifier) this.A08;
                                                    do {
                                                        value = yoq.getValue();
                                                        C2502LdD c2502LdD2 = (C2502LdD) value;
                                                        List<C2495Ld6> list6 = c2502LdD2.A02;
                                                        arrayListA02 = 39B.A02(list6);
                                                        for (C2495Ld6 c2495Ld7 : list6) {
                                                            if (String.valueOf(aiThreadIdentifier.A01).equals(c2495Ld7.A0D)) {
                                                                c2495Ld7 = c2495Ld6;
                                                            }
                                                            arrayListA02.add(c2495Ld7);
                                                        }
                                                        nqu = c2502LdD2.A00;
                                                        str = c2502LdD2.A01;
                                                        csz.A0n(nqu);
                                                        csz.A0o(arrayListA02);
                                                    } while (!yoq.AYl(value, new C2502LdD(nqu, str, arrayListA02)));
                                                    c2502LdD = new C2502LdD(C5757Mv3.A00, null, Collections.singletonList(c2495Ld6));
                                                    this.A01 = null;
                                                    this.A02 = null;
                                                    this.A03 = null;
                                                    this.A04 = null;
                                                    this.A05 = null;
                                                    this.A06 = null;
                                                    this.A07 = null;
                                                    i = 6;
                                                }
                                            }
                                        } else {
                                            C5757Mv3 c5757Mv3 = C5757Mv3.A00;
                                            ThreadKey threadKeyA05 = ThreadKey.A05(jLongValue);
                                            String str19 = c2495Ld6A00.A0I;
                                            Uri uri6 = c2495Ld6A00.A05;
                                            Uri uri7 = c2495Ld6A00.A03;
                                            Uri uri8 = c2495Ld6A00.A02;
                                            String str20 = c2495Ld6A00.A0H;
                                            String str21 = c2495Ld6A00.A0K;
                                            int i5 = c2495Ld6A00.A01;
                                            boolean z13 = c2495Ld6A00.A0d;
                                            boolean z14 = c2495Ld6A00.A0Z;
                                            GCo gCo2 = c2495Ld6A00.A0A;
                                            String str22 = c2495Ld6A00.A0L;
                                            5ve r14 = c2495Ld6A00.A08;
                                            String str23 = c2495Ld6A00.A0E;
                                            String str24 = c2495Ld6A00.A0J;
                                            String str25 = c2495Ld6A00.A0P;
                                            String str26 = c2495Ld6A00.A0Q;
                                            String str27 = c2495Ld6A00.A0R;
                                            String str28 = c2495Ld6A00.A0F;
                                            String str29 = c2495Ld6A00.A0G;
                                            String str30 = c2495Ld6A00.A0M;
                                            String str31 = c2495Ld6A00.A0N;
                                            String str32 = c2495Ld6A00.A0O;
                                            boolean z15 = c2495Ld6A00.A0f;
                                            boolean z16 = c2495Ld6A00.A0e;
                                            List list7 = c2495Ld6A00.A0T;
                                            int i6 = c2495Ld6A00.A00;
                                            List list8 = c2495Ld6A00.A0S;
                                            java.util.Map map2 = c2495Ld6A00.A0U;
                                            JG2 jg3 = c2495Ld6A00.A09;
                                            acE ace2 = c2495Ld6A00.A07;
                                            boolean z17 = c2495Ld6A00.A0a;
                                            boolean z18 = c2495Ld6A00.A0b;
                                            Uri uri9 = c2495Ld6A00.A06;
                                            Uri uri10 = c2495Ld6A00.A04;
                                            02y r15 = c2495Ld6A00.A0W;
                                            02y r16 = c2495Ld6A00.A0V;
                                            Integer num2 = c2495Ld6A00.A0C;
                                            boolean z19 = c2495Ld6A00.A0Y;
                                            boolean z20 = c2495Ld6A00.A0c;
                                            boolean z21 = c2495Ld6A00.A0X;
                                            boolean z22 = c2495Ld6A00.A0g;
                                            AbstractC1604L6x.A0y(str20, gCo2, list7, list8, map2);
                                            c2502LdD = new C2502LdD(c5757Mv3, null, Collections.singletonList(new C2495Ld6(uri6, uri7, uri8, uri9, uri10, ace2, r14, jg3, gCo2, threadKeyA05, num2, str19, str2, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, list7, list8, map2, r15, r16, i5, i6, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22)));
                                            this.A01 = null;
                                            this.A02 = null;
                                            this.A03 = null;
                                            this.A04 = null;
                                            i = 3;
                                        }
                                    } else {
                                        mm9.A07 = false;
                                        mm9.A08("thread_creation_failed", "optimistic thread creation failed");
                                        Mm9.A02(mm9, 0Rv.A01, 283779575);
                                        c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                        this.A01 = null;
                                        this.A02 = null;
                                        this.A03 = null;
                                        this.A04 = null;
                                        i = 2;
                                    }
                                    this.A00 = i;
                                    if (sen.emit(c2502LdD, this) == r2) {
                                        return r2;
                                    }
                                }
                                break;
                            } while (!String.valueOf(aiThreadIdentifier2.A01).equals(((C2495Ld6) next).A0D));
                            c2495Ld6A00 = (C2495Ld6) next;
                            if (c2495Ld6A00 != null) {
                                str2 = c2495Ld6A00.A0D;
                                if (str2 != null) {
                                    long j2 = Long.parseLong(str2);
                                    2FU r17 = (2FU) aiBotImmersiveRepository.A01.DRE();
                                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf(c2495Ld6A00.A0S);
                                    String str33 = c2495Ld6A00.A0H;
                                    Gj5 gj6 = (Gj5) 19I.A0F(2FU.A00(r17).A08);
                                    5He r18 = ((MailboxFeature) gj6).mMailboxApiHandleMetaProvider.Amp(0);
                                    MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(r18);
                                    18m.A15(mailboxFutureImpl2, r18, new VEE(gj6, mailboxFutureImpl2, str33, immutableListCopyOf2, j2), false);
                                    Uba uba2 = (Uba) mailboxFutureImpl2.get();
                                    number = uba2.A01;
                                    if (number != null) {
                                        jLongValue = number.longValue();
                                    } else {
                                        jLongValue = -1;
                                    }
                                    Boolean bool2 = uba2.A00;
                                    if (bool2 != null) {
                                    }
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    z = true;
                                } else {
                                    z = false;
                                }
                                mm9 = (Mm9) 18k.A0n(aiBotImmersiveRepository.A02);
                                if (z) {
                                    mm9.A07 = false;
                                    mm9.A08("thread_creation_failed", "optimistic thread creation failed");
                                    Mm9.A02(mm9, 0Rv.A01, 283779575);
                                    c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                    this.A01 = null;
                                    this.A02 = null;
                                    this.A03 = null;
                                    this.A04 = null;
                                    i = 2;
                                } else {
                                    z2 = !zBooleanValue;
                                    mm9.A0B(!z2);
                                    if (z2) {
                                    }
                                    ((Mm9) 18k.A0n(aiBotImmersiveRepository.A02)).A07("thread_creation_start");
                                    this.A01 = sen;
                                    this.A02 = null;
                                    this.A03 = c2495Ld6A00;
                                    this.A04 = null;
                                    this.A05 = null;
                                    this.A00 = 4;
                                    objA00 = AiBotImmersiveRepository.A00(c2495Ld6A00, aiBotImmersiveRepository, this);
                                    if (objA00 == r2) {
                                        return r2;
                                    }
                                    threadKeyA1C = (ThreadKey) objA00;
                                    thA00 = 04J.A00(threadKeyA1C);
                                    if (thA00 != null) {
                                        Mm9 mm11 = (Mm9) 18k.A0n(((AiBotImmersiveRepository) this.A09).A02);
                                        message = thA00.getMessage();
                                        mm11.A07 = false;
                                        if (message == null) {
                                            message = "";
                                        }
                                        mm11.A08("thread_creation_failed", message);
                                        Mm9.A02(mm11, 0Rv.A01, 283779575);
                                        c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                        this.A01 = null;
                                        this.A02 = null;
                                        this.A03 = null;
                                        this.A04 = null;
                                        this.A05 = null;
                                        this.A06 = null;
                                        i = 5;
                                    } else {
                                        threadKey = threadKeyA1C instanceof 04K ? null : threadKeyA1C;
                                        if (threadKey != null) {
                                            AiBotImmersiveRepository aiBotImmersiveRepository3 = (AiBotImmersiveRepository) this.A09;
                                            ((Mm9) 18k.A0n(aiBotImmersiveRepository3.A02)).A05();
                                            String str34 = c2495Ld6A00.A0I;
                                            String str35 = c2495Ld6A00.A0D;
                                            Uri uri11 = c2495Ld6A00.A05;
                                            Uri uri12 = c2495Ld6A00.A03;
                                            Uri uri13 = c2495Ld6A00.A02;
                                            String str36 = c2495Ld6A00.A0H;
                                            String str37 = c2495Ld6A00.A0K;
                                            int i7 = c2495Ld6A00.A01;
                                            boolean z23 = c2495Ld6A00.A0d;
                                            boolean z24 = c2495Ld6A00.A0Z;
                                            GCo gCo3 = c2495Ld6A00.A0A;
                                            String str38 = c2495Ld6A00.A0L;
                                            5ve r19 = c2495Ld6A00.A08;
                                            String str39 = c2495Ld6A00.A0E;
                                            String str110 = c2495Ld6A00.A0J;
                                            String str111 = c2495Ld6A00.A0P;
                                            String str112 = c2495Ld6A00.A0Q;
                                            String str113 = c2495Ld6A00.A0R;
                                            String str114 = c2495Ld6A00.A0F;
                                            String str115 = c2495Ld6A00.A0G;
                                            String str116 = c2495Ld6A00.A0M;
                                            String str117 = c2495Ld6A00.A0N;
                                            String str118 = c2495Ld6A00.A0O;
                                            boolean z25 = c2495Ld6A00.A0f;
                                            boolean z26 = c2495Ld6A00.A0e;
                                            List list9 = c2495Ld6A00.A0T;
                                            int i8 = c2495Ld6A00.A00;
                                            List list10 = c2495Ld6A00.A0S;
                                            java.util.Map map3 = c2495Ld6A00.A0U;
                                            JG2 jg4 = c2495Ld6A00.A09;
                                            acE ace3 = c2495Ld6A00.A07;
                                            boolean z27 = c2495Ld6A00.A0a;
                                            boolean z28 = c2495Ld6A00.A0b;
                                            Uri uri14 = c2495Ld6A00.A06;
                                            Uri uri15 = c2495Ld6A00.A04;
                                            02y r110 = c2495Ld6A00.A0W;
                                            02y r111 = c2495Ld6A00.A0V;
                                            Integer num3 = c2495Ld6A00.A0C;
                                            boolean z29 = c2495Ld6A00.A0Y;
                                            boolean z110 = c2495Ld6A00.A0c;
                                            boolean z111 = c2495Ld6A00.A0X;
                                            boolean z112 = c2495Ld6A00.A0g;
                                            AbstractC1604L6x.A0y(str36, gCo3, list9, list10, map3);
                                            c2495Ld6 = new C2495Ld6(uri11, uri12, uri13, uri14, uri15, ace3, r19, jg4, gCo3, threadKey, num3, str34, str35, str36, str37, str38, str39, str110, str111, str112, str113, str114, str115, str116, str117, str118, list9, list10, map3, r110, r111, i7, i8, z23, z24, z25, z26, z27, z28, z29, z110, z111, z112);
                                            aiBotImmersiveRepository3.A03.A01(c2495Ld6);
                                            yoq = aiBotImmersiveRepository3.A0A;
                                            aiThreadIdentifier = (AiThreadIdentifier) this.A08;
                                            do {
                                                value = yoq.getValue();
                                                C2502LdD c2502LdD3 = (C2502LdD) value;
                                                List<C2495Ld6> list11 = c2502LdD3.A02;
                                                arrayListA02 = 39B.A02(list11);
                                                while (r12.hasNext()) {
                                                    if (String.valueOf(aiThreadIdentifier.A01).equals(c2495Ld7.A0D)) {
                                                        c2495Ld7 = c2495Ld6;
                                                    }
                                                    arrayListA02.add(c2495Ld7);
                                                }
                                                nqu = c2502LdD3.A00;
                                                str = c2502LdD3.A01;
                                                csz.A0n(nqu);
                                                csz.A0o(arrayListA02);
                                            } while (!yoq.AYl(value, new C2502LdD(nqu, str, arrayListA02)));
                                            c2502LdD = new C2502LdD(C5757Mv3.A00, null, Collections.singletonList(c2495Ld6));
                                            this.A01 = null;
                                            this.A02 = null;
                                            this.A03 = null;
                                            this.A04 = null;
                                            this.A05 = null;
                                            this.A06 = null;
                                            this.A07 = null;
                                            i = 6;
                                        }
                                    }
                                }
                                this.A00 = i;
                                if (sen.emit(c2502LdD, this) == r2) {
                                    return r2;
                                }
                            }
                        } else if (c2495Ld6A00 != null) {
                            str2 = c2495Ld6A00.A0D;
                            if (str2 != null) {
                                long j3 = Long.parseLong(str2);
                                2FU r112 = (2FU) aiBotImmersiveRepository.A01.DRE();
                                ImmutableList immutableListCopyOf3 = ImmutableList.copyOf(c2495Ld6A00.A0S);
                                String str310 = c2495Ld6A00.A0H;
                                Gj5 gj7 = (Gj5) 19I.A0F(2FU.A00(r112).A08);
                                5He r113 = ((MailboxFeature) gj7).mMailboxApiHandleMetaProvider.Amp(0);
                                MailboxFutureImpl mailboxFutureImpl3 = new MailboxFutureImpl(r113);
                                18m.A15(mailboxFutureImpl3, r113, new VEE(gj7, mailboxFutureImpl3, str310, immutableListCopyOf3, j3), false);
                                Uba uba3 = (Uba) mailboxFutureImpl3.get();
                                number = uba3.A01;
                                if (number != null) {
                                    jLongValue = number.longValue();
                                } else {
                                    jLongValue = -1;
                                }
                                Boolean bool3 = uba3.A00;
                                if (bool3 != null) {
                                }
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                z = true;
                            } else {
                                z = false;
                            }
                            mm9 = (Mm9) 18k.A0n(aiBotImmersiveRepository.A02);
                            if (z) {
                                mm9.A07 = false;
                                mm9.A08("thread_creation_failed", "optimistic thread creation failed");
                                Mm9.A02(mm9, 0Rv.A01, 283779575);
                                c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                this.A01 = null;
                                this.A02 = null;
                                this.A03 = null;
                                this.A04 = null;
                                i = 2;
                            } else {
                                z2 = !zBooleanValue;
                                mm9.A0B(!z2);
                                if (z2) {
                                }
                                ((Mm9) 18k.A0n(aiBotImmersiveRepository.A02)).A07("thread_creation_start");
                                this.A01 = sen;
                                this.A02 = null;
                                this.A03 = c2495Ld6A00;
                                this.A04 = null;
                                this.A05 = null;
                                this.A00 = 4;
                                objA00 = AiBotImmersiveRepository.A00(c2495Ld6A00, aiBotImmersiveRepository, this);
                                if (objA00 == r2) {
                                    return r2;
                                }
                                threadKeyA1C = (ThreadKey) objA00;
                                thA00 = 04J.A00(threadKeyA1C);
                                if (thA00 != null) {
                                    Mm9 mm12 = (Mm9) 18k.A0n(((AiBotImmersiveRepository) this.A09).A02);
                                    message = thA00.getMessage();
                                    mm12.A07 = false;
                                    if (message == null) {
                                        message = "";
                                    }
                                    mm12.A08("thread_creation_failed", message);
                                    Mm9.A02(mm12, 0Rv.A01, 283779575);
                                    c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                    this.A01 = null;
                                    this.A02 = null;
                                    this.A03 = null;
                                    this.A04 = null;
                                    this.A05 = null;
                                    this.A06 = null;
                                    i = 5;
                                } else {
                                    threadKey = threadKeyA1C instanceof 04K ? null : threadKeyA1C;
                                    if (threadKey != null) {
                                        AiBotImmersiveRepository aiBotImmersiveRepository4 = (AiBotImmersiveRepository) this.A09;
                                        ((Mm9) 18k.A0n(aiBotImmersiveRepository4.A02)).A05();
                                        String str311 = c2495Ld6A00.A0I;
                                        String str312 = c2495Ld6A00.A0D;
                                        Uri uri16 = c2495Ld6A00.A05;
                                        Uri uri17 = c2495Ld6A00.A03;
                                        Uri uri18 = c2495Ld6A00.A02;
                                        String str313 = c2495Ld6A00.A0H;
                                        String str314 = c2495Ld6A00.A0K;
                                        int i9 = c2495Ld6A00.A01;
                                        boolean z210 = c2495Ld6A00.A0d;
                                        boolean z211 = c2495Ld6A00.A0Z;
                                        GCo gCo4 = c2495Ld6A00.A0A;
                                        String str315 = c2495Ld6A00.A0L;
                                        5ve r114 = c2495Ld6A00.A08;
                                        String str316 = c2495Ld6A00.A0E;
                                        String str119 = c2495Ld6A00.A0J;
                                        String str1110 = c2495Ld6A00.A0P;
                                        String str1111 = c2495Ld6A00.A0Q;
                                        String str1112 = c2495Ld6A00.A0R;
                                        String str1113 = c2495Ld6A00.A0F;
                                        String str1114 = c2495Ld6A00.A0G;
                                        String str1115 = c2495Ld6A00.A0M;
                                        String str1116 = c2495Ld6A00.A0N;
                                        String str1117 = c2495Ld6A00.A0O;
                                        boolean z212 = c2495Ld6A00.A0f;
                                        boolean z213 = c2495Ld6A00.A0e;
                                        List list12 = c2495Ld6A00.A0T;
                                        int i10 = c2495Ld6A00.A00;
                                        List list13 = c2495Ld6A00.A0S;
                                        java.util.Map map4 = c2495Ld6A00.A0U;
                                        JG2 jg5 = c2495Ld6A00.A09;
                                        acE ace4 = c2495Ld6A00.A07;
                                        boolean z214 = c2495Ld6A00.A0a;
                                        boolean z215 = c2495Ld6A00.A0b;
                                        Uri uri19 = c2495Ld6A00.A06;
                                        Uri uri110 = c2495Ld6A00.A04;
                                        02y r115 = c2495Ld6A00.A0W;
                                        02y r116 = c2495Ld6A00.A0V;
                                        Integer num4 = c2495Ld6A00.A0C;
                                        boolean z216 = c2495Ld6A00.A0Y;
                                        boolean z113 = c2495Ld6A00.A0c;
                                        boolean z114 = c2495Ld6A00.A0X;
                                        boolean z115 = c2495Ld6A00.A0g;
                                        AbstractC1604L6x.A0y(str313, gCo4, list12, list13, map4);
                                        c2495Ld6 = new C2495Ld6(uri16, uri17, uri18, uri19, uri110, ace4, r114, jg5, gCo4, threadKey, num4, str311, str312, str313, str314, str315, str316, str119, str1110, str1111, str1112, str1113, str1114, str1115, str1116, str1117, list12, list13, map4, r115, r116, i9, i10, z210, z211, z212, z213, z214, z215, z216, z113, z114, z115);
                                        aiBotImmersiveRepository4.A03.A01(c2495Ld6);
                                        yoq = aiBotImmersiveRepository4.A0A;
                                        aiThreadIdentifier = (AiThreadIdentifier) this.A08;
                                        do {
                                            value = yoq.getValue();
                                            C2502LdD c2502LdD4 = (C2502LdD) value;
                                            List<C2495Ld6> list14 = c2502LdD4.A02;
                                            arrayListA02 = 39B.A02(list14);
                                            while (r12.hasNext()) {
                                                if (String.valueOf(aiThreadIdentifier.A01).equals(c2495Ld7.A0D)) {
                                                    c2495Ld7 = c2495Ld6;
                                                }
                                                arrayListA02.add(c2495Ld7);
                                            }
                                            nqu = c2502LdD4.A00;
                                            str = c2502LdD4.A01;
                                            csz.A0n(nqu);
                                            csz.A0o(arrayListA02);
                                        } while (!yoq.AYl(value, new C2502LdD(nqu, str, arrayListA02)));
                                        c2502LdD = new C2502LdD(C5757Mv3.A00, null, Collections.singletonList(c2495Ld6));
                                        this.A01 = null;
                                        this.A02 = null;
                                        this.A03 = null;
                                        this.A04 = null;
                                        this.A05 = null;
                                        this.A06 = null;
                                        this.A07 = null;
                                        i = 6;
                                    }
                                }
                            }
                            this.A00 = i;
                            if (sen.emit(c2502LdD, this) == r2) {
                                return r2;
                            }
                        }
                    case TonePalette.NEUTRAL /* 1 */:
                        04M.A01(objA00);
                        aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A09;
                        MO5 mo6 = aiBotImmersiveRepository.A03;
                        List list15 = ((C2502LdD) objA00).A02;
                        mo6.A02(list15);
                        aiThreadIdentifier2 = (AiThreadIdentifier) this.A08;
                        it = list15.iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            c2495Ld6A00 = (C2495Ld6) next;
                            if (c2495Ld6A00 != null) {
                                str2 = c2495Ld6A00.A0D;
                                if (str2 != null) {
                                    long j4 = Long.parseLong(str2);
                                    2FU r117 = (2FU) aiBotImmersiveRepository.A01.DRE();
                                    ImmutableList immutableListCopyOf4 = ImmutableList.copyOf(c2495Ld6A00.A0S);
                                    String str317 = c2495Ld6A00.A0H;
                                    Gj5 gj8 = (Gj5) 19I.A0F(2FU.A00(r117).A08);
                                    5He r118 = ((MailboxFeature) gj8).mMailboxApiHandleMetaProvider.Amp(0);
                                    MailboxFutureImpl mailboxFutureImpl4 = new MailboxFutureImpl(r118);
                                    18m.A15(mailboxFutureImpl4, r118, new VEE(gj8, mailboxFutureImpl4, str317, immutableListCopyOf4, j4), false);
                                    Uba uba4 = (Uba) mailboxFutureImpl4.get();
                                    number = uba4.A01;
                                    if (number != null) {
                                        jLongValue = number.longValue();
                                    } else {
                                        jLongValue = -1;
                                    }
                                    Boolean bool4 = uba4.A00;
                                    if (bool4 != null) {
                                    }
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    z = true;
                                } else {
                                    z = false;
                                }
                                mm9 = (Mm9) 18k.A0n(aiBotImmersiveRepository.A02);
                                if (z) {
                                    mm9.A07 = false;
                                    mm9.A08("thread_creation_failed", "optimistic thread creation failed");
                                    Mm9.A02(mm9, 0Rv.A01, 283779575);
                                    c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                    this.A01 = null;
                                    this.A02 = null;
                                    this.A03 = null;
                                    this.A04 = null;
                                    i = 2;
                                } else {
                                    z2 = !zBooleanValue;
                                    mm9.A0B(!z2);
                                    if (z2) {
                                    }
                                    ((Mm9) 18k.A0n(aiBotImmersiveRepository.A02)).A07("thread_creation_start");
                                    this.A01 = sen;
                                    this.A02 = null;
                                    this.A03 = c2495Ld6A00;
                                    this.A04 = null;
                                    this.A05 = null;
                                    this.A00 = 4;
                                    objA00 = AiBotImmersiveRepository.A00(c2495Ld6A00, aiBotImmersiveRepository, this);
                                    if (objA00 == r2) {
                                        return r2;
                                    }
                                    threadKeyA1C = (ThreadKey) objA00;
                                    thA00 = 04J.A00(threadKeyA1C);
                                    if (thA00 != null) {
                                        Mm9 mm13 = (Mm9) 18k.A0n(((AiBotImmersiveRepository) this.A09).A02);
                                        message = thA00.getMessage();
                                        mm13.A07 = false;
                                        if (message == null) {
                                            message = "";
                                        }
                                        mm13.A08("thread_creation_failed", message);
                                        Mm9.A02(mm13, 0Rv.A01, 283779575);
                                        c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                        this.A01 = null;
                                        this.A02 = null;
                                        this.A03 = null;
                                        this.A04 = null;
                                        this.A05 = null;
                                        this.A06 = null;
                                        i = 5;
                                    } else {
                                        threadKey = threadKeyA1C instanceof 04K ? null : threadKeyA1C;
                                        if (threadKey != null) {
                                            AiBotImmersiveRepository aiBotImmersiveRepository5 = (AiBotImmersiveRepository) this.A09;
                                            ((Mm9) 18k.A0n(aiBotImmersiveRepository5.A02)).A05();
                                            String str318 = c2495Ld6A00.A0I;
                                            String str319 = c2495Ld6A00.A0D;
                                            Uri uri111 = c2495Ld6A00.A05;
                                            Uri uri112 = c2495Ld6A00.A03;
                                            Uri uri113 = c2495Ld6A00.A02;
                                            String str3110 = c2495Ld6A00.A0H;
                                            String str3111 = c2495Ld6A00.A0K;
                                            int i11 = c2495Ld6A00.A01;
                                            boolean z217 = c2495Ld6A00.A0d;
                                            boolean z218 = c2495Ld6A00.A0Z;
                                            GCo gCo5 = c2495Ld6A00.A0A;
                                            String str3112 = c2495Ld6A00.A0L;
                                            5ve r119 = c2495Ld6A00.A08;
                                            String str3113 = c2495Ld6A00.A0E;
                                            String str1118 = c2495Ld6A00.A0J;
                                            String str1119 = c2495Ld6A00.A0P;
                                            String str11110 = c2495Ld6A00.A0Q;
                                            String str11111 = c2495Ld6A00.A0R;
                                            String str11112 = c2495Ld6A00.A0F;
                                            String str11113 = c2495Ld6A00.A0G;
                                            String str11114 = c2495Ld6A00.A0M;
                                            String str11115 = c2495Ld6A00.A0N;
                                            String str11116 = c2495Ld6A00.A0O;
                                            boolean z219 = c2495Ld6A00.A0f;
                                            boolean z2110 = c2495Ld6A00.A0e;
                                            List list16 = c2495Ld6A00.A0T;
                                            int i12 = c2495Ld6A00.A00;
                                            List list17 = c2495Ld6A00.A0S;
                                            java.util.Map map5 = c2495Ld6A00.A0U;
                                            JG2 jg6 = c2495Ld6A00.A09;
                                            acE ace5 = c2495Ld6A00.A07;
                                            boolean z2111 = c2495Ld6A00.A0a;
                                            boolean z2112 = c2495Ld6A00.A0b;
                                            Uri uri114 = c2495Ld6A00.A06;
                                            Uri uri115 = c2495Ld6A00.A04;
                                            02y r1110 = c2495Ld6A00.A0W;
                                            02y r1111 = c2495Ld6A00.A0V;
                                            Integer num5 = c2495Ld6A00.A0C;
                                            boolean z2113 = c2495Ld6A00.A0Y;
                                            boolean z116 = c2495Ld6A00.A0c;
                                            boolean z117 = c2495Ld6A00.A0X;
                                            boolean z118 = c2495Ld6A00.A0g;
                                            AbstractC1604L6x.A0y(str3110, gCo5, list16, list17, map5);
                                            c2495Ld6 = new C2495Ld6(uri111, uri112, uri113, uri114, uri115, ace5, r119, jg6, gCo5, threadKey, num5, str318, str319, str3110, str3111, str3112, str3113, str1118, str1119, str11110, str11111, str11112, str11113, str11114, str11115, str11116, list16, list17, map5, r1110, r1111, i11, i12, z217, z218, z219, z2110, z2111, z2112, z2113, z116, z117, z118);
                                            aiBotImmersiveRepository5.A03.A01(c2495Ld6);
                                            yoq = aiBotImmersiveRepository5.A0A;
                                            aiThreadIdentifier = (AiThreadIdentifier) this.A08;
                                            do {
                                                value = yoq.getValue();
                                                C2502LdD c2502LdD5 = (C2502LdD) value;
                                                List<C2495Ld6> list18 = c2502LdD5.A02;
                                                arrayListA02 = 39B.A02(list18);
                                                while (r12.hasNext()) {
                                                    if (String.valueOf(aiThreadIdentifier.A01).equals(c2495Ld7.A0D)) {
                                                        c2495Ld7 = c2495Ld6;
                                                    }
                                                    arrayListA02.add(c2495Ld7);
                                                }
                                                nqu = c2502LdD5.A00;
                                                str = c2502LdD5.A01;
                                                csz.A0n(nqu);
                                                csz.A0o(arrayListA02);
                                            } while (!yoq.AYl(value, new C2502LdD(nqu, str, arrayListA02)));
                                            c2502LdD = new C2502LdD(C5757Mv3.A00, null, Collections.singletonList(c2495Ld6));
                                            this.A01 = null;
                                            this.A02 = null;
                                            this.A03 = null;
                                            this.A04 = null;
                                            this.A05 = null;
                                            this.A06 = null;
                                            this.A07 = null;
                                            i = 6;
                                        }
                                    }
                                }
                                this.A00 = i;
                                if (sen.emit(c2502LdD, this) == r2) {
                                    return r2;
                                }
                            }
                            break;
                        } while (!String.valueOf(aiThreadIdentifier2.A01).equals(((C2495Ld6) next).A0D));
                        c2495Ld6A00 = (C2495Ld6) next;
                        if (c2495Ld6A00 != null) {
                            str2 = c2495Ld6A00.A0D;
                            if (str2 != null) {
                                long j5 = Long.parseLong(str2);
                                2FU r1112 = (2FU) aiBotImmersiveRepository.A01.DRE();
                                ImmutableList immutableListCopyOf5 = ImmutableList.copyOf(c2495Ld6A00.A0S);
                                String str3114 = c2495Ld6A00.A0H;
                                Gj5 gj9 = (Gj5) 19I.A0F(2FU.A00(r1112).A08);
                                5He r1113 = ((MailboxFeature) gj9).mMailboxApiHandleMetaProvider.Amp(0);
                                MailboxFutureImpl mailboxFutureImpl5 = new MailboxFutureImpl(r1113);
                                18m.A15(mailboxFutureImpl5, r1113, new VEE(gj9, mailboxFutureImpl5, str3114, immutableListCopyOf5, j5), false);
                                Uba uba5 = (Uba) mailboxFutureImpl5.get();
                                number = uba5.A01;
                                if (number != null) {
                                    jLongValue = number.longValue();
                                } else {
                                    jLongValue = -1;
                                }
                                Boolean bool5 = uba5.A00;
                                if (bool5 != null) {
                                }
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                z = true;
                            } else {
                                z = false;
                            }
                            mm9 = (Mm9) 18k.A0n(aiBotImmersiveRepository.A02);
                            if (z) {
                                mm9.A07 = false;
                                mm9.A08("thread_creation_failed", "optimistic thread creation failed");
                                Mm9.A02(mm9, 0Rv.A01, 283779575);
                                c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                this.A01 = null;
                                this.A02 = null;
                                this.A03 = null;
                                this.A04 = null;
                                i = 2;
                            } else {
                                z2 = !zBooleanValue;
                                mm9.A0B(!z2);
                                if (z2) {
                                }
                                ((Mm9) 18k.A0n(aiBotImmersiveRepository.A02)).A07("thread_creation_start");
                                this.A01 = sen;
                                this.A02 = null;
                                this.A03 = c2495Ld6A00;
                                this.A04 = null;
                                this.A05 = null;
                                this.A00 = 4;
                                objA00 = AiBotImmersiveRepository.A00(c2495Ld6A00, aiBotImmersiveRepository, this);
                                if (objA00 == r2) {
                                    return r2;
                                }
                                threadKeyA1C = (ThreadKey) objA00;
                                thA00 = 04J.A00(threadKeyA1C);
                                if (thA00 != null) {
                                    Mm9 mm14 = (Mm9) 18k.A0n(((AiBotImmersiveRepository) this.A09).A02);
                                    message = thA00.getMessage();
                                    mm14.A07 = false;
                                    if (message == null) {
                                        message = "";
                                    }
                                    mm14.A08("thread_creation_failed", message);
                                    Mm9.A02(mm14, 0Rv.A01, 283779575);
                                    c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                                    this.A01 = null;
                                    this.A02 = null;
                                    this.A03 = null;
                                    this.A04 = null;
                                    this.A05 = null;
                                    this.A06 = null;
                                    i = 5;
                                } else {
                                    threadKey = threadKeyA1C instanceof 04K ? null : threadKeyA1C;
                                    if (threadKey != null) {
                                        AiBotImmersiveRepository aiBotImmersiveRepository6 = (AiBotImmersiveRepository) this.A09;
                                        ((Mm9) 18k.A0n(aiBotImmersiveRepository6.A02)).A05();
                                        String str3115 = c2495Ld6A00.A0I;
                                        String str3116 = c2495Ld6A00.A0D;
                                        Uri uri116 = c2495Ld6A00.A05;
                                        Uri uri117 = c2495Ld6A00.A03;
                                        Uri uri118 = c2495Ld6A00.A02;
                                        String str3117 = c2495Ld6A00.A0H;
                                        String str3118 = c2495Ld6A00.A0K;
                                        int i13 = c2495Ld6A00.A01;
                                        boolean z2114 = c2495Ld6A00.A0d;
                                        boolean z2115 = c2495Ld6A00.A0Z;
                                        GCo gCo6 = c2495Ld6A00.A0A;
                                        String str3119 = c2495Ld6A00.A0L;
                                        5ve r1114 = c2495Ld6A00.A08;
                                        String str31110 = c2495Ld6A00.A0E;
                                        String str11117 = c2495Ld6A00.A0J;
                                        String str11118 = c2495Ld6A00.A0P;
                                        String str11119 = c2495Ld6A00.A0Q;
                                        String str111110 = c2495Ld6A00.A0R;
                                        String str111111 = c2495Ld6A00.A0F;
                                        String str111112 = c2495Ld6A00.A0G;
                                        String str111113 = c2495Ld6A00.A0M;
                                        String str111114 = c2495Ld6A00.A0N;
                                        String str111115 = c2495Ld6A00.A0O;
                                        boolean z2116 = c2495Ld6A00.A0f;
                                        boolean z2117 = c2495Ld6A00.A0e;
                                        List list19 = c2495Ld6A00.A0T;
                                        int i14 = c2495Ld6A00.A00;
                                        List list110 = c2495Ld6A00.A0S;
                                        java.util.Map map6 = c2495Ld6A00.A0U;
                                        JG2 jg7 = c2495Ld6A00.A09;
                                        acE ace6 = c2495Ld6A00.A07;
                                        boolean z2118 = c2495Ld6A00.A0a;
                                        boolean z2119 = c2495Ld6A00.A0b;
                                        Uri uri119 = c2495Ld6A00.A06;
                                        Uri uri1110 = c2495Ld6A00.A04;
                                        02y r1115 = c2495Ld6A00.A0W;
                                        02y r1116 = c2495Ld6A00.A0V;
                                        Integer num6 = c2495Ld6A00.A0C;
                                        boolean z21110 = c2495Ld6A00.A0Y;
                                        boolean z119 = c2495Ld6A00.A0c;
                                        boolean z1110 = c2495Ld6A00.A0X;
                                        boolean z1111 = c2495Ld6A00.A0g;
                                        AbstractC1604L6x.A0y(str3117, gCo6, list19, list110, map6);
                                        c2495Ld6 = new C2495Ld6(uri116, uri117, uri118, uri119, uri1110, ace6, r1114, jg7, gCo6, threadKey, num6, str3115, str3116, str3117, str3118, str3119, str31110, str11117, str11118, str11119, str111110, str111111, str111112, str111113, str111114, str111115, list19, list110, map6, r1115, r1116, i13, i14, z2114, z2115, z2116, z2117, z2118, z2119, z21110, z119, z1110, z1111);
                                        aiBotImmersiveRepository6.A03.A01(c2495Ld6);
                                        yoq = aiBotImmersiveRepository6.A0A;
                                        aiThreadIdentifier = (AiThreadIdentifier) this.A08;
                                        do {
                                            value = yoq.getValue();
                                            C2502LdD c2502LdD6 = (C2502LdD) value;
                                            List<C2495Ld6> list111 = c2502LdD6.A02;
                                            arrayListA02 = 39B.A02(list111);
                                            while (r12.hasNext()) {
                                                if (String.valueOf(aiThreadIdentifier.A01).equals(c2495Ld7.A0D)) {
                                                    c2495Ld7 = c2495Ld6;
                                                }
                                                arrayListA02.add(c2495Ld7);
                                            }
                                            nqu = c2502LdD6.A00;
                                            str = c2502LdD6.A01;
                                            csz.A0n(nqu);
                                            csz.A0o(arrayListA02);
                                        } while (!yoq.AYl(value, new C2502LdD(nqu, str, arrayListA02)));
                                        c2502LdD = new C2502LdD(C5757Mv3.A00, null, Collections.singletonList(c2495Ld6));
                                        this.A01 = null;
                                        this.A02 = null;
                                        this.A03 = null;
                                        this.A04 = null;
                                        this.A05 = null;
                                        this.A06 = null;
                                        this.A07 = null;
                                        i = 6;
                                    }
                                }
                            }
                            this.A00 = i;
                            if (sen.emit(c2502LdD, this) == r2) {
                                return r2;
                            }
                        }
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                    default:
                        04M.A01(objA00);
                        break;
                    case 4:
                        c2495Ld6A00 = (C2495Ld6) this.A03;
                        04M.A01(objA00);
                        threadKeyA1C = (ThreadKey) objA00;
                        thA00 = 04J.A00(threadKeyA1C);
                        if (thA00 != null) {
                            Mm9 mm15 = (Mm9) 18k.A0n(((AiBotImmersiveRepository) this.A09).A02);
                            message = thA00.getMessage();
                            mm15.A07 = false;
                            if (message == null) {
                                message = "";
                            }
                            mm15.A08("thread_creation_failed", message);
                            Mm9.A02(mm15, 0Rv.A01, 283779575);
                            c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                            this.A01 = null;
                            this.A02 = null;
                            this.A03 = null;
                            this.A04 = null;
                            this.A05 = null;
                            this.A06 = null;
                            i = 5;
                        } else {
                            threadKey = threadKeyA1C instanceof 04K ? null : threadKeyA1C;
                            if (threadKey != null) {
                                AiBotImmersiveRepository aiBotImmersiveRepository7 = (AiBotImmersiveRepository) this.A09;
                                ((Mm9) 18k.A0n(aiBotImmersiveRepository7.A02)).A05();
                                String str31111 = c2495Ld6A00.A0I;
                                String str31112 = c2495Ld6A00.A0D;
                                Uri uri1111 = c2495Ld6A00.A05;
                                Uri uri1112 = c2495Ld6A00.A03;
                                Uri uri1113 = c2495Ld6A00.A02;
                                String str31113 = c2495Ld6A00.A0H;
                                String str31114 = c2495Ld6A00.A0K;
                                int i15 = c2495Ld6A00.A01;
                                boolean z21111 = c2495Ld6A00.A0d;
                                boolean z21112 = c2495Ld6A00.A0Z;
                                GCo gCo7 = c2495Ld6A00.A0A;
                                String str31115 = c2495Ld6A00.A0L;
                                5ve r1117 = c2495Ld6A00.A08;
                                String str31116 = c2495Ld6A00.A0E;
                                String str111116 = c2495Ld6A00.A0J;
                                String str111117 = c2495Ld6A00.A0P;
                                String str111118 = c2495Ld6A00.A0Q;
                                String str111119 = c2495Ld6A00.A0R;
                                String str1111110 = c2495Ld6A00.A0F;
                                String str1111111 = c2495Ld6A00.A0G;
                                String str1111112 = c2495Ld6A00.A0M;
                                String str1111113 = c2495Ld6A00.A0N;
                                String str1111114 = c2495Ld6A00.A0O;
                                boolean z21113 = c2495Ld6A00.A0f;
                                boolean z21114 = c2495Ld6A00.A0e;
                                List list112 = c2495Ld6A00.A0T;
                                int i16 = c2495Ld6A00.A00;
                                List list113 = c2495Ld6A00.A0S;
                                java.util.Map map7 = c2495Ld6A00.A0U;
                                JG2 jg8 = c2495Ld6A00.A09;
                                acE ace7 = c2495Ld6A00.A07;
                                boolean z21115 = c2495Ld6A00.A0a;
                                boolean z21116 = c2495Ld6A00.A0b;
                                Uri uri1114 = c2495Ld6A00.A06;
                                Uri uri1115 = c2495Ld6A00.A04;
                                02y r1118 = c2495Ld6A00.A0W;
                                02y r1119 = c2495Ld6A00.A0V;
                                Integer num7 = c2495Ld6A00.A0C;
                                boolean z21117 = c2495Ld6A00.A0Y;
                                boolean z1112 = c2495Ld6A00.A0c;
                                boolean z1113 = c2495Ld6A00.A0X;
                                boolean z1114 = c2495Ld6A00.A0g;
                                AbstractC1604L6x.A0y(str31113, gCo7, list112, list113, map7);
                                c2495Ld6 = new C2495Ld6(uri1111, uri1112, uri1113, uri1114, uri1115, ace7, r1117, jg8, gCo7, threadKey, num7, str31111, str31112, str31113, str31114, str31115, str31116, str111116, str111117, str111118, str111119, str1111110, str1111111, str1111112, str1111113, str1111114, list112, list113, map7, r1118, r1119, i15, i16, z21111, z21112, z21113, z21114, z21115, z21116, z21117, z1112, z1113, z1114);
                                aiBotImmersiveRepository7.A03.A01(c2495Ld6);
                                yoq = aiBotImmersiveRepository7.A0A;
                                aiThreadIdentifier = (AiThreadIdentifier) this.A08;
                                do {
                                    value = yoq.getValue();
                                    C2502LdD c2502LdD7 = (C2502LdD) value;
                                    List<C2495Ld6> list114 = c2502LdD7.A02;
                                    arrayListA02 = 39B.A02(list114);
                                    while (r12.hasNext()) {
                                        if (String.valueOf(aiThreadIdentifier.A01).equals(c2495Ld7.A0D)) {
                                            c2495Ld7 = c2495Ld6;
                                        }
                                        arrayListA02.add(c2495Ld7);
                                    }
                                    nqu = c2502LdD7.A00;
                                    str = c2502LdD7.A01;
                                    csz.A0n(nqu);
                                    csz.A0o(arrayListA02);
                                } while (!yoq.AYl(value, new C2502LdD(nqu, str, arrayListA02)));
                                c2502LdD = new C2502LdD(C5757Mv3.A00, null, Collections.singletonList(c2495Ld6));
                                this.A01 = null;
                                this.A02 = null;
                                this.A03 = null;
                                this.A04 = null;
                                this.A05 = null;
                                this.A06 = null;
                                this.A07 = null;
                                i = 6;
                            }
                        }
                        this.A00 = i;
                        if (sen.emit(c2502LdD, this) == r2) {
                            return r2;
                        }
                        break;
                }
            } catch (Throwable th) {
                threadKeyA1C = 4HW.A1C(th);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHm(AiThreadIdentifier aiThreadIdentifier, AiBotImmersiveRepository aiBotImmersiveRepository, 5Bx r4) {
        super(2, r4);
        this.A09 = aiBotImmersiveRepository;
        this.A08 = aiThreadIdentifier;
    }
}
