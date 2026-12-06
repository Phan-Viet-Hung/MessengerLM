package X;

import android.graphics.RadialGradient;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.promptsheet.creation.impl.data.ThreadPromptSheetAIRepository;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6358NCh implements Sen {
    public final int $t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C6358NCh(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:127:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:128:0x02da  */
    /* JADX WARN: Code duplicated, block: B:168:0x038d  */
    /* JADX WARN: Code duplicated, block: B:170:0x039b  */
    /* JADX WARN: Code duplicated, block: B:172:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:175:0x03c2 A[LOOP:4: B:173:0x03bc->B:175:0x03c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:187:0x0401  */
    /* JADX WARN: Code duplicated, block: B:190:0x0411 A[LOOP:5: B:185:0x03fb->B:190:0x0411, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x0463  */
    /* JADX WARN: Code duplicated, block: B:201:0x046d  */
    /* JADX WARN: Code duplicated, block: B:207:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:209:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:217:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:227:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:276:0x060c  */
    /* JADX WARN: Code duplicated, block: B:285:0x062d  */
    /* JADX WARN: Code duplicated, block: B:352:0x075a  */
    /* JADX WARN: Code duplicated, block: B:361:0x07af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:366:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:376:0x07de  */
    /* JADX WARN: Code duplicated, block: B:398:0x0853  */
    /* JADX WARN: Code duplicated, block: B:408:0x0874  */
    /* JADX WARN: Code duplicated, block: B:426:0x08dc A[PHI: r4 r6 r7 r13
      0x08dc: PHI (r4v15 X.1HI) = (r4v12 X.1HI), (r4v17 X.1HI) binds: [B:410:0x0885, B:378:0x07ef] A[DONT_GENERATE, DONT_INLINE]
      0x08dc: PHI (r6v14 X.NGb) = (r6v11 X.NGb), (r6v17 X.NGb) binds: [B:410:0x0885, B:378:0x07ef] A[DONT_GENERATE, DONT_INLINE]
      0x08dc: PHI (r7v12 X.Sen) = (r7v11 X.Sen), (r7v15 X.Sen) binds: [B:410:0x0885, B:378:0x07ef] A[DONT_GENERATE, DONT_INLINE]
      0x08dc: PHI (r13v28 X.8Jm) = (r13v26 X.8Jm), (r13v30 X.8Jm) binds: [B:410:0x0885, B:378:0x07ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:441:0x0949  */
    /* JADX WARN: Code duplicated, block: B:451:0x096a  */
    /* JADX WARN: Code duplicated, block: B:506:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:518:0x0ace  */
    /* JADX WARN: Code duplicated, block: B:528:0x0aef  */
    /* JADX WARN: Code duplicated, block: B:538:0x0b27  */
    /* JADX WARN: Code duplicated, block: B:548:0x0b48  */
    /* JADX WARN: Code duplicated, block: B:562:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:573:0x0ba9  */
    /* JADX WARN: Code duplicated, block: B:722:0x0df5  */
    /* JADX WARN: Code duplicated, block: B:747:0x0e78 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:797:0x040d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r35) throws 0S4, 0Up {
        Object value;
        M76 m76;
        boolean z;
        NGb nGb;
        Object obj2;
        1HI r4;
        Throwable runtimeException;
        Object obj3;
        Object objA00;
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        ArrayList arrayListA0z3;
        String str;
        String strCuN;
        C4376MNd c4376MNd;
        NXW nxwCuB;
        NXV nxvALX;
        NXU nxuBFx;
        ImmutableList immutableListBZF;
        NZA nzaBMA;
        InterfaceC6950Naf interfaceC6950NafClJ;
        InterfaceC6950Naf interfaceC6950NafClJ2;
        String strC2M;
        InterfaceC6950Naf interfaceC6950NafClJ3;
        String strCsh;
        NZA nzaBMA2;
        InterfaceC6950Naf interfaceC6950NafClJ4;
        NZA nzaBMA3;
        InterfaceC6950Naf interfaceC6950NafClJ5;
        InterfaceC6950Naf interfaceC6950NafClJ6;
        ArrayList arrayListA0z4;
        NZ9 nz9CuA;
        ImmutableList<NXS> immutableListDEQ;
        String uri;
        String string;
        String uri2;
        boolean z2;
        U8z u8zBly;
        NZ9 nz9CuA2;
        3Wn r0;
        boolean z3;
        NGb nGb2;
        Object objA02;
        boolean z4;
        NGb nGb3;
        boolean z5;
        NGb nGb4;
        Object obj4;
        NZ2 nz2Dcu;
        Object obj5;
        ArrayList arrayListA0z5;
        MBZ mbzValueOf;
        Integer num;
        ImmutableList immutableListBZF2;
        fum fumVar;
        Yoq yoq;
        boolean z6;
        NGb nGb5;
        Sen sen;
        8Jm r13;
        ?? A02;
        ?? A03;
        boolean z7;
        ?? A04;
        Object objA01;
        boolean z8;
        boolean z9;
        NGb nGb6;
        Object obj6;
        String message;
        InterfaceC6863NYg interfaceC6863NYgCu5;
        NVZ nvzALL;
        Object obj7;
        InterfaceC6863NYg interfaceC6863NYgCu6;
        InterfaceC6780NVb interfaceC6780NVbALQ;
        ImmutableList immutableListDEQ2;
        InterfaceC6779NVa interfaceC6779NVa;
        InterfaceC6982NbB interfaceC6982NbBBwK;
        String uri3;
        boolean z10;
        NGb nGb7;
        NUH nuh;
        NUG nugB6T;
        NUF nufDO8;
        ImmutableList<InterfaceC6956Nal> immutableListCQb;
        NUE nueBmz;
        String strDP6;
        Uri uri4;
        String strCn0;
        String strBp2;
        String strBI6;
        StatusViewerViewModel statusViewerViewModel;
        boolean z11;
        List listA01;
        Object obj8;
        StatusViewerViewModel statusViewerViewModel2;
        Iterable iterable;
        LinkedHashMap linkedHashMapA0m;
        Yoq yoq2;
        User user;
        ArrayList arrayListA02;
        Iterator it;
        Note note;
        FbUserSession fbUserSession;
        String str2;
        boolean z12;
        boolean z13;
        Integer numA00;
        Caq caq;
        boolean z14;
        TurnMetaData turnMetaData;
        String str3;
        MetaAiUserContent metaAiUserContent;
        MetaAiBotContent metaAiBotContent;
        Object value2;
        C2502LdD c2502LdD;
        switch (this.$t) {
            case 0:
                ((View) this.A00).post(new NA5((LFO) this.A01, (NQT) obj));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                C2502LdD c2502LdD2 = (C2502LdD) obj;
                ((AiBotImmersiveRepository) this.A01).A03.A02(c2502LdD2.A02);
                objA01 = ((Sen) this.A00).emit(c2502LdD2, r35);
                if (objA01 == 1HI.A02) {
                    return objA01;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C2502LdD c2502LdD3 = (C2502LdD) obj;
                AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A01;
                MO5 mo5 = aiBotImmersiveRepository.A03;
                List list = c2502LdD3.A02;
                mo5.A02(list);
                Yoq yoq3 = aiBotImmersiveRepository.A0A;
                do {
                    value2 = yoq3.getValue();
                    C2502LdD c2502LdD4 = (C2502LdD) value2;
                    NQU nqu = c2502LdD3.A00;
                    if ((nqu instanceof C5754Mv0) || (nqu instanceof bfb) || (nqu instanceof FAQ)) {
                        c2502LdD = c2502LdD3;
                    } else {
                        List list2 = c2502LdD4.A02;
                        int iA0Q = Ske.A0Q(Dhq.A0N(list2));
                        if (iA0Q < 16) {
                            iA0Q = 16;
                        }
                        LinkedHashMap linkedHashMapA0m2 = Dhg.A0m(iA0Q);
                        Iterator it2 = list2.iterator();
                        while (true) {
                            String str4 = "";
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                C2495Ld6 c2495Ld6 = (C2495Ld6) next;
                                String str5 = c2495Ld6.A0I;
                                if (str5 != null || (str5 = c2495Ld6.A0D) != null) {
                                    str4 = str5;
                                }
                                linkedHashMapA0m2.put(str4, next);
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap(linkedHashMapA0m2);
                                LinkedHashMap linkedHashMapA0m3 = Dhg.A0m(7Bt.A07(list));
                                for (Object obj9 : list) {
                                    C2495Ld6 c2495Ld7 = (C2495Ld6) obj9;
                                    String str6 = c2495Ld7.A0I;
                                    if (str6 == null && (str6 = c2495Ld7.A0D) == null) {
                                        str6 = "";
                                    }
                                    linkedHashMapA0m3.put(str6, obj9);
                                }
                                linkedHashMap.putAll(linkedHashMapA0m3);
                                List listA1O = QJb.A1O(linkedHashMap.values());
                                String str7 = c2502LdD3.A01;
                                csz.A0n(nqu);
                                csz.A0o(listA1O);
                                c2502LdD = new C2502LdD(nqu, str7, listA1O);
                            }
                        }
                    }
                } while (!yoq3.AYl(value2, c2502LdD));
                return Unit.INSTANCE;
            case 3:
                if (obj instanceof 1xe) {
                    1wE r3 = (1wE) this.A01;
                    String str8 = ((MetaAiRsysSdkRealTimeSession) ((1ww) this.A00)).A0G;
                    List list3 = 1wE.A0j;
                    37n r1 = 4IE.A01;
                    NPU npu = new NPU(str8, r3, 0);
                    4IE.A04.add(npu);
                    AtomicReference atomicReference = 4IE.A00;
                    if (atomicReference.get() != null) {
                        npu.invoke(null, atomicReference.get());
                    }
                    r3.A02 = new Skv(npu, 21);
                } else if (obj instanceof C2549LeX) {
                    1wE r2 = (1wE) this.A01;
                    List list4 = 1wE.A0j;
                    Function0 function0 = r2.A01;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    Function0 function1 = r2.A02;
                    if (function1 != null) {
                        function1.invoke();
                    }
                }
                return Unit.INSTANCE;
            case 4:
                0Li r14 = (0Li) obj;
                String str9 = (String) r14.first;
                MetaAiVoiceState metaAiVoiceState = (MetaAiVoiceState) r14.second;
                5Ch r5 = (5Ch) r14.third;
                C5985Mym c5985Mym = (C5985Mym) this.A01;
                int i = C5985Mym.A0l;
                C4332MLd c4332MLd = c5985Mym.A0I;
                C4332MLd c4332MLd2 = (C4332MLd) this.A00;
                if (c4332MLd == c4332MLd2) {
                    if (str9 != null && !QJX.A19(str9)) {
                        c4332MLd2.A03 = str9;
                    }
                    if (metaAiVoiceState != null && (turnMetaData = metaAiVoiceState.turnMetaData) != null && (str3 = turnMetaData.turnUuid) != null && (((metaAiUserContent = metaAiVoiceState.userContent) != null && metaAiUserContent.caption != null) || ((metaAiBotContent = metaAiVoiceState.botContent) != null && metaAiBotContent.caption != null))) {
                        c4332MLd2.A04.add(str3);
                    }
                    if (r5 instanceof C2549LeX) {
                        C2549LeX c2549LeX = (C2549LeX) r5;
                        c4332MLd2.A01 = c2549LeX;
                        if (c5985Mym.A0N.A02() && c4332MLd2.A06 && c5985Mym.A0I == c4332MLd2 && !c4332MLd2.A05) {
                            c4332MLd2.A05 = true;
                            C5985Mym.A08(c4332MLd2, c5985Mym, c2549LeX);
                        }
                    } else {
                        c4332MLd2.A06 = true;
                    }
                }
                return Unit.INSTANCE;
            case 5:
                C2437Lby c2437Lby = (C2437Lby) obj;
                Aqo aqo = (Aqo) this.A01;
                if (c2437Lby == null) {
                    z13 = false;
                } else {
                    if (c2437Lby.A06 && 18m.A1a(aqo.A09)) {
                        0V3 r6 = aqo.A07;
                        4qB r7 = (4qB) 18k.A0q(r6);
                        FbUserSessionImpl fbUserSessionImpl = aqo.A01;
                        7kS r8 = 4qB.A00(r7);
                        1Dn r9 = 7kU.A0F;
                        FbSharedPreferences fbSharedPreferencesA00 = 7kS.A00(r8);
                        String str10 = fbUserSessionImpl.A00;
                        long jC7Z = fbSharedPreferencesA00.C7Z(1Dn.A02(r9, str10), -1L);
                        Long lValueOf = Long.valueOf(jC7Z);
                        if (jC7Z <= 0) {
                            lValueOf = null;
                        }
                        19I.A0H(aqo.A05);
                        if (lValueOf == null || System.currentTimeMillis() - lValueOf.longValue() > TimeUnit.HOURS.toMillis(3L)) {
                            z14 = true;
                            4qB r10 = (4qB) 18k.A0q(r6);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            5jn r11 = 7kS.A00(4qB.A00(r10)).edit();
                            r11.FOv(1Dn.A02(r9, str10), jCurrentTimeMillis);
                            r11.commit();
                        } else {
                            z14 = false;
                        }
                    } else {
                        z14 = false;
                    }
                    if ((c2437Lby.A06 || !18m.A1a(aqo.A08)) && !z14) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                }
                ((Bwo) this.A00).FjC(z13);
                if (z13 && c2437Lby != null && (numA00 = Aqo.A00(aqo, c2437Lby)) != null) {
                    19I.A0H(aqo.A03);
                    0K2 r12 = 1Nf.A00(aqo.A01).A5Z(18j.A00(1596));
                    C1767LEf c1767LEf = new C1767LEf();
                    c1767LEf.A07("referrer_surface", "message_thread");
                    c1767LEf.A07("quest_id", c2437Lby.A02);
                    c1767LEf.A07("quest_name", c2437Lby.A05);
                    int iIntValue = numA00.intValue();
                    if (iIntValue == 1) {
                        caq = Caq.A01;
                    } else {
                        if (iIntValue != 0) {
                            throw 18k.A1A();
                        }
                        caq = Caq.A02;
                    }
                    c1767LEf.A01(caq, "nux_type");
                    if (r12.isSampled()) {
                        r12.A9z(c1767LEf, "event_data");
                        r12.EAs();
                    }
                }
                return Unit.INSTANCE;
            case 6:
                C2518LdT c2518LdT = (C2518LdT) obj;
                StatusElementModel.StatusActivityElementModel statusActivityElementModel = c2518LdT.A02;
                C1791LFi c1791LFi = (C1791LFi) this.A01;
                CallerContext callerContext = C1791LFi.A0x;
                C2524Lds c2524Lds = c1791LFi.A09;
                if (c2524Lds == null) {
                    AbstractC1600L6t.A1E();
                    throw 0S4.createAndThrow();
                }
                C1791LFi.A0H(c2524Lds, c1791LFi);
                if ((statusActivityElementModel instanceof StatusElementModel.StatusActivityElementModel) && !csz.areEqual(statusActivityElementModel, ((1G5) this.A00).element)) {
                    C1791LFi.A05(c1791LFi, statusActivityElementModel.A06);
                    if (!c1791LFi.A0O || !c2518LdT.A0B) {
                        C1791LFi.A0e(c1791LFi, false);
                    }
                }
                ((1G5) this.A00).element = statusActivityElementModel;
                return Unit.INSTANCE;
            case 7:
                C5843MwR c5843MwR = (C5843MwR) this.A01;
                boolean z15 = c5843MwR.A0S;
                09m r15 = (09m) this.A00;
                if ((obj instanceof C5844MwT) && !z15) {
                    if (!r15.isAdded() || r15.getParentFragmentManager().A1W() || r15.getParentFragmentManager().A0B) {
                        z12 = false;
                    } else {
                        r15.A1O();
                        z12 = true;
                    }
                    if (18l.A1Z(z12)) {
                        c5843MwR.A0S = true;
                    }
                }
                return Unit.INSTANCE;
            case 8:
                5h8 r16 = (55j) obj;
                boolean z16 = r16 instanceof Qt3;
                if (!z16) {
                    str2 = r16 instanceof 5h8 ? "carousel_fetch_fail" : "carousel_fetch_end";
                    if (r16 instanceof 5h8) {
                        StatusViewerViewModel.A03((StatusViewerViewModel) this.A01, r16.A01);
                    }
                    if (z16) {
                        obj8 = ((Qt3) r16).A00;
                        if (!18k.A1X(obj8)) {
                            statusViewerViewModel2 = (StatusViewerViewModel) this.A01;
                            java.util.Map map = statusViewerViewModel2.A0I;
                            map.clear();
                            iterable = (Iterable) obj8;
                            linkedHashMapA0m = Dhg.A0m(Dhq.A0M(iterable));
                            for (Object obj10 : iterable) {
                                linkedHashMapA0m.put(AbstractC1600L6t.A10(((NoteWithUserInfo) obj10).A00), obj10);
                            }
                            map.putAll(linkedHashMapA0m);
                            yoq2 = statusViewerViewModel2.A0O;
                            user = statusViewerViewModel2.A09;
                            if (user == null) {
                                csz.A0x("initialUser");
                            } else {
                                List listA1M = QJb.A1M(iterable);
                                arrayListA02 = 39B.A02(listA1M);
                                it = listA1M.iterator();
                                while (it.hasNext()) {
                                    note = ((NoteWithUserInfo) it.next()).A00;
                                    fbUserSession = statusViewerViewModel2.A00;
                                    if (fbUserSession == null) {
                                        18k.A1I();
                                    } else {
                                        csz.A0n(note);
                                        String strA10 = AbstractC1600L6t.A10(note);
                                        C2518LdT c2518LdTA00 = C5196MjY.A00(fbUserSession, note, null);
                                        Long l = note.A0E;
                                        boolean z17 = note.A0U;
                                        C2451LcI c2451LcI = new C2451LcI();
                                        c2451LcI.A02 = strA10;
                                        c2451LcI.A00 = c2518LdTA00;
                                        c2451LcI.A01 = l;
                                        c2451LcI.A03 = z17;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA02.add(c2451LcI);
                                    }
                                }
                                C2447LcE c2447LcE = new C2447LcE();
                                c2447LcE.A00 = user;
                                c2447LcE.A01 = arrayListA02;
                                AbstractC1602L6v.A1P(yoq2, c2447LcE);
                            }
                            throw 0S4.createAndThrow();
                        }
                    }
                    return Unit.INSTANCE;
                }
                1G5 r17 = (1G5) this.A00;
                Object obj11 = r17.element;
                if (!str2.equals(obj11) && !csz.areEqual(obj11, "carousel_fetch_end")) {
                    r17.element = str2;
                    ((C5326MmW) 19I.A0F(((StatusViewerViewModel) this.A01).A0E)).A0C(str2);
                }
                if (r16 instanceof 5h8) {
                    StatusViewerViewModel.A03((StatusViewerViewModel) this.A01, r16.A01);
                }
                if (z16) {
                    obj8 = ((Qt3) r16).A00;
                    if (!18k.A1X(obj8)) {
                        statusViewerViewModel2 = (StatusViewerViewModel) this.A01;
                        java.util.Map map2 = statusViewerViewModel2.A0I;
                        map2.clear();
                        iterable = (Iterable) obj8;
                        linkedHashMapA0m = Dhg.A0m(Dhq.A0M(iterable));
                        while (r2.hasNext()) {
                            linkedHashMapA0m.put(AbstractC1600L6t.A10(((NoteWithUserInfo) obj10).A00), obj10);
                        }
                        map2.putAll(linkedHashMapA0m);
                        yoq2 = statusViewerViewModel2.A0O;
                        user = statusViewerViewModel2.A09;
                        if (user == null) {
                            csz.A0x("initialUser");
                        } else {
                            List listA1M2 = QJb.A1M(iterable);
                            arrayListA02 = 39B.A02(listA1M2);
                            it = listA1M2.iterator();
                            while (it.hasNext()) {
                                note = ((NoteWithUserInfo) it.next()).A00;
                                fbUserSession = statusViewerViewModel2.A00;
                                if (fbUserSession == null) {
                                    18k.A1I();
                                } else {
                                    csz.A0n(note);
                                    String strA11 = AbstractC1600L6t.A10(note);
                                    C2518LdT c2518LdTA01 = C5196MjY.A00(fbUserSession, note, null);
                                    Long l2 = note.A0E;
                                    boolean z18 = note.A0U;
                                    C2451LcI c2451LcI2 = new C2451LcI();
                                    c2451LcI2.A02 = strA11;
                                    c2451LcI2.A00 = c2518LdTA01;
                                    c2451LcI2.A01 = l2;
                                    c2451LcI2.A03 = z18;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA02.add(c2451LcI2);
                                }
                            }
                            C2447LcE c2447LcE2 = new C2447LcE();
                            c2447LcE2.A00 = user;
                            c2447LcE2.A01 = arrayListA02;
                            AbstractC1602L6v.A1P(yoq2, c2447LcE2);
                        }
                        throw 0S4.createAndThrow();
                    }
                }
                return Unit.INSTANCE;
            case 9:
                Qt3 qt3 = (55j) obj;
                1xf r18 = (1xf) this.A00;
                if (r18.element) {
                    r18.element = false;
                    if (!(qt3 instanceof Qt3) || !((List) qt3.A00).isEmpty()) {
                        statusViewerViewModel = (StatusViewerViewModel) this.A01;
                        statusViewerViewModel.A01 = qt3;
                        if (qt3 instanceof 5h8) {
                            StatusViewerViewModel.A03(statusViewerViewModel, ((5h8) qt3).A01);
                        }
                        z11 = qt3 instanceof Qt3;
                        if (z11 || !((List) qt3.A00).isEmpty()) {
                            listA01 = StatusViewerViewModel.A01(qt3);
                            if (listA01 != null && !listA01.isEmpty()) {
                                StatusViewerViewModel.A05(statusViewerViewModel, listA01, z11);
                                StatusViewerViewModel.A04(statusViewerViewModel, listA01);
                            }
                            StatusViewerViewModel.A02(statusViewerViewModel);
                        } else {
                            statusViewerViewModel.A0A = QJa.A00;
                            statusViewerViewModel.A07 = null;
                            statusViewerViewModel.A0K.clear();
                            statusViewerViewModel.A0J.clear();
                            statusViewerViewModel.A0N.Fpa(C5844MwT.A00);
                        }
                    }
                } else {
                    statusViewerViewModel = (StatusViewerViewModel) this.A01;
                    statusViewerViewModel.A01 = qt3;
                    if (qt3 instanceof 5h8) {
                        StatusViewerViewModel.A03(statusViewerViewModel, ((5h8) qt3).A01);
                    }
                    z11 = qt3 instanceof Qt3;
                    if (z11) {
                        listA01 = StatusViewerViewModel.A01(qt3);
                        if (listA01 != null) {
                            StatusViewerViewModel.A05(statusViewerViewModel, listA01, z11);
                            StatusViewerViewModel.A04(statusViewerViewModel, listA01);
                        }
                        StatusViewerViewModel.A02(statusViewerViewModel);
                    } else {
                        listA01 = StatusViewerViewModel.A01(qt3);
                        if (listA01 != null) {
                            StatusViewerViewModel.A05(statusViewerViewModel, listA01, z11);
                            StatusViewerViewModel.A04(statusViewerViewModel, listA01);
                        }
                        StatusViewerViewModel.A02(statusViewerViewModel);
                    }
                }
                return Unit.INSTANCE;
            case 10:
                if (r35 instanceof NGb) {
                    z10 = ((NGb) r35).$t == 1;
                }
                if (z10) {
                    nGb7 = (NGb) r35;
                    int i2 = nGb7.A01;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        nGb7.A01 = i2 - Integer.MIN_VALUE;
                    } else {
                        nGb7 = new NGb(this, r35, 1);
                    }
                } else {
                    nGb7 = new NGb(this, r35, 1);
                }
                obj2 = nGb7.A05;
                r4 = 1HI.A02;
                int i3 = nGb7.A01;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                Sen sen2 = (Sen) this.A00;
                Object obj12 = ((04J) obj).value;
                boolean z19 = !(obj12 instanceof 04K);
                ArrayList arrayListA0z6 = null;
                C5223Mk2 c5223Mk2 = (C5223Mk2) 19I.A0F(((Jku) this.A01).A01);
                boolean zIsMarkerOn = AbstractC1602L6v.A0n(c5223Mk2.A02).isMarkerOn(755121316);
                if (z19) {
                    if (zIsMarkerOn) {
                        AbstractC1602L6v.A0n(c5223Mk2.A02).markerPoint(755121316, "fetch_locked_stickers_end");
                    }
                    if (obj12 instanceof 04K) {
                        obj12 = null;
                    }
                    63B r19 = (63B) obj12;
                    if (r19 != null && (nuh = (NUH) r19.Cue()) != null && (nugB6T = nuh.B6T()) != null && (nufDO8 = nugB6T.DO8()) != null && (immutableListCQb = nufDO8.CQb()) != null) {
                        arrayListA0z6 = 001.A0z();
                        for (InterfaceC6956Nal interfaceC6956Nal : immutableListCQb) {
                            if (interfaceC6956Nal != null && (nueBmz = interfaceC6956Nal.Bmz()) != null && (strDP6 = nueBmz.DP6()) != null && (uri4 = Uri.parse(strDP6)) != null && (strCn0 = interfaceC6956Nal.Cn0()) != null) {
                                String strValueOf = String.valueOf(interfaceC6956Nal.Cn1());
                                NUD nudAuV = interfaceC6956Nal.AuV();
                                if (nudAuV == null || (strBp2 = nudAuV.Bp2()) == null) {
                                    strBp2 = "";
                                }
                                String strC0s = interfaceC6956Nal.C0s();
                                if (strC0s != null && (strBI6 = interfaceC6956Nal.BI6()) != null) {
                                    C2437Lby c2437Lby2 = new C2437Lby();
                                    c2437Lby2.A02 = strCn0;
                                    c2437Lby2.A00 = strValueOf;
                                    c2437Lby2.A06 = false;
                                    c2437Lby2.A04 = null;
                                    c2437Lby2.A05 = strBp2;
                                    c2437Lby2.A03 = strC0s;
                                    c2437Lby2.A01 = strBI6;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C2390LbD c2390LbD = new C2390LbD();
                                    c2390LbD.A01 = c2437Lby2;
                                    c2390LbD.A00 = uri4;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z6.add(c2390LbD);
                                }
                            }
                        }
                    }
                } else if (zIsMarkerOn) {
                    AbstractC1602L6v.A0n(c5223Mk2.A02).markerPoint(755121316, "fetch_locked_stickers_failed");
                    C5223Mk2.A01(c5223Mk2, (short) 3);
                }
                objA00 = NGb.A00(arrayListA0z6, nGb7, sen2);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 11:
                LithoView lithoView = (LithoView) this.A00;
                AbstractC1734LCd abstractC1734LCd = (AbstractC1734LCd) this.A01;
                lithoView.A11(AbstractC5257Mkj.A03(abstractC1734LCd.requireContext(), abstractC1734LCd.A09(), (NR8) abstractC1734LCd.A00.getValue(), AbstractC1601L6u.A0o(abstractC1734LCd), L7G.A03(abstractC1734LCd, 73)));
                return Unit.INSTANCE;
            case 12:
                if (r35 instanceof NGb) {
                    z9 = ((NGb) r35).$t == 2;
                }
                if (z9) {
                    nGb6 = (NGb) r35;
                    int i4 = nGb6.A01;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        nGb6.A01 = i4 - Integer.MIN_VALUE;
                    } else {
                        nGb6 = new NGb(this, r35, 2);
                    }
                } else {
                    nGb6 = new NGb(this, r35, 2);
                }
                Object obj13 = nGb6.A05;
                r4 = 1HI.A02;
                int i5 = nGb6.A01;
                if (i5 == 0) {
                    04M.A01(obj13);
                    Sen sen3 = (Sen) this.A00;
                    8Jm r110 = (afs) obj;
                    if (r110 instanceof 8Jm) {
                        InterfaceC6782NVd interfaceC6782NVd = (InterfaceC6782NVd) r110.A00;
                        InterfaceC6781NVc interfaceC6781NVcDdE = interfaceC6782NVd.DdE();
                        if (interfaceC6781NVcDdE == null || (interfaceC6863NYgCu6 = interfaceC6781NVcDdE.Cu5()) == null || (interfaceC6780NVbALQ = interfaceC6863NYgCu6.ALQ()) == null || (immutableListDEQ2 = interfaceC6780NVbALQ.DEQ()) == null || (interfaceC6779NVa = (InterfaceC6779NVa) QJb.A10(immutableListDEQ2)) == null || (interfaceC6982NbBBwK = interfaceC6779NVa.BwK()) == null || (uri3 = interfaceC6982NbBBwK.getUri()) == null) {
                            InterfaceC6781NVc interfaceC6781NVcDdE2 = interfaceC6782NVd.DdE();
                            if (interfaceC6781NVcDdE2 == null || (interfaceC6863NYgCu5 = interfaceC6781NVcDdE2.Cu5()) == null || (nvzALL = interfaceC6863NYgCu5.ALL()) == null || (message = nvzALL.getMessage()) == null) {
                                message = "Unknown error";
                            }
                            M4G m4g = new M4G();
                            m4g.A00 = message;
                            obj7 = m4g;
                        } else {
                            String strCsh2 = interfaceC6982NbBBwK.Csh();
                            if (strCsh2 == null) {
                                strCsh2 = "";
                            }
                            String strCuN2 = interfaceC6982NbBBwK.CuN();
                            String str11 = strCuN2 != null ? strCuN2 : "";
                            String strCCB = interfaceC6982NbBBwK.CCB();
                            String strDEr = interfaceC6982NbBBwK.DEr();
                            Integer numValueOf = interfaceC6982NbBBwK.DqG() ? Integer.valueOf(interfaceC6982NbBBwK.getWidth()) : null;
                            Integer numValueOf2 = interfaceC6982NbBBwK.Dm1() ? Integer.valueOf(interfaceC6982NbBBwK.getHeight()) : null;
                            U8z u8zBly2 = interfaceC6982NbBBwK.Bly();
                            String strName = u8zBly2 != null ? u8zBly2.name() : null;
                            M4H m4h = new M4H();
                            m4h.A03 = uri3;
                            m4h.A05 = strCsh2;
                            m4h.A06 = str11;
                            m4h.A04 = strCCB;
                            m4h.A07 = strDEr;
                            m4h.A01 = numValueOf;
                            m4h.A00 = numValueOf2;
                            m4h.A02 = strName;
                            obj7 = m4h;
                        }
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r110 = AbstractC1600L6t.A0e(obj7);
                    } else if (!(r110 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    if (r110 instanceof 8Jm) {
                        obj6 = r110.A00;
                    } else {
                        if (!(r110 instanceof M4F)) {
                            throw 18k.A1A();
                        }
                        String strValueOf2 = String.valueOf(((M4F) r110).A00);
                        M4G m4g2 = new M4G();
                        m4g2.A00 = strValueOf2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj6 = m4g2;
                    }
                    objA00 = NGb.A00(obj6, nGb6, sen3);
                    if (objA00 == r4) {
                        return r4;
                    }
                } else {
                    if (i5 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj13);
                }
                return Unit.INSTANCE;
            case 13:
                NRA nra = (NRA) obj;
                if (nra instanceof N1D) {
                    AbstractC1712LBe abstractC1712LBe = (AbstractC1712LBe) this.A01;
                    float f = ((N1D) nra).A01;
                    AbstractC4520MSx abstractC4520MSx = ((C5338Mmi) ((Fuk) this.A00).getValue()).A08;
                    RadialGradient radialGradient = AbstractC1712LBe.A0R;
                    csz.A0o(abstractC4520MSx);
                    if (!AbstractC4520MSx.A00(abstractC4520MSx)) {
                        z8 = abstractC4520MSx.equals(M4Z.A00) ? false : true;
                    }
                    float fMin = z8 ? 0.0f : (Math.min(Math.max((f - 0.7f) / 0.3f, 0.0f), 1.0f) * 1.0f) + 0.3f;
                    abstractC1712LBe.A06 = (int) (Math.min(Math.max(fMin, 0.0f), 0.5f) * 255.0f);
                    abstractC1712LBe.A04 = Math.min(Math.max(fMin + 1.0f, 1.0f), 1.5f);
                    abstractC1712LBe.invalidate();
                }
                return Unit.INSTANCE;
            case 14:
                3CK r20 = 1GE.A00;
                objA01 = 1G9.A00(r35, 1vc.A00, new NIC(obj, this.A00, this.A01, null, 48));
                if (objA01 == 1HI.A02) {
                    return objA01;
                }
                return Unit.INSTANCE;
            case 15:
                if (r35 instanceof NGb) {
                    z7 = ((NGb) r35).$t == 6;
                }
                if (z7) {
                    nGb5 = (NGb) r35;
                    int i6 = nGb5.A01;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        nGb5.A01 = i6 - Integer.MIN_VALUE;
                    } else {
                        nGb5 = new NGb(this, r35, 6);
                    }
                } else {
                    nGb5 = new NGb(this, r35, 6);
                }
                obj2 = nGb5.A05;
                r4 = 1HI.A02;
                int i7 = nGb5.A01;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                sen = (Sen) this.A01;
                r13 = (afs) obj;
                if (r13 instanceof M4F) {
                    ImagineError imagineError = (ImagineError) ((M4F) r13).A00;
                    csz.A0n(imagineError);
                    C3961M6f c3961M6f = new C3961M6f();
                    c3961M6f.A00 = imagineError;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A03 = Collections.singletonList(c3961M6f);
                } else {
                    if (!(r13 instanceof 8Jm)) {
                        throw 18k.A1A();
                    }
                    PromptSummaryData promptSummaryData = (PromptSummaryData) this.A00;
                    Object obj14 = r13.A00;
                    if (promptSummaryData != null) {
                        Iterable iterable2 = (Iterable) obj14;
                        A04 = 39B.A02(iterable2);
                        Iterator it3 = iterable2.iterator();
                        while (it3.hasNext()) {
                            A04.add(ImagineGeneratedMedia.A00(promptSummaryData, (ImagineGeneratedMedia) it3.next(), null, null, null, null, null, 8386559));
                        }
                    } else {
                        A04 = obj14;
                    }
                    List list5 = (List) A04;
                    A03 = 39B.A02(list5);
                    Iterator it4 = list5.iterator();
                    while (it4.hasNext()) {
                        A03.add(new C3962M6g((ImagineGeneratedMedia) it4.next()));
                    }
                }
                objA00 = NGb.A00(A03, nGb5, sen);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 16:
                if (r35 instanceof NGb) {
                    z6 = ((NGb) r35).$t == 7;
                }
                if (z6) {
                    nGb5 = (NGb) r35;
                    int i8 = nGb5.A01;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        nGb5.A01 = i8 - Integer.MIN_VALUE;
                    } else {
                        nGb5 = new NGb(this, r35, 7);
                    }
                } else {
                    nGb5 = new NGb(this, r35, 7);
                }
                obj2 = nGb5.A05;
                r4 = 1HI.A02;
                int i9 = nGb5.A01;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                sen = (Sen) this.A01;
                r13 = (afs) obj;
                if (r13 instanceof M4F) {
                    ImagineError imagineError2 = (ImagineError) ((M4F) r13).A00;
                    csz.A0n(imagineError2);
                    C3961M6f c3961M6f2 = new C3961M6f();
                    c3961M6f2.A00 = imagineError2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A03 = Collections.singletonList(c3961M6f2);
                } else {
                    if (!(r13 instanceof 8Jm)) {
                        throw 18k.A1A();
                    }
                    PromptSummaryData promptSummaryData2 = (PromptSummaryData) this.A00;
                    Object obj15 = r13.A00;
                    if (promptSummaryData2 != null) {
                        Iterable iterable3 = (Iterable) obj15;
                        A02 = 39B.A02(iterable3);
                        Iterator it5 = iterable3.iterator();
                        while (it5.hasNext()) {
                            A02.add(ImagineGeneratedMedia.A00(promptSummaryData2, (ImagineGeneratedMedia) it5.next(), null, null, null, null, null, 8386559));
                        }
                    } else {
                        A02 = obj15;
                    }
                    List list6 = (List) A02;
                    A03 = 39B.A02(list6);
                    Iterator it6 = list6.iterator();
                    while (it6.hasNext()) {
                        A03.add(new C3962M6g((ImagineGeneratedMedia) it6.next()));
                    }
                }
                objA00 = NGb.A00(A03, nGb5, sen);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 17:
                fumVar = (fum) this.A00;
                yoq = ((C1745LCx) this.A01).A0F;
                fumVar.invoke(yoq.getValue(), obj);
                return Unit.INSTANCE;
            case 18:
                fumVar = (fum) this.A00;
                yoq = ((C1744LCw) this.A01).A0N;
                fumVar.invoke(yoq.getValue(), obj);
                return Unit.INSTANCE;
            case 19:
                NRX nrx = (NRX) obj;
                ImagineEditCanvasRepository imagineEditCanvasRepository = ((C1744LCw) this.A01).A03;
                ImagineGeneratedMedia imagineGeneratedMedia = ((C5140Mhf) this.A00).A02;
                imagineEditCanvasRepository.A08(nrx, imagineGeneratedMedia != null ? imagineGeneratedMedia.A08 : null);
                return Unit.INSTANCE;
            case 20:
                fumVar = (fum) this.A00;
                yoq = ((LCo) this.A01).A0E;
                fumVar.invoke(yoq.getValue(), obj);
                return Unit.INSTANCE;
            case 21:
                if (r35 instanceof NGb) {
                    z5 = ((NGb) r35).$t == 9;
                }
                if (z5) {
                    nGb4 = (NGb) r35;
                    int i10 = nGb4.A01;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        nGb4.A01 = i10 - Integer.MIN_VALUE;
                    } else {
                        nGb4 = new NGb(this, r35, 9);
                    }
                } else {
                    nGb4 = new NGb(this, r35, 9);
                }
                obj2 = nGb4.A05;
                r4 = 1HI.A02;
                int i11 = nGb4.A01;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                Sen sen4 = (Sen) this.A00;
                afs afsVar = (afs) obj;
                if (afsVar instanceof 8Jm) {
                    NWZ nwz = (NWZ) HqD.A0n(afsVar);
                    if (nwz != null && (nz2Dcu = nwz.Dcu()) != null) {
                        ImmutableList immutableListCyr = nz2Dcu.Cyr();
                        ArrayList arrayListA03 = 39B.A02(immutableListCyr);
                        Iterator it7 = immutableListCyr.iterator();
                        while (it7.hasNext()) {
                            InterfaceC6947Nac interfaceC6947NacAFx = ((NWY) it7.next()).AFx();
                            InterfaceC6807NWc interfaceC6807NWcCld = interfaceC6947NacAFx.Cld();
                            if (interfaceC6807NWcCld == null || (immutableListBZF2 = interfaceC6807NWcCld.BZF()) == null) {
                                arrayListA0z5 = QJa.A00;
                            } else {
                                arrayListA0z5 = 001.A0z();
                                Iterator it8 = immutableListBZF2.iterator();
                                while (it8.hasNext()) {
                                    InterfaceC6805NWa interfaceC6805NWaCQF = ((InterfaceC6806NWb) it8.next()).CQF();
                                    if (interfaceC6805NWaCQF != null) {
                                        arrayListA0z5.add(AbstractC5342Mmm.A01(interfaceC6805NWaCQF.AFv()));
                                    }
                                }
                            }
                            EnumC4208MGa enumC4208MGaA00 = EnumC4208MGa.A00(interfaceC6947NacAFx.getId());
                            String id = interfaceC6947NacAFx.getId();
                            if (id == null) {
                                id = "";
                            }
                            String strDJW = interfaceC6947NacAFx.DJW();
                            if (strDJW == null) {
                                strDJW = "";
                            }
                            String strValueOf3 = String.valueOf(interfaceC6947NacAFx.DC3());
                            try {
                                mbzValueOf = MBZ.valueOf(Dhg.A0i(strValueOf3));
                            } catch (IllegalArgumentException e) {
                                0sS.A0N("ImagineCanvasResponse", e, 0SF.A0b("Invalid layout type: ", strValueOf3));
                                mbzValueOf = MBZ.IMAGE_WITH_TEXT;
                            }
                            String strValueOf4 = String.valueOf(interfaceC6947NacAFx.Cyl());
                            try {
                                String strA0i = Dhg.A0i(strValueOf4);
                                if (strA0i.equals("H_SCROLL")) {
                                    num = 0Rv.A00;
                                } else {
                                    if (!strA0i.equals("V_SCROLL")) {
                                        throw 001.A0O(strA0i);
                                    }
                                    num = 0Rv.A01;
                                }
                            } catch (IllegalArgumentException e2) {
                                0sS.A0N("ImagineCanvasResponse", e2, 0SF.A0b("Invalid layout type: ", strValueOf4));
                                num = null;
                            }
                            csz.A0i(mbzValueOf);
                            C4447MPw c4447MPw = new C4447MPw();
                            c4447MPw.A02 = enumC4208MGaA00;
                            c4447MPw.A04 = id;
                            c4447MPw.A06 = strDJW;
                            c4447MPw.A05 = null;
                            c4447MPw.A00 = -1;
                            c4447MPw.A01 = mbzValueOf;
                            c4447MPw.A03 = num;
                            c4447MPw.A07 = arrayListA0z5;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA03.add(c4447MPw);
                            break;
                        }
                        NZ2 nz2Dcu2 = nwz.Dcu();
                        NZ1 nz1CoE = nz2Dcu2 != null ? nz2Dcu2.CoE() : null;
                        if (!arrayListA03.isEmpty()) {
                            if (nz1CoE == null || !nz1CoE.CoF()) {
                                N4J n4j = new N4J();
                                n4j.A00 = arrayListA03;
                                obj5 = n4j;
                            } else {
                                bsq bsqVar = ImagineCanvasNetworkService.A0A;
                                C3916M4g c3916M4g = C3916M4g.A00;
                                if (18k.A1Y(1B2.A06(), 72343127758746926L)) {
                                    int iCoG = nz1CoE.CoG();
                                    N4L n4l = new N4L();
                                    n4l.A01 = arrayListA03;
                                    n4l.A00 = iCoG;
                                    obj5 = n4l;
                                } else {
                                    N4J n4j2 = new N4J();
                                    n4j2.A00 = arrayListA03;
                                    obj5 = n4j2;
                                }
                            }
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj4 = obj5;
                        }
                    }
                    objA00 = NGb.A00(obj4, nGb4, sen4);
                    if (objA00 == r4) {
                        return r4;
                    }
                    return Unit.INSTANCE;
                }
                if (!(afsVar instanceof M4F)) {
                    throw 18k.A1A();
                }
                obj4 = N4N.A00;
                objA00 = NGb.A00(obj4, nGb4, sen4);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 22:
                if (r35 instanceof NGb) {
                    z4 = ((NGb) r35).$t == 16;
                }
                if (z4) {
                    nGb3 = (NGb) r35;
                    int i12 = nGb3.A01;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        nGb3.A01 = i12 - Integer.MIN_VALUE;
                    } else {
                        nGb3 = new NGb(this, r35, 16);
                    }
                } else {
                    nGb3 = new NGb(this, r35, 16);
                }
                obj2 = nGb3.A05;
                r4 = 1HI.A02;
                int i13 = nGb3.A01;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                KHP khp = (KHP) obj;
                objA00 = NGb.A00(khp.A01 != null ? N4T.A00 : ImagineNetworkService.A02((InterfaceC6824NWt) ((4YK) khp.A00.Cue())), nGb3, (Sen) this.A00);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 23:
                if (r35 instanceof NGb) {
                    z3 = ((NGb) r35).$t == 17;
                }
                if (z3) {
                    nGb2 = (NGb) r35;
                    int i14 = nGb2.A01;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        nGb2.A01 = i14 - Integer.MIN_VALUE;
                    } else {
                        nGb2 = new NGb(this, r35, 17);
                    }
                } else {
                    nGb2 = new NGb(this, r35, 17);
                }
                obj2 = nGb2.A05;
                r4 = 1HI.A02;
                int i15 = nGb2.A01;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                Sen sen5 = (Sen) this.A00;
                afs afsVar2 = (afs) obj;
                if (afsVar2 instanceof 8Jm) {
                    objA02 = ImagineNetworkService.A02((InterfaceC6824NWt) HqD.A0n(afsVar2));
                } else {
                    if (!(afsVar2 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    objA02 = N4T.A00;
                }
                objA00 = NGb.A00(objA02, nGb2, sen5);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 24:
                if (r35 instanceof NGb) {
                    z = ((NGb) r35).$t == 23;
                }
                if (z) {
                    nGb = (NGb) r35;
                    int i16 = nGb.A01;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        nGb.A01 = i16 - Integer.MIN_VALUE;
                    } else {
                        nGb = new NGb(this, r35, 23);
                    }
                } else {
                    nGb = new NGb(this, r35, 23);
                }
                obj2 = nGb.A05;
                r4 = 1HI.A02;
                int i17 = nGb.A01;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                Sen sen6 = (Sen) this.A00;
                8Jm r111 = (afs) obj;
                if (r111 instanceof 8Jm) {
                    NXX nxxDdA = ((NXY) r111.A00).DdA();
                    if (nxxDdA == null || (nxwCuB = nxxDdA.CuB()) == null || (nxvALX = nxwCuB.ALX()) == null || (nxuBFx = nxvALX.BFx()) == null || (immutableListBZF = nxuBFx.BZF()) == null) {
                        arrayListA0z = null;
                        arrayListA0z2 = null;
                        arrayListA0z3 = null;
                        str = null;
                        strCuN = null;
                    } else {
                        DPY dpyA0V = 18l.A0V(immutableListBZF);
                        String strC2M2 = null;
                        arrayListA0z = null;
                        arrayListA0z2 = null;
                        arrayListA0z3 = null;
                        str = null;
                        strCuN = null;
                        while (dpyA0V.hasNext()) {
                            NZB nzbCQP = ((NXT) dpyA0V.next()).CQP();
                            if (nzbCQP != null) {
                                int iA0L = Dhi.A0L(nzbCQP.DMh());
                                String str12 = "";
                                if (iA0L == 1) {
                                    NZA nzaBMA4 = nzbCQP.BMA();
                                    if (nzaBMA4 == null || (nz9CuA = nzaBMA4.CuA()) == null || (immutableListDEQ = nz9CuA.DEQ()) == null) {
                                        arrayListA0z4 = QJa.A00;
                                    } else {
                                        arrayListA0z4 = 001.A0z();
                                        for (NXS nxs : immutableListDEQ) {
                                            InterfaceC6961Naq interfaceC6961NaqBwN = nxs.BwN();
                                            if (interfaceC6961NaqBwN != null && (uri = interfaceC6961NaqBwN.getUri()) != null && uri.length() > 0) {
                                                NZA nzaBMA5 = nzbCQP.BMA();
                                                if (nzaBMA5 == null || (nz9CuA2 = nzaBMA5.CuA()) == null || (r0 = nz9CuA2.DEO()) == null || (string = r0.toString()) == null) {
                                                    string = "";
                                                }
                                                InterfaceC6961Naq interfaceC6961NaqBwN2 = nxs.BwN();
                                                if (interfaceC6961NaqBwN2 == null || (uri2 = interfaceC6961NaqBwN2.getUri()) == null) {
                                                    uri2 = "";
                                                }
                                                InterfaceC6961Naq interfaceC6961NaqBwN3 = nxs.BwN();
                                                String strName2 = (interfaceC6961NaqBwN3 == null || (u8zBly = interfaceC6961NaqBwN3.Bly()) == null) ? null : u8zBly.name();
                                                InterfaceC6961Naq interfaceC6961NaqBwN4 = nxs.BwN();
                                                String strCCB2 = interfaceC6961NaqBwN4 != null ? interfaceC6961NaqBwN4.CCB() : null;
                                                InterfaceC6961Naq interfaceC6961NaqBwN5 = nxs.BwN();
                                                String strDEr2 = interfaceC6961NaqBwN5 != null ? interfaceC6961NaqBwN5.DEr() : null;
                                                InterfaceC6961Naq interfaceC6961NaqBwN6 = nxs.BwN();
                                                Integer numA0v = interfaceC6961NaqBwN6 != null ? 7Br.A0v(interfaceC6961NaqBwN6.getWidth()) : null;
                                                InterfaceC6961Naq interfaceC6961NaqBwN7 = nxs.BwN();
                                                Integer numA0v2 = interfaceC6961NaqBwN7 != null ? 7Br.A0v(interfaceC6961NaqBwN7.getHeight()) : null;
                                                if (!MUL.A00(strName2, 18m.A0k(AbstractC1600L6t.A0V(((ThreadPromptSheetAIRepository) this.A01).A00), 72903848630223187L)) && !QJX.A1F(uri2, "stp=dst-mp4")) {
                                                    z2 = QJX.A1F(uri2, ".mp4");
                                                }
                                                M7D m7d = new M7D();
                                                m7d.A05 = uri2;
                                                m7d.A03 = string;
                                                m7d.A02 = strCCB2;
                                                m7d.A04 = strDEr2;
                                                m7d.A01 = numA0v;
                                                m7d.A00 = numA0v2;
                                                m7d.A06 = z2;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                arrayListA0z4.add(m7d);
                                            }
                                        }
                                    }
                                    if (arrayListA0z2 == null) {
                                        arrayListA0z2 = 001.A0z();
                                    }
                                    if (!arrayListA0z4.isEmpty()) {
                                        arrayListA0z2.addAll(arrayListA0z4);
                                    }
                                } else if (iA0L == 2) {
                                    int length = strC2M2 != null ? strC2M2.length() : -1;
                                    NZA nzaBMA6 = nzbCQP.BMA();
                                    if (nzaBMA6 == null || (interfaceC6950NafClJ6 = nzaBMA6.ClJ()) == null || (strC2M = interfaceC6950NafClJ6.C2M()) == null) {
                                        strC2M = "";
                                    }
                                    if (length < strC2M.length() && ((nzaBMA3 = nzbCQP.BMA()) == null || (interfaceC6950NafClJ5 = nzaBMA3.ClJ()) == null || (strC2M2 = interfaceC6950NafClJ5.C2M()) == null)) {
                                        strC2M2 = "";
                                    }
                                    if (strCuN == null && ((nzaBMA2 = nzbCQP.BMA()) == null || (interfaceC6950NafClJ4 = nzaBMA2.ClJ()) == null || (strCuN = interfaceC6950NafClJ4.CuN()) == null)) {
                                        strCuN = "";
                                    }
                                    if (str == null) {
                                        NZA nzaBMA7 = nzbCQP.BMA();
                                        if (nzaBMA7 != null && (interfaceC6950NafClJ3 = nzaBMA7.ClJ()) != null && (strCsh = interfaceC6950NafClJ3.Csh()) != null) {
                                            str12 = strCsh;
                                        }
                                        str = str12;
                                    }
                                } else if (iA0L == 3) {
                                    NZA nzaBMA8 = nzbCQP.BMA();
                                    if (nzaBMA8 != null && (interfaceC6950NafClJ2 = nzaBMA8.ClJ()) != null) {
                                        gbB gbbAua = interfaceC6950NafClJ2.Aua();
                                        Integer numA03 = gbbAua != null ? ThreadPromptSheetAIRepository.A03(gbbAua) : 0Rv.A00;
                                        if (arrayListA0z == null) {
                                            arrayListA0z = 001.A0z();
                                        }
                                        String strC2M3 = interfaceC6950NafClJ2.C2M();
                                        if (strC2M3 == null) {
                                            strC2M3 = "";
                                        }
                                        String message2 = interfaceC6950NafClJ2.getMessage();
                                        if (message2 == null) {
                                            message2 = "";
                                        }
                                        7HS r21 = ThreadPromptSheetAIRepository.A01(numA03);
                                        MGY mgyA02 = ThreadPromptSheetAIRepository.A02(numA03);
                                        Integer num2 = 0Rv.A01;
                                        M7C m7c = new M7C();
                                        m7c.A04 = strC2M3;
                                        m7c.A05 = message2;
                                        m7c.A02 = numA03;
                                        m7c.A00 = r21;
                                        m7c.A01 = mgyA02;
                                        m7c.A03 = num2;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0z.add(m7c);
                                    }
                                } else if (iA0L == 4 && (nzaBMA = nzbCQP.BMA()) != null && (interfaceC6950NafClJ = nzaBMA.ClJ()) != null) {
                                    gbB gbbAua2 = interfaceC6950NafClJ.Aua();
                                    Integer numA04 = gbbAua2 != null ? ThreadPromptSheetAIRepository.A03(gbbAua2) : 0Rv.A00;
                                    if (arrayListA0z3 == null) {
                                        arrayListA0z3 = 001.A0z();
                                    }
                                    String strC2M4 = interfaceC6950NafClJ.C2M();
                                    if (strC2M4 == null) {
                                        strC2M4 = "";
                                    }
                                    String message3 = interfaceC6950NafClJ.getMessage();
                                    if (message3 == null) {
                                        message3 = "";
                                    }
                                    7HS r22 = ThreadPromptSheetAIRepository.A01(numA04);
                                    MGY mgyA03 = ThreadPromptSheetAIRepository.A02(numA04);
                                    Integer num3 = 0Rv.A0C;
                                    M7C m7c2 = new M7C();
                                    m7c2.A04 = strC2M4;
                                    m7c2.A05 = message3;
                                    m7c2.A02 = numA04;
                                    m7c2.A00 = r22;
                                    m7c2.A01 = mgyA03;
                                    m7c2.A03 = num3;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z3.add(m7c2);
                                }
                            }
                        }
                        if (strC2M2 != null) {
                            c4376MNd = new C4376MNd();
                            c4376MNd.A00 = strC2M2;
                            c4376MNd.A01 = false;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        C5143Mhi c5143Mhi = new C5143Mhi(c4376MNd, str, strCuN, arrayListA0z, arrayListA0z2, arrayListA0z3);
                        M7I m7i = new M7I();
                        m7i.A00 = c5143Mhi;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r111 = AbstractC1600L6t.A0e(m7i);
                    }
                    c4376MNd = null;
                    C5143Mhi c5143Mhi2 = new C5143Mhi(c4376MNd, str, strCuN, arrayListA0z, arrayListA0z2, arrayListA0z3);
                    M7I m7i2 = new M7I();
                    m7i2.A00 = c5143Mhi2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r111 = AbstractC1600L6t.A0e(m7i2);
                } else if (!(r111 instanceof M4F)) {
                    throw 18k.A1A();
                }
                if (r111 instanceof 8Jm) {
                    obj3 = r111.A00;
                } else {
                    if (!(r111 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    MJA mja = (MJA) ((M4F) r111).A00;
                    if (mja instanceof C4016M8n) {
                        runtimeException = ((C4016M8n) mja).A00;
                        if (runtimeException == null) {
                            runtimeException = new RuntimeException("GraphQL failure");
                        }
                    } else if (csz.areEqual(mja, C4017M8o.A00)) {
                        runtimeException = new RuntimeException("Invalid GraphQL response");
                    } else {
                        if (mja != null) {
                            throw 18k.A1A();
                        }
                        runtimeException = new RuntimeException("Unknown GraphQL error");
                    }
                    M7H m7h = new M7H();
                    m7h.A00 = runtimeException;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj3 = m7h;
                }
                objA00 = NGb.A00(obj3, nGb, sen6);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 25:
                String str13 = (String) obj;
                if (str13 != null) {
                    1G5 r23 = (1G5) this.A00;
                    DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = (DeterministicThreadAIAskMetaAiViewModel) this.A01;
                    r23.element = str13;
                    Yoq yoq4 = deterministicThreadAIAskMetaAiViewModel.A06;
                    do {
                        value = yoq4.getValue();
                        m76 = new M76();
                        m76.A00 = str13;
                    } while (!C4754Mb6.A00((C4754Mb6) value, m76, value, yoq4));
                }
                return Unit.INSTANCE;
            case 26:
                ((Function1) this.A00).invoke(((Fragment) this.A01).requireContext().getString(((C5331Mmb) obj).A0F ? 2132024088 : 2132024073));
                return Unit.INSTANCE;
            default:
                C4804Mbv c4804Mbv = (C4804Mbv) obj;
                List<C4767MbK> list7 = c4804Mbv.A04;
                C5114MhE c5114MhE = c4804Mbv.A00;
                if (!list7.isEmpty()) {
                    WriteWithAICreationViewModel writeWithAICreationViewModel = (WriteWithAICreationViewModel) this.A01;
                    InterfaceC6719NSn interfaceC6719NSn = (InterfaceC6719NSn) this.A00;
                    ArrayList arrayListA04 = 39B.A02(list7);
                    for (C4767MbK c4767MbK : list7) {
                        int i18 = c4767MbK.A00;
                        C4768MbL c4768MbL = c4767MbK.A01;
                        C6225N7d c6225N7d = new C6225N7d();
                        c6225N7d.A00 = i18;
                        c6225N7d.A01 = c4768MbL;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA04.add(c6225N7d);
                    }
                    WriteWithAICreationViewModel.A07(writeWithAICreationViewModel, interfaceC6719NSn, c4804Mbv.A01, c4804Mbv.A02, c4804Mbv.A03, null, arrayListA04, true, true, false);
                }
                WriteWithAICreationViewModel.A04((WriteWithAICreationViewModel) this.A01, c5114MhE);
                return Unit.INSTANCE;
        }
    }
}
