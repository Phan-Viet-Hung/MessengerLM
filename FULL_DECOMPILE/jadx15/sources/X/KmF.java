package X;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.aibot.memory.model.MemoryData;
import com.facebook.messaging.aibot.plugins.tab.tabcontent.newthread.MetaAiNewThreadTabToolbarButtonImplementation;
import com.facebook.messaging.aibot.threading.chats.folders.FolderPickerBottomSheetFragment;
import com.facebook.messaging.aibot.threading.search.data.SearchResultItem;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.messaging.media.prefetch.source.MediaPrefetchRequestSource;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.photobucket.plugins.threadsettingsrow.impl.ThreadSettingsPhotoBucketMomentsRow;
import com.facebook.messaging.quicksnap.repository.threadkey.MsgrQuicksnapThreadkeyRepositoryImpl;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KmF extends Vuw implements fum {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmF(Object obj, int i) {
        super(2);
        this.$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, Object obj2, KmF kmF) {
        csz.A0n(obj);
        csz.A0o(obj2);
        return kmF.A00;
    }

    public static fum A01(2Gk r1, Object obj, int i) {
        fum fumVarA02 = 2Vi.A02(r1, new KmF(obj, i));
        r1.A07();
        return fumVarA02;
    }

    public static KmF A02(Object obj, int i) {
        return new KmF(obj, i);
    }

    public static void A03(View view, MigColorScheme migColorScheme, Object obj, List list, int i) {
        PopupWindow popupWindowA00 = new H7i(new KIq(obj, i), migColorScheme, list).A00(view);
        csz.A0o(view);
        UOy.A00(view, popupWindowA00, new KmF(view, 12));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:182:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:184:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:215:0x0818  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0S4, 0Up {
        Iuz c3338LrS;
        MessengerStoryViewerLoggerData messengerStoryViewerLoggerData;
        2JS r46;
        2IP r5;
        int i;
        2JR r47;
        Iok iok;
        Iok iok2;
        ArrayList arrayListA02;
        JoU joU;
        5KX r4;
        long j;
        fum fumVar;
        Object value;
        Iqk iqk;
        switch (this.$t) {
            case 0:
                Fv5.A1X((7tO) 18n.A0Q(((1PS) this.A00).A0B, 49334), 001.A1V(obj) ? 2132024357 : 2132024444);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                2Gk r1 = (2Gk) obj;
                csz.A0q(r1, 0);
                IzO izO = (IzO) this.A00;
                JSJ jsj = izO.A03;
                CZ8 cz8 = jsj.A00;
                MigColorScheme migColorScheme = izO.A04;
                1cf r6 = new 1cf();
                r6.A01 = false;
                Boolean bool = true;
                r6.A00 = bool;
                Object objFZH = migColorScheme.FZH(r6.A00());
                csz.A0a(objFZH);
                boolean zA1V = 001.A1V(objFZH);
                r1.A08(-694516369);
                try {
                    KlE klE = new KlE(0, cz8, izO, zA1V);
                    Object[] objArr = 1OA.A00;
                    2Vu r23 = Fv5.A0I(r1, klE, objArr);
                    r1.A08(-694516368);
                    2Vu r22 = HqK.A02(r1, objArr, 3);
                    Cp2 cp2 = cz8 == null ? new Cp2(r23, r22) : null;
                    TGA tga = new TGA(r22, 2);
                    AVM avm = new AVM();
                    20X r2 = 1Rt.A02;
                    1Rt r36 = 2H1.A08(2H1.A0R(2QL.A0U(r2, (bool.equals(jsj.A01) || r22.getValue() != JDx.A04) ? 2ZX.A03 : 2ZX.A02), 1S9.A06(2J6.A0Z())), 100.0f);
                    ArrayList arrayListA0z = 001.A0z();
                    CZ8 cz9 = (CZ8) r23.getValue();
                    boolean zA1O = 18m.A1O(r22.getValue(), JDx.A04);
                    if (jsj instanceof Izx) {
                        r46 = 2JS.A04;
                        ArrayList arrayListA0z2 = 001.A0z();
                        arrayListA0z2.add(IzO.A03(r1, izO, cz9, zA1O));
                        2Qm r8 = Fv3.A0j(r1);
                        r8.A2T(jsj.A03);
                        r8.A2D();
                        r8.A2Q((5Dq) (zA1O ? 2QF.A0E : cz9 == CZ8.A03 ? 4OB.A0D : 4OB.A04));
                        r8.A25();
                        r8.A2J(2);
                        Fv5.A1M(r8, 2QH.A07);
                        Fv5.A1K(r8, 2QH.A08);
                        r8.A2S(migColorScheme);
                        if (!zA1O) {
                            r8.A2I(20.0f);
                            r8.A01.A0B = migColorScheme.FZ9(cz9 == CZ8.A03 ? 2QF.A04 : 2QF.A0I);
                        }
                        Fv7.A1Q(r8, arrayListA0z2);
                        r5 = new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, r46, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                    } else {
                        if (!(jsj instanceof Izw)) {
                            throw 18k.A1A();
                        }
                        r46 = 2JS.A04;
                        ArrayList arrayListA0z3 = 001.A0z();
                        arrayListA0z3.add(IzO.A03(r1, izO, cz9, zA1O));
                        List<IqM> list = jsj.A07;
                        if (list != null) {
                            Integer num = cz9.ordinal() == 1 ? 0Rv.A00 : 0Rv.A01;
                            1Rt r25 = Fv9.A0O(r2, 2QH.A05);
                            2JR r31 = 2JR.A08;
                            ArrayList arrayListA0z4 = 001.A0z();
                            for (IqM iqM : list) {
                                boolean z = !iqM.A05;
                                1iX r9 = iqM.A01;
                                String str = iqM.A03;
                                FbUserSession fbUserSession = izO.A01;
                                Jyd jyd = iqM.A02;
                                6QY r48 = new 6QY(fbUserSession, r9, 20Y.A0S(r2, jyd != null ? jyd.A00 : null), migColorScheme, num, str, z);
                                1Rt r42 = Km1.A00(2H1.A0H(r2, Fv8.A0n()), iqM, 4);
                                ArrayList arrayListA0w = 18l.A0w(r48);
                                2Qm r10 = Fv3.A0i(r1.A0D, iqM.A04, 0);
                                r10.A2B();
                                r10.A2Q(zA1O ? 2QF.A0E : cz9 == CZ8.A03 ? 2QF.A0I : 2QF.A04);
                                r10.A25();
                                r10.A2J(1);
                                Fv5.A1M(r10, 2QH.A07);
                                r10.A2S(migColorScheme);
                                Fv7.A1Q(r10, arrayListA0w);
                                arrayListA0z4.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r46, (2JR) null, (5tT) null, (String) null, arrayListA0w, false));
                            }
                            arrayListA0z3.add(new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r31, (5tT) null, (String) null, arrayListA0z4, false));
                        }
                        r5 = new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, r46, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                    }
                    arrayListA0z.add(r5);
                    2IP r16 = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    1Nv r7 = new 1Nv();
                    1PS r11 = r1.A0D;
                    r16.measure(r11, 0, 0, r7, true);
                    int i2 = r7.A00;
                    String str2 = jsj.A03;
                    if (str2 != null) {
                        i = str2.length() <= 0 ? 0 : 50;
                    }
                    float f = i2 + i;
                    int i3 = Fv5.A0A(r11).widthPixels;
                    float f2 = izO.A00;
                    int i4 = (int) (i3 * f2);
                    if (i4 < 1) {
                        i4 = 1;
                    }
                    float f3 = f / i4;
                    r1.A08(-694516367);
                    2KB r12 = (1Jx) 2Gp.A00(r1, new NMR(tga, r1, cp2, izO, avm, f3, 2), new Object[]{Float.valueOf(f2)});
                    r1.A07();
                    Object value2 = r22.getValue();
                    if (value2 == JDx.A03) {
                        2KG r13 = 2KB.A04(r11);
                        Fv4.A18(r13, migColorScheme);
                        r13.A26(4HX.A0I().A0B(1i4.A02, 4OB.A02.BSx()));
                        r13.A0f(180.0f);
                        r13.A0S(180.0f);
                        r13.A0i(62.0f);
                        r13.A0B();
                        r12 = r13.A00;
                        csz.A0a(r12);
                    } else if (value2 == JDx.A02 || bool.equals(jsj.A01)) {
                        8f2 r14 = 8f0.A05(r11);
                        r14.A28(IzO.A05);
                        r14.A24(09E.A04(jsj.A04));
                        r14.A25(new 8ue(tga));
                        r14.A0S(120.0f);
                        r14.A0f(120.0f);
                        2Qr r15 = HqC.A0K();
                        r15.A0R = new AXU(true);
                        ANS.A1A(r14, r15);
                        r14.A1u(false);
                        r14.A0B();
                        8f0 r17 = r14.A00;
                        csz.A0a(r17);
                        r12 = new 2IP(bool.equals(jsj.A01) ? 2H1.A0N(2H1.A08(r2, 100.0f), 1S9.A05(64.0f)) : Fv5.A0T(r2, 100.0f), (1S9) null, (1S9) null, (2JS) null, r46, 2JR.A03, (5tT) null, (String) null, 18l.A0w(r17), false);
                    }
                    CZ8 cz10 = (CZ8) r23.getValue();
                    r22.getValue();
                    JLa jLa = izO.A02;
                    String str3 = null;
                    if (jLa instanceof Izv) {
                        if (jLa != null) {
                            iok = jLa.A01;
                            iok2 = jLa.A00;
                        } else {
                            iok = null;
                            iok2 = null;
                        }
                        Integer num2 = cz10.ordinal() == 1 ? 0Rv.A00 : 0Rv.A01;
                        6QY r27 = null;
                        1Rt r20 = 2H1.A08(Fv9.A0O(2QL.A06(2QL.A0C(r2, Fv8.A0o())), 2QH.A04), 94.0f);
                        2JR r26 = 2JR.A08;
                        ArrayList arrayListA0z5 = 001.A0z();
                        if (iok != null) {
                            1iX r18 = iok.A01;
                            String str4 = iok.A03;
                            FbUserSession fbUserSession2 = izO.A01;
                            Jyd jyd2 = iok.A02;
                            r27 = new 6QY(fbUserSession2, r18, 20Y.A0S(r2, jyd2 != null ? jyd2.A00 : null), migColorScheme, num2, str4, true);
                        }
                        arrayListA0z5.add(new 2IP(Km1.A00(r2, iok, 5), (1S9) null, (1S9) null, (2JS) null, r46, (2JR) null, (5tT) null, (String) null, ANS.A0v(r27), false));
                        if (iok2 != null) {
                            1iX r19 = iok2.A01;
                            String str5 = iok2.A03;
                            FbUserSession fbUserSession3 = izO.A01;
                            Jyd jyd3 = iok2.A02;
                            str3 = new 6QY(fbUserSession3, r19, 20Y.A0S(r2, jyd3 != null ? jyd3.A00 : null), migColorScheme, num2, str5, true);
                        }
                        arrayListA0z5.add(new 2IP(Km1.A00(r2, iok2, 6), (1S9) null, (1S9) null, (2JS) null, r46, (2JR) null, (5tT) null, (String) null, ANS.A0v(str3), false));
                        str3 = new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r26, (5tT) null, (String) null, arrayListA0z5, false);
                    }
                    boolean zEquals = bool.equals(jsj.A01);
                    1Rt r3 = 2QL.A0Q(2H1.A08(r2, 100.0f), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                    if (zEquals) {
                        r47 = 2JR.A06;
                    } else {
                        r47 = 2JR.A05;
                        r3 = 4HX.A0L(r3, i4);
                    }
                    ArrayList arrayListA0v = ANS.A0v(r12);
                    if (str3 != null) {
                        arrayListA0v.add(str3);
                    }
                    arrayListA0v.add(r16);
                    return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, r46, r47, (5tT) null, (String) null, arrayListA0v, false);
                } catch (Throwable th) {
                    r1.A07();
                    throw th;
                }
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(obj);
                fumVar = ((Iuw) this.A00).A03;
                fumVar.invoke(obj, obj2);
                return Unit.INSTANCE;
            case 3:
                boolean zA1V2 = 001.A1V(obj2);
                csz.A0n(obj);
                Yoq yoq = HqB.A0O((J3M) this.A00).A02;
                Set setA1Y = QJb.A1Y(((Iqk) yoq.getValue()).A05);
                if (zA1V2) {
                    setA1Y.add(obj);
                } else {
                    setA1Y.remove(obj);
                }
                do {
                    value = yoq.getValue();
                    iqk = (Iqk) value;
                } while (!yoq.AYl(value, Iqk.A00(iqk, iqk.A00, iqk.A01, setA1Y, iqk.A06)));
                return Unit.INSTANCE;
            case 4:
                MemoryData memoryData = (MemoryData) obj2;
                csz.A0o(memoryData);
                Iuy iuy = (Iuy) this.A00;
                FbUserSession fbUserSession4 = iuy.A00;
                MigColorScheme migColorScheme2 = iuy.A02;
                Iqk iqk2 = iuy.A01;
                fum fumVar2 = iuy.A04;
                HqD.A1Q(fbUserSession4, migColorScheme2, iqk2, fumVar2);
                c3338LrS = new Iuz();
                c3338LrS.A00 = fbUserSession4;
                c3338LrS.A03 = migColorScheme2;
                c3338LrS.A02 = memoryData;
                c3338LrS.A01 = iqk2;
                c3338LrS.A04 = fumVar2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3338LrS;
            case 5:
                csz.A0n(obj);
                fumVar = ((Ix6) this.A00).A07;
                fumVar.invoke(obj, obj2);
                return Unit.INSTANCE;
            case 6:
                JLo jLo = (JLo) obj2;
                MetaAiNewThreadTabToolbarButtonImplementation metaAiNewThreadTabToolbarButtonImplementation = (MetaAiNewThreadTabToolbarButtonImplementation) A00(obj, jLo, this);
                metaAiNewThreadTabToolbarButtonImplementation.A04.A00(metaAiNewThreadTabToolbarButtonImplementation.A02, 4HW.A10(jLo.A01), Hqg.A00(jLo, metaAiNewThreadTabToolbarButtonImplementation, obj, 5));
                return Unit.INSTANCE;
            case 7:
                String str6 = (String) obj;
                InterfaceC0793Kpi interfaceC0793Kpi = HqD.A0O(A00(str6, obj2, this)).A02;
                if (interfaceC0793Kpi == null) {
                    0sS.A0F("MetaAiThreadingChatsViewModel", "createFolder called but folderRepository is null");
                } else {
                    1G9.A07(new Key(obj2, interfaceC0793Kpi, str6, null, 1), 1EX.A08());
                }
                return Unit.INSTANCE;
            case 8:
                IqL iqL = (IqL) obj;
                boolean zA1V3 = 001.A1V(obj2);
                csz.A0n(iqL);
                FolderPickerBottomSheetFragment folderPickerBottomSheetFragment = (FolderPickerBottomSheetFragment) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                Hvn hvn = (Hvn) folderPickerBottomSheetFragment.A00.getValue();
                String str7 = iqL.A03;
                csz.A0n(str7);
                Yoq yoq2 = hvn.A04;
                String str8 = str7;
                if (zA1V3) {
                    str8 = null;
                }
                Inw inw = new Inw();
                inw.A00 = str8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Dhg.A1K(yoq2, (Object) null, inw);
                1G9.A07(new KeW(hvn, str7, null, 0, zA1V3), hvn.A02);
                return Unit.INSTANCE;
            case 9:
                String str9 = (String) obj;
                FolderPickerBottomSheetFragment folderPickerBottomSheetFragment2 = (FolderPickerBottomSheetFragment) A00(str9, obj2, this);
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                Hvn hvn2 = (Hvn) folderPickerBottomSheetFragment2.A00.getValue();
                1G9.A07(new Kf2(obj2, hvn2, str9, null, 0), hvn2.A02);
                return Unit.INSTANCE;
            case 10:
                fumVar = ((Ixe) A00(obj, obj2, this)).A0G;
                fumVar.invoke(obj, obj2);
                return Unit.INSTANCE;
            case 11:
                Dhg.A1N(obj, ((Ixe) this.A00).A0H, Dhh.A0C(obj2, obj));
                return Unit.INSTANCE;
            case 12:
                PopupWindow popupWindow = (PopupWindow) obj;
                Point point = (Point) obj2;
                csz.A0n(popupWindow);
                csz.A0o(point);
                int measuredWidth = point.x - popupWindow.getContentView().getMeasuredWidth();
                View view = (View) this.A00;
                return new Point(measuredWidth + view.getWidth(), point.y + view.getHeight());
            case 13:
                SearchResultItem searchResultItem = (SearchResultItem) obj2;
                csz.A0o(searchResultItem);
                Iwg iwg = (Iwg) this.A00;
                MigColorScheme migColorScheme3 = iwg.A03;
                Function0 function0 = (Function0) iwg.A06.invoke(searchResultItem);
                Function0 function1 = (Function0) iwg.A05.invoke(searchResultItem);
                18m.A1C(migColorScheme3, function0, function1);
                c3338LrS = new C2844LjU();
                c3338LrS.A00 = searchResultItem;
                c3338LrS.A01 = migColorScheme3;
                c3338LrS.A02 = function0;
                c3338LrS.A03 = function1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3338LrS;
            case 14:
                long jA04 = 001.A04(obj);
                long jA05 = 001.A04(obj2);
                7cR r21 = new 7cR();
                MailboxFeature mailboxFeature = (MailboxFeature) 4HW.A0v(this.A00);
                Hqd hqd = new Hqd(r21.A00(HqP.A01(28), true, false), 7);
                5He r0 = 18k.A0a(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r0, hqd);
                18m.A15(mailboxFutureImplA05, r0, new KUN(3, jA05, jA04, mailboxFeature, mailboxFutureImplA05), false);
                return r21.A00;
            case 15:
                CommunityMessagingThreadSummary communityMessagingThreadSummary = (CommunityMessagingThreadSummary) obj;
                CommunityMessagingThreadSummary communityMessagingThreadSummary2 = (CommunityMessagingThreadSummary) obj2;
                boolean zA1S = 18m.A1S(communityMessagingThreadSummary, communityMessagingThreadSummary2);
                Jnk jnk = new Jnk();
                boolean z2 = communityMessagingThreadSummary.A07;
                if (!z2 || !communityMessagingThreadSummary2.A07) {
                    jnk.A06 = false;
                    jnk.A05 = zA1S;
                    String str10 = communityMessagingThreadSummary.A04;
                    if (str10 == null) {
                        str10 = communityMessagingThreadSummary2.A04;
                    }
                    jnk.A03 = str10;
                    String str11 = communityMessagingThreadSummary.A02;
                    if (str11 == null) {
                        str11 = communityMessagingThreadSummary2.A02;
                    }
                    jnk.A01 = str11;
                    if (z2) {
                        if (communityMessagingThreadSummary2.A07) {
                            jnk.A06 = zA1S;
                        }
                    }
                } else if (communityMessagingThreadSummary2.A07) {
                    jnk.A06 = zA1S;
                }
                return new CommunityMessagingThreadSummary(jnk);
            case 16:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                boolean zA1V4 = 001.A1V(obj2);
                csz.A0n(threadSummary);
                ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment = (ChannelJoiningBottomSheetDialogFragment) this.A00;
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                JnB jnB = channelJoiningBottomSheetDialogFragment.A01;
                if (jnB != null) {
                    ((Jqk) 19I.A0F(jnB.A04.A00)).A00(jnB.A00, jnB.A01, threadSummary, HqZ.A01(jnB.A03, jnB.A05, 76), zA1V4);
                }
                return Unit.INSTANCE;
            case 17:
                String str12 = (String) obj2;
                csz.A0o(str12);
                K5M k5m = (K5M) this.A00;
                19I.A06(k5m.A05).A05(new KbV(k5m, str12, (String) obj));
                return Unit.INSTANCE;
            case 18:
                3PJ r24 = (3PJ) obj;
                csz.A0n(r24);
                ((IxT) this.A00).A02.EkE(r24.A00);
                return Unit.INSTANCE;
            case 19:
                OIO oio = (OIO) obj;
                View view2 = (View) obj2;
                boolean zA1Q = 18m.A1Q(oio, view2);
                int iIntValue = oio.A04.intValue();
                if (iIntValue == 0) {
                    IxT ixT = (IxT) this.A00;
                    ixT.A02.EY1(oio, ixT.A07);
                    JYP.A00(view2, ixT.A07, 1BH.A03);
                } else if (iIntValue == zA1Q) {
                    ((IxT) this.A00).A04.A0D(oio);
                }
                return Unit.INSTANCE;
            case 20:
                ((IxT) this.A00).A0B.invoke();
                return Unit.INSTANCE;
            case 21:
                8e1 r28 = (8e1) obj;
                View view3 = (View) obj2;
                IxT ixT2 = (IxT) A00(r28, view3, this);
                ixT2.A0C.invoke();
                ixT2.A03.A01(8eU.A0i, ixT2.A01, new 5Gd(view3), Ng8.A05, r28.A00.A0C);
                return Unit.INSTANCE;
            case 22:
                List list2 = (List) obj;
                if (obj2 == null) {
                    J3j j3j = (J3j) this.A00;
                    j3j.A02 = list2;
                    j3j.A1q();
                }
                return Unit.INSTANCE;
            case 23:
                fumVar = ((Iso) A00(obj, obj2, this)).A01.A09;
                fumVar.invoke(obj, obj2);
                return Unit.INSTANCE;
            case 24:
                fumVar = ((Iso) A00(obj, obj2, this)).A01.A0A;
                fumVar.invoke(obj, obj2);
                return Unit.INSTANCE;
            case 25:
                Uri uri = (Uri) obj;
                CallerContext callerContext = (CallerContext) obj2;
                csz.A0n(uri);
                csz.A0o(callerContext);
                boolean zA02 = 58Y.A02(uri);
                7dW r29 = (7dW) 190.A03(147890);
                FbUserSession fbUserSession5 = ((MediaGridViewFragment) this.A00).A01;
                if (fbUserSession5 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                r29.A0A(fbUserSession5, callerContext, (8ve) null, (7dY) null, MediaPrefetchRequestSource.A03, (Integer) null, Collections.singletonList(uri), (Function3) null, zA02);
                return Unit.INSTANCE;
            case 26:
                8em r30 = (8em) obj;
                Iov iov = (Iov) obj2;
                boolean zA1U = 18m.A1U(r30, iov);
                IwR iwR = (IwR) this.A00;
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData2 = iwR.A01;
                if (messengerStoryViewerLoggerData2 != null) {
                    Long lA0Z = 18l.A0Z(iov.A00);
                    long j2 = messengerStoryViewerLoggerData2.A00;
                    AyN ayN = messengerStoryViewerLoggerData2.A01;
                    Long l = messengerStoryViewerLoggerData2.A04;
                    Long l2 = messengerStoryViewerLoggerData2.A03;
                    boolean z3 = messengerStoryViewerLoggerData2.A05;
                    csz.A0o(ayN);
                    messengerStoryViewerLoggerData = new MessengerStoryViewerLoggerData(ayN, l, lA0Z, l2, j2, z3);
                    K2y k2y = iwR.A02;
                    FbUserSession fbUserSession6 = iwR.A00;
                    csz.A0q(fbUserSession6, zA1U ? 1 : 0);
                    K2y.A01(k2y);
                    Nl3.A00((2lG) null, 2bL.A06, 2bM.A0v, 2bQ.A19, (Nqj) null, fbUserSession6, messengerStoryViewerLoggerData);
                } else {
                    messengerStoryViewerLoggerData = null;
                }
                2JR r210 = 2JR.A03;
                20X r32 = 1Rt.A02;
                ArrayList arrayListA0z6 = 001.A0z();
                FbUserSession fbUserSession7 = iwR.A00;
                1Rt r211 = Fv4.A0Q(2H1.A0V(20Y.A0T(r32, new C0600Klr(13, iov, iwR, fbUserSession7, messengerStoryViewerLoggerData)), 1S9.A06(2J6.A0M())), 74);
                2JS r33 = 2JS.A04;
                ArrayList arrayListA0z7 = 001.A0z();
                4kX r110 = iov.A03 ? 4kX.A07 : 4kX.A08;
                1PS r34 = r30.BMg();
                2sm r35 = 2sk.A04(r34);
                r35.A24(fbUserSession7);
                r35.A27(4HW.A0U(iov.A01));
                MigColorScheme migColorScheme4 = iwR.A03;
                r35.A26(migColorScheme4);
                r35.A25(2sV.A0E);
                2sY r37 = r110.ringType;
                2sk r38 = r35.A01;
                r38.A09 = r37;
                r38.A00 = r110.A00(migColorScheme4);
                r35.A0R(0.6f);
                r35.A1X(r33);
                Fv4.A1Q(r35, arrayListA0z7);
                arrayListA0z7.add(new 2JV(2H1.A09(r32, 2J6.A08()), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), zA1U));
                2Qm r39 = Fv3.A0h(r34, migColorScheme4, zA1U ? 1 : 0);
                r39.A2B();
                r39.A25();
                r39.A27();
                r39.A2T(iov.A02);
                r39.A0R(0.6f);
                7Bt.A1M(r39, arrayListA0z7);
                arrayListA0z6.add(new 2IP(r211, (1S9) null, (1S9) null, r33, r33, (2JR) null, (5tT) null, (String) null, arrayListA0z7, zA1U));
                return new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r210, (5tT) null, (String) null, arrayListA0z6, zA1U);
            case 27:
                long jA06 = 001.A04(obj);
                Function1 function2 = (Function1) obj2;
                csz.A0o(function2);
                K0q k0q = (K0q) this.A00;
                MailboxFeature mailboxFeature2 = (MailboxFeature) k0q.A04.getValue();
                5He r40 = mailboxFeature2.mMailboxApiHandleMetaProvider.Amp(0);
                MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r40);
                18m.A15(mailboxFutureImplA03, r40, new Hr8(56, jA06, mailboxFeature2, mailboxFutureImplA03), false);
                mailboxFutureImplA03.A9h(new KUU(function2, 2, jA06), 19I.A0G(k0q.A02));
                return Unit.INSTANCE;
            case 28:
                String str13 = (String) obj;
                boolean zA1V5 = 001.A1V(obj2);
                csz.A0n(str13);
                0V3 r41 = ((NiP) this.A00).A0o;
                ((Hs1) r41.getValue()).A08.add(str13);
                Hs1 hs1 = (Hs1) r41.getValue();
                if (str13.equals(hs1.A00) && !hs1.A02) {
                    hs1.A02 = true;
                    hs1.A05.A02(18n.A05(Skh.A1S(str13)), hs1.A07, zA1V5);
                }
                return Unit.INSTANCE;
            case 29:
                String str14 = (String) obj;
                boolean zA1V6 = 001.A1V(obj2);
                csz.A0n(str14);
                Hs1 hs2 = (Hs1) ((NiP) this.A00).A0o.getValue();
                Hs0 hs0 = hs2.A05;
                String str15 = hs2.A07;
                long jA07 = 18n.A05(Skh.A1S(str14));
                csz.A0n(str15);
                Hs0.A00(hs0, "click", str15, jA07, zA1V6);
                return Unit.INSTANCE;
            case 30:
                5M0 r43 = (5M0) obj;
                Function0 function3 = (Function0) obj2;
                I0a i0a = (I0a) A00(r43, function3, this);
                Context context = i0a.getContext();
                if (context != null) {
                    EPj ePj = i0a.A02.A00;
                    if (ePj != null) {
                        ePj.A02(39C.A03("chat_font_style", r43.serverValue));
                    }
                    K00 k00 = K00.A00;
                    FbUserSession fbUserSession8 = i0a.A00;
                    if (fbUserSession8 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    k00.A00(context, Jjd.A01, fbUserSession8, function3);
                }
                return Unit.INSTANCE;
            case 31:
                Function0 function4 = (Function0) obj2;
                csz.A0o(function4);
                function4.invoke();
                ((K1u) this.A00).A02();
                return Unit.INSTANCE;
            case 32:
                Function0 function5 = (Function0) obj2;
                csz.A0o(function5);
                function5.invoke();
                ((K1u) this.A00).A02();
                return Unit.INSTANCE;
            case 33:
                Dhg.A1N(obj, ((Iwl) this.A00).A04, Dhh.A0C(obj2, obj));
                return Unit.INSTANCE;
            case 34:
                IpG ipG = (IpG) obj;
                int iA00 = 001.A00(obj2);
                csz.A0q(ipG, 0);
                ThreadSettingsPhotoBucketMomentsRow threadSettingsPhotoBucketMomentsRow = (ThreadSettingsPhotoBucketMomentsRow) this.A00;
                int iIntValue2 = ipG.A01.intValue();
                if (iIntValue2 == 0) {
                    j = 0;
                } else {
                    if (iIntValue2 != 1) {
                        throw 18k.A1A();
                    }
                    j = 1;
                }
                B7g b7gA00 = ThreadSettingsPhotoBucketMomentsRow.A00(ipG, threadSettingsPhotoBucketMomentsRow, 18l.A0f(), j);
                Long lA0k = 18k.A0k(iA00 + 1);
                String str16 = b7gA00.A09;
                Long l3 = b7gA00.A06;
                String str17 = b7gA00.A07;
                Long l4 = b7gA00.A00;
                String str18 = b7gA00.A08;
                Long l5 = b7gA00.A05;
                Long l6 = b7gA00.A01;
                Long l7 = b7gA00.A02;
                Long l8 = b7gA00.A03;
                csz.A0f(str17);
                B7e.A06(new B7g(l3, l4, l5, l6, l7, l8, lA0k, str16, str17, str18), HqC.A0f(), 0L, (String) null, 1L, 4L);
                return Unit.INSTANCE;
            case 35:
            case 36:
                Fv3.A1Z((Function1) this.A00, 001.A00(obj2));
                return Unit.INSTANCE;
            case 37:
                Runnable runnable = (Runnable) obj;
                long jA08 = 001.A04(obj2);
                csz.A0n(runnable);
                ((Handler) this.A00).postDelayed(runnable, jA08);
                return Unit.INSTANCE;
            case 38:
                Collection collection = (Collection) obj;
                7Gp r44 = (7Gp) 1DJ.A04(((MsgrQuicksnapThreadkeyRepositoryImpl) A00(collection, obj2, this)).A00, 114722);
                ImmutableSet immutableSetA09 = ImmutableSet.A09(collection);
                csz.A0a(immutableSetA09);
                1JE.A0F(HrE.A00(obj2, 48), r44.A03(immutableSetA09));
                return Unit.INSTANCE;
            case 39:
                int iA01 = 001.A00(obj);
                csz.A0q(obj2, 1);
                FbUserSession fbUserSession9 = (FbUserSession) this.A00;
                Executor executor = (Executor) ((1Db) 1DJ.A06(fbUserSession9, 114768)).A01.getValue();
                1EE r45 = new 1EE(fbUserSession9);
                1CW r49 = 1CW.A0K;
                String strA04 = r49.A04();
                Integer numA02 = r49.A02();
                r45.A01(new KMG(obj2, 3), numA02 != null ? 18m.A0d(numA02) : null, strA04, (List) null, (List) null, executor, 1, iA01, false, false, true, true, false, false, false, false, false, false);
                return Unit.INSTANCE;
            case 40:
                SharedAlbumViewState sharedAlbumViewState = (SharedAlbumViewState) obj;
                int iA0C = Dhh.A0C(obj2, sharedAlbumViewState);
                Jig jig = ((Iug) this.A00).A01;
                long j3 = sharedAlbumViewState.A02;
                String str19 = sharedAlbumViewState.A05;
                csz.A0q(str19, 1);
                I14 i14 = jig.A00;
                if (i14.A04 == jig && (r4 = i14.A01) != null) {
                    ThreadKey threadKey = i14.A03;
                    if (threadKey == null) {
                        csz.A0x("threadKey");
                    } else {
                        SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(threadKey, 0Rv.A00, str19, j3);
                        FbUserSession fbUserSession10 = i14.A00;
                        if (fbUserSession10 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            i14.requireContext();
                            URI.A00(18l.A0E(i14), fbUserSession10, r4, sharedAlbumArgs);
                            19I.A0H(i14.A09);
                            FbUserSession fbUserSession11 = i14.A00;
                            if (fbUserSession11 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                ThreadKey threadKey2 = i14.A03;
                                if (threadKey2 == null) {
                                    csz.A0x("threadKey");
                                } else {
                                    UwF.A06(fbUserSession11, threadKey2, "click", "album_row", iA0C, j3, true);
                                }
                            }
                        }
                    }
                    throw 0S4.createAndThrow();
                }
                return Unit.INSTANCE;
            case 41:
                SharedAlbumViewState sharedAlbumViewState2 = (SharedAlbumViewState) obj;
                int iA02 = 001.A00(obj2);
                csz.A0q(sharedAlbumViewState2, 0);
                Jio jio = ((GRj) this.A00).A03;
                long j4 = sharedAlbumViewState2.A02;
                String str20 = sharedAlbumViewState2.A05;
                csz.A0o(str20);
                SharedMediaTabContentImplementation sharedMediaTabContentImplementation = jio.A00;
                View view4 = sharedMediaTabContentImplementation.A00;
                if (view4 != null) {
                    5KX r50 = 2C2.A00(view4);
                    ThreadKey threadKey3 = sharedMediaTabContentImplementation.A0K;
                    SharedAlbumArgs sharedAlbumArgs2 = new SharedAlbumArgs(threadKey3, 0Rv.A00, str20, j4);
                    FbUserSession fbUserSession12 = sharedMediaTabContentImplementation.A06;
                    URI.A00(sharedMediaTabContentImplementation.A01, fbUserSession12, r50, sharedAlbumArgs2);
                    19I.A0H(sharedMediaTabContentImplementation.A0D);
                    UwF.A06(fbUserSession12, threadKey3, "click", "album_row", iA02, j4, false);
                    K5N k5n = sharedMediaTabContentImplementation.A0T;
                    0K2 r51 = 1Nf.A01(fbUserSession12).A5Z(18j.A00(2677));
                    if (r51.isSampled() && MobileConfigUnsafeContext.A04()) {
                        K5N.A06(r51, k5n);
                        HqC.A1F(r51, K5N.A03(k5n));
                    }
                }
                return Unit.INSTANCE;
            case 42:
                IpM ipM = (IpM) obj2;
                csz.A0n(obj);
                csz.A0o(ipM);
                20X r52 = 1Rt.A02;
                MigColorScheme migColorScheme5 = ((Itm) this.A00).A01;
                csz.A0n(migColorScheme5);
                92C r53 = new 92C();
                r53.A01 = migColorScheme5;
                r53.A00 = ipM;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return HqA.A0O(r52, r53);
            case 43:
                List list3 = (List) obj;
                if (obj2 == null && list3 != null) {
                    JzZ jzZ = (JzZ) this.A00;
                    arrayListA02 = 39B.A02(list3);
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayListA02.add(JzZ.A00(jzZ, HqA.A0a(it)));
                    }
                    I0G i0g = jzZ.A09;
                    if (i0g != null) {
                        joU = i0g.A01;
                        if (joU == null) {
                            csz.A0x("renderer");
                            throw 0S4.createAndThrow();
                        }
                        JoU.A00(joU, arrayListA02, false);
                    }
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                List list4 = (List) obj;
                if (obj2 == null && list4 != null) {
                    JzZ jzZ2 = (JzZ) this.A00;
                    arrayListA02 = 39B.A02(list4);
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayListA02.add(JzZ.A00(jzZ2, HqA.A0a(it2)));
                    }
                    I0G i0g2 = jzZ2.A09;
                    if (i0g2 != null) {
                        joU = i0g2.A01;
                        if (joU == null) {
                            csz.A0x("renderer");
                            throw 0S4.createAndThrow();
                        }
                        JoU.A00(joU, arrayListA02, false);
                    }
                }
                return Unit.INSTANCE;
            case 45:
                int iA03 = 001.A00(obj);
                csz.A0o(obj2);
                J3U j3u = (J3U) this.A00;
                List list5 = j3u.A04;
                list5.set(iA03, obj2);
                if (list5.size() == 4) {
                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                        Iterator it3 = list5.iterator();
                        while (it3.hasNext()) {
                            if (001.A0n(it3).length() == 4) {
                            }
                        }
                    }
                    String strA01 = 39B.A01("-", list5);
                    19I.A0H(j3u.A01);
                    JHF jhf = JHF.A07;
                    JH7 jh7 = JH7.A01;
                    FbUserSession fbUserSession13 = j3u.A00;
                    if (fbUserSession13 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        K3R.A00(jhf, (JH4) null, JGr.A01, jh7, (JH7) null, fbUserSession13, (Long) null, (java.util.Map) null);
                        Hvx hvx = (Hvx) j3u.A05.getValue();
                        Context contextRequireContext = j3u.requireContext();
                        FbUserSession fbUserSession14 = j3u.A00;
                        if (fbUserSession14 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            csz.A0f(strA01);
                            if (QJX.A19(strA01)) {
                                Yoq yoq3 = hvx.A06;
                                J4F j4f = new J4F();
                                j4f.A00 = "Friend code cannot be empty";
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Dhg.A1K(yoq3, (Object) null, j4f);
                            } else {
                                String strA00 = ((8G6) hvx.A03.invoke()).A00(fbUserSession14);
                                if (strA00 == null || QJX.A19(strA00) || !strA01.equalsIgnoreCase(strA00)) {
                                    hvx.A06.Fpa(J4I.A00);
                                    1G9.A07(new Kf9(contextRequireContext, fbUserSession14, hvx, strA01, null, 7), ViewModelKt.getViewModelScope(hvx));
                                } else {
                                    Fuj fuj = hvx.A04;
                                    Integer num3 = 0Rv.A0N;
                                    J4J j4j = new J4J();
                                    j4j.A00 = num3;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    fuj.G16(j4j);
                                }
                            }
                        }
                    }
                    throw 0S4.createAndThrow();
                }
                return Unit.INSTANCE;
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            default:
                Function1 function6 = (Function1) this.A00;
                if (function6 != null) {
                    function6.invoke(obj);
                }
                return Unit.INSTANCE;
            case 51:
                1xS r54 = (1xS) obj2;
                csz.A0o(r54);
                int i5 = r54.A00;
                InterfaceC0764KpF interfaceC0764KpF = (InterfaceC0764KpF) r54.A01;
                Iyd iyd = (Iyd) this.A00;
                2rM r55 = iyd.A02;
                Function3 function7 = iyd.A08;
                Function3 function8 = iyd.A07;
                csz.A0n(interfaceC0764KpF);
                csz.A0f(r55);
                c3338LrS = new Ivf();
                ((Ivf) c3338LrS).A02 = interfaceC0764KpF;
                ((Ivf) c3338LrS).A00 = i5;
                ((Ivf) c3338LrS).A01 = r55;
                ((Ivf) c3338LrS).A04 = function7;
                ((Ivf) c3338LrS).A03 = function8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3338LrS;
            case 52:
                1xS r56 = (1xS) obj2;
                csz.A0o(r56);
                String str21 = (String) r56.A01;
                int i6 = r56.A00;
                Function1 function9 = (Function1) this.A00;
                long j5 = C3338LrS.A08;
                20X r57 = 1Rt.A02;
                csz.A0n(str21);
                csz.A0f(function9);
                c3338LrS = new C3338LrS();
                c3338LrS.A02 = str21;
                c3338LrS.A00 = i6;
                c3338LrS.A03 = function9;
                c3338LrS.A01 = r57;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3338LrS;
        }
    }
}
