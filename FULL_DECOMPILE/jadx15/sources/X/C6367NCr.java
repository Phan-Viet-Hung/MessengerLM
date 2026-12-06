package X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.messaging.msys.thread.aisummary.event.AiSummaryAppliedEvent;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderSheetFragment;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderViewModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiCaption;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiSessionInfo;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.xapp.messaging.aibot.psi.model.PsiSearchMessage;
import com.facebook.xapp.messaging.aibot.psi.model.PsiSearchThread;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceUpdateMicIconEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.ReplaceTextEvent;
import com.google.common.collect.ImmutableList;
import com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6367NCr implements Sen {
    public final int $t;
    public final Object A00;

    public C6367NCr(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static C6367NCr A00(Object obj, int i) {
        return new C6367NCr(obj, i);
    }

    public static M4Q A01(gcE gce, String str, String str2, List list) {
        return new M4Q(gce, str, str2, list.size());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:1000:0x1955 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1001:0x1957  */
    /* JADX WARN: Code duplicated, block: B:1003:0x1966 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1004:0x1968  */
    /* JADX WARN: Code duplicated, block: B:1005:0x196f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1006:0x1971  */
    /* JADX WARN: Code duplicated, block: B:1007:0x1978  */
    /* JADX WARN: Code duplicated, block: B:1012:0x1981  */
    /* JADX WARN: Code duplicated, block: B:1015:0x199a  */
    /* JADX WARN: Code duplicated, block: B:1093:0x1b6a  */
    /* JADX WARN: Code duplicated, block: B:1102:0x1b81  */
    /* JADX WARN: Code duplicated, block: B:1104:0x1b84 A[PHI: r11
      0x1b84: PHI (r11v6 boolean) = (r11v3 boolean), (r11v7 boolean) binds: [B:1103:0x1b82, B:1101:0x1b7f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:1106:0x1b8e  */
    /* JADX WARN: Code duplicated, block: B:1110:0x1b96  */
    /* JADX WARN: Code duplicated, block: B:1117:0x1ba9 A[PHI: r6
      0x1ba9: PHI (r6v14 X.NMs) = (r6v11 X.NMs), (r6v15 X.NMs) binds: [B:1150:0x1c0e, B:1116:0x1ba3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:1120:0x1bb9  */
    /* JADX WARN: Code duplicated, block: B:1122:0x1bc1  */
    /* JADX WARN: Code duplicated, block: B:1124:0x1bc7  */
    /* JADX WARN: Code duplicated, block: B:1128:0x1bd3  */
    /* JADX WARN: Code duplicated, block: B:1136:0x1be8  */
    /* JADX WARN: Code duplicated, block: B:1138:0x1bee  */
    /* JADX WARN: Code duplicated, block: B:1140:0x1bf2  */
    /* JADX WARN: Code duplicated, block: B:1143:0x1bf9  */
    /* JADX WARN: Code duplicated, block: B:1146:0x1c03  */
    /* JADX WARN: Code duplicated, block: B:1149:0x1c0d  */
    /* JADX WARN: Code duplicated, block: B:1151:0x1c10  */
    /* JADX WARN: Code duplicated, block: B:1155:0x1c16  */
    /* JADX WARN: Code duplicated, block: B:1175:0x1c69 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1176:0x1c6b  */
    /* JADX WARN: Code duplicated, block: B:1178:0x1c78 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1179:0x1c7a  */
    /* JADX WARN: Code duplicated, block: B:1180:0x1c80 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1181:0x1c82  */
    /* JADX WARN: Code duplicated, block: B:1202:0x1d05  */
    /* JADX WARN: Code duplicated, block: B:1204:0x1d08 A[PHI: r9
      0x1d08: PHI (r9v8 boolean) = (r9v5 boolean), (r9v9 boolean) binds: [B:1203:0x1d06, B:1201:0x1d03] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:1206:0x1d12  */
    /* JADX WARN: Code duplicated, block: B:1210:0x1d1a  */
    /* JADX WARN: Code duplicated, block: B:1216:0x1d28  */
    /* JADX WARN: Code duplicated, block: B:1219:0x1d31  */
    /* JADX WARN: Code duplicated, block: B:1223:0x1d40  */
    /* JADX WARN: Code duplicated, block: B:1225:0x1d48  */
    /* JADX WARN: Code duplicated, block: B:1227:0x1d4e  */
    /* JADX WARN: Code duplicated, block: B:1247:0x1d90  */
    /* JADX WARN: Code duplicated, block: B:1255:0x1da5  */
    /* JADX WARN: Code duplicated, block: B:1257:0x1da9  */
    /* JADX WARN: Code duplicated, block: B:1258:0x1db1  */
    /* JADX WARN: Code duplicated, block: B:125:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:1260:0x1dca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1261:0x1dcc  */
    /* JADX WARN: Code duplicated, block: B:1264:0x1ddc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1265:0x1dde  */
    /* JADX WARN: Code duplicated, block: B:1266:0x1de5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1267:0x1de7  */
    /* JADX WARN: Code duplicated, block: B:1322:0x1f46  */
    /* JADX WARN: Code duplicated, block: B:1323:0x1f7c  */
    /* JADX WARN: Code duplicated, block: B:1324:0x1f96  */
    /* JADX WARN: Code duplicated, block: B:1325:0x1fb5  */
    /* JADX WARN: Code duplicated, block: B:1327:0x1fd4  */
    /* JADX WARN: Code duplicated, block: B:1329:0x1ff8  */
    /* JADX WARN: Code duplicated, block: B:1345:0x2067  */
    /* JADX WARN: Code duplicated, block: B:1356:0x2086  */
    /* JADX WARN: Code duplicated, block: B:1359:0x2090  */
    /* JADX WARN: Code duplicated, block: B:1530:0x1482 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1531:? A[LOOP:42: B:780:0x1470->B:1531:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1542:0x1933 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1543:0x1905 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1547:0x18f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1576:0x1be3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1577:0x1bdc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x04a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:1580:0x1bcd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1582:0x1c11 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1583:0x1c0b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1584:? A[LOOP:58: B:1144:0x1bfd->B:1584:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1596:0x1d99 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1597:0x1da0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1600:0x1d8a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1617:0x2098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1619:? A[LOOP:68: B:1357:0x208a->B:1619:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1621:? A[LOOP:69: B:1362:0x209a->B:1621:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:234:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:281:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:291:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:427:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:441:0x0ae1  */
    /* JADX WARN: Code duplicated, block: B:442:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:653:0x11df  */
    /* JADX WARN: Code duplicated, block: B:663:0x1200  */
    /* JADX WARN: Code duplicated, block: B:671:0x1231 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:726:0x1344  */
    /* JADX WARN: Code duplicated, block: B:742:0x1380  */
    /* JADX WARN: Code duplicated, block: B:763:0x140d  */
    /* JADX WARN: Code duplicated, block: B:773:0x145b  */
    /* JADX WARN: Code duplicated, block: B:778:0x1469  */
    /* JADX WARN: Code duplicated, block: B:779:0x146c  */
    /* JADX WARN: Code duplicated, block: B:782:0x1476  */
    /* JADX WARN: Code duplicated, block: B:958:0x18d9  */
    /* JADX WARN: Code duplicated, block: B:960:0x18dc A[PHI: r13
      0x18dc: PHI (r13v8 boolean) = (r13v4 boolean), (r13v9 boolean) binds: [B:959:0x18da, B:957:0x18d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:962:0x18e0  */
    /* JADX WARN: Code duplicated, block: B:964:0x18e6  */
    /* JADX WARN: Code duplicated, block: B:970:0x18fa  */
    /* JADX WARN: Code duplicated, block: B:992:0x1938  */
    /* JADX WARN: Code duplicated, block: B:996:0x1940  */
    /* JADX WARN: Code duplicated, block: B:999:0x1952  */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r36) throws 0S4, 0Up {
        NRR nrr;
        C4696Ma3 c4696Ma3;
        boolean z;
        Iterator it;
        Yoq yoq;
        MCL mcl;
        C5079Mgc c5079Mgc;
        String string;
        String string2;
        String string3;
        DialogInterface.OnClickListener dialogInterfaceOnClickListenerC5390Mna;
        String string4;
        String string5;
        String string6;
        DialogInterface.OnClickListener dialogInterfaceOnClickListenerC5390Mna2;
        int i;
        Object value;
        Object value2;
        Object value3;
        C5341Mml c5341MmlA00;
        View view;
        Context context;
        View view2;
        Context context2;
        Object value4;
        C4442MPr c4442MPr;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C6556NMe c6556NMeA02;
        ArrayList arrayListA02;
        Iterator it2;
        Iterator it3;
        Object next;
        String str;
        C5105Mh5 c5105Mh5;
        C4693Ma0 c4693Ma0;
        SpotlightItem spotlightItem;
        Function1 function1;
        String str2;
        ImagineGeneratedMedia imagineGeneratedMedia;
        String str3;
        ImagineError.Unknown unknown;
        Object value5;
        List list;
        int i2;
        ImageAspectRatio imageAspectRatio;
        boolean z6;
        boolean z7;
        boolean z8;
        String str4;
        String str5;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        C6570NMs c6570NMsA00;
        String str6;
        boolean z14;
        List list2;
        ArrayList arrayListA03;
        Iterator it4;
        Iterator it5;
        Object next2;
        Iterator it6;
        String str7;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        String str8;
        ImagineError.Unknown unknown2;
        C5127MhR c5127MhR;
        int i3;
        List listA1X;
        Object value6;
        C4793Mbk c4793Mbk;
        C6124N2y c6124N2y;
        Object value7;
        MP0 mp0;
        Object value8;
        Object obj2;
        Object value9;
        Object objA00;
        C3942M5h c3942M5h;
        String str9;
        Integer num;
        boolean z15;
        int i4;
        boolean z16;
        boolean z17;
        C6525NKz c6525NKz;
        Iterator it7;
        Object next3;
        C5127MhR c5127MhR2;
        String str10;
        C5105Mh5 c5105Mh6;
        ImagineGeneratedMedia imagineGeneratedMedia3;
        ImagineGeneratedMedia imagineGeneratedMedia4;
        String str11;
        ImagineError.Unknown unknown3;
        C5127MhR c5127MhR3;
        ImagineGeneratedMedia imagineGeneratedMedia5;
        View view3;
        Context context3;
        View view4;
        Context context4;
        NRZ nrz;
        Object value10;
        C5134MhY c5134MhY;
        AbstractC4269MIs abstractC4269MIs;
        AbstractC4269MIs abstractC4269MIs2;
        Object value11;
        C5134MhY c5134MhY2;
        Object value12;
        Object obj3;
        C4809Mc1 c4809Mc1A00;
        CanvasCreationViewModel canvasCreationViewModel;
        Yoq yoq2;
        Object value13;
        C4836McS c4836McS;
        boolean z18;
        List list3;
        Iterator it8;
        boolean z19;
        boolean z20;
        Object value14;
        C4836McS c4836McS2;
        C4778MbV c4778MbV;
        boolean z21;
        boolean z22;
        Object value15;
        M53 m53;
        Object value16;
        C4836McS c4836McS3;
        Object value17;
        C4836McS c4836McS4;
        Object value18;
        C4836McS c4836McS5;
        boolean z23;
        NGb nGb;
        Object obj4;
        1HI r4;
        Sen sen;
        Object obj5;
        MetaAiVoiceState metaAiVoiceState;
        MetaAiBotContent metaAiBotContent;
        Object value19;
        C4808Mc0 c4808Mc0;
        ArrayList arrayListA0z;
        M4Q m4qA01;
        List listA1S;
        Object obj6;
        i9f i9fVarA05;
        Yoq yoq3;
        Object value20;
        C5153Mhs c5153Mhs;
        Object obj7;
        M4K m4k;
        ArrayList arrayListA04;
        InterfaceC6865NYi interfaceC6865NYiDe3;
        i9f i9fVarA06;
        Yoq yoq4;
        Object value21;
        MEK mek;
        Integer num2;
        MF3 mf3Cmw;
        8Jm r0;
        63B r1;
        InterfaceC6790NVl interfaceC6790NVl;
        InterfaceC6789NVk interfaceC6789NVkCmp;
        ImmutableList immutableListBZF;
        Object value22;
        C5289Mld c5289Mld;
        Object value23;
        C4775MbS c4775MbS;
        String str12;
        Object value24;
        C4827McJ c4827McJ;
        Object value25;
        C4775MbS c4775MbS2;
        AbstractC3907M3x abstractC3907M3x;
        View view5;
        Window window;
        View currentFocus;
        MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet;
        Object obj8;
        boolean z24;
        MetaAiUserContent metaAiUserContent;
        MetaAiCaption metaAiCaption;
        int iIntValue;
        4PK r2;
        EnumC4074MAu enumC4074MAu;
        boolean z25;
        long j;
        StatusVoiceRecorderSheetFragment statusVoiceRecorderSheetFragment;
        int i5;
        Object obj9;
        boolean z26;
        int i6;
        View view6;
        Object objEmit;
        SendMessageEvent sendMessageEventA01;
        5fQ r3;
        Integer numA0v;
        C2372Lav c2372Lav;
        C5249Mkb c5249MkbA0s;
        long j2;
        String str13;
        C5249Mkb c5249MkbA0s2;
        boolean zA1V;
        Hnd hnd;
        Long lA0w;
        Integer num3;
        String str14;
        String str15;
        Object value26;
        NQU nqu;
        String str16;
        Object value27;
        NQU nqu2;
        Yod yod;
        int i7;
        String str17;
        int i8;
        boolean z27;
        String str18;
        switch (this.$t) {
            case 0:
                while (!AbstractC1601L6u.A1b(obj, ((LDK) this.A00).A0D)) {
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                NQV nqv = (NQV) obj;
                LFZ lfz = (LFZ) this.A00;
                if (nqv instanceof C2533LeH) {
                    C2533LeH c2533LeH = (C2533LeH) nqv;
                    ThreadKey threadKey = c2533LeH.A00;
                    boolean z28 = c2533LeH.A01;
                    0V3 r7 = lfz.A07;
                    C2495Ld6 c2495Ld6A06 = ((AiBotImmersivePreviewTabViewModel) r7.getValue()).A06();
                    Long lValueOf = null;
                    if (c2495Ld6A06 != null && (str18 = c2495Ld6A06.A0D) != null) {
                        long j3 = Long.parseLong(str18);
                        if (j3 > 0) {
                            lValueOf = Long.valueOf(j3);
                        }
                    }
                    boolean zA1C = threadKey.A1C();
                    Mm9 mm9 = (Mm9) 19I.A0F(lfz.A04);
                    0V3 r5 = lfz.A05;
                    String strName = ((7HZ) r5.getValue()).name();
                    boolean zA05 = AiBotImmersivePreviewTabViewModel.A05((AiBotImmersivePreviewTabViewModel) r7.getValue());
                    if (zA1C) {
                        mm9.A0A(strName, zA05, String.valueOf(lValueOf));
                    } else {
                        mm9.A09(strName, String.valueOf(threadKey.A02), zA05, z28);
                    }
                    0V3 r6 = lfz.A06;
                    HoA hoAA01 = 5Mb.A01(Fv3.A0E(r6));
                    if (hoAA01 != null) {
                        r6.getValue();
                        hoAA01.E8g(lfz.requireContext(), (7HZ) r5.getValue(), threadKey, lValueOf, 7HF.A28.toString(), z28);
                    }
                } else {
                    if (!csz.areEqual(nqv, C5758Mv4.A00)) {
                        throw 18k.A1A();
                    }
                    AbstractC5182MiR.A02(lfz.requireContext(), AbstractC1600L6t.A14(lfz.A07.getValue(), 4));
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                boolean zA1V2 = 001.A1V(obj);
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.A00;
                Yoq yoq5 = aiBotImmersivePreviewTabViewModel.A0C;
                do {
                    value27 = yoq5.getValue();
                    C2511LdM c2511LdM = (C2511LdM) value27;
                    nqu2 = c2511LdM.A02;
                    yod = c2511LdM.A04;
                    i7 = c2511LdM.A00;
                    str17 = c2511LdM.A03;
                    i8 = c2511LdM.A01;
                    z27 = c2511LdM.A06;
                    csz.A0n(nqu2);
                    csz.A0o(yod);
                } while (!yoq5.AYl(value27, new C2511LdM(nqu2, str17, yod, i7, i8, zA1V2, z27)));
                ((H8R) 19I.A0F(aiBotImmersivePreviewTabViewModel.A04)).A00(zA1V2);
                return Unit.INSTANCE;
            case 3:
                C2502LdD c2502LdD = (C2502LdD) obj;
                AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A00;
                List listA01 = AiBotImmersiveRepository.A01(aiBotImmersiveRepository, c2502LdD.A02);
                aiBotImmersiveRepository.A03.A02(listA01);
                Yoq yoq6 = aiBotImmersiveRepository.A0A;
                do {
                    value26 = yoq6.getValue();
                    nqu = c2502LdD.A00;
                    str16 = c2502LdD.A01;
                    csz.A0n(nqu);
                    csz.A0o(listA01);
                } while (!yoq6.AYl(value26, new C2502LdD(nqu, str16, listA01)));
                return Unit.INSTANCE;
            case 4:
                List<Lc2> list4 = (List) obj;
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                for (Lc2 lc2 : list4) {
                    ThreadKey threadKey2 = lc2.A01;
                    if (!linkedHashMapA13.containsKey(threadKey2)) {
                        linkedHashMapA13.put(threadKey2, 001.A0z());
                    }
                    List list5 = (List) linkedHashMapA13.get(threadKey2);
                    if (list5 != null) {
                        list5.add(lc2);
                    }
                }
                ArrayList arrayListA0z2 = 001.A0z();
                ArrayList arrayListA0z3 = 001.A0z();
                Iterator itA15 = 001.A15(linkedHashMapA13);
                while (itA15.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA15);
                    ThreadKey threadKey3 = (ThreadKey) entryA1A.getKey();
                    List<Lc2> list6 = (List) entryA1A.getValue();
                    String str19 = ((Lc2) QJb.A0x(list6)).A08;
                    boolean zA1L = threadKey3.A1L();
                    String strValueOf = String.valueOf(zA1L ? threadKey3.A12() : threadKey3.A13());
                    List listSingletonList = Collections.singletonList("");
                    ArrayList arrayListA05 = 39B.A02(list6);
                    for (Lc2 lc3 : list6) {
                        arrayListA05.add(new PsiSearchMessage(lc3.A06, lc3.A07, lc3.A04, "", "", 0.0d, lc3.A00, zA1L));
                    }
                    PsiSearchThread psiSearchThread = new PsiSearchThread(str19, strValueOf, listSingletonList, arrayListA05);
                    if (zA1L) {
                        arrayListA0z3.add(psiSearchThread);
                    } else {
                        arrayListA0z2.add(psiSearchThread);
                    }
                }
                ((Function3) this.A00).invoke(list4, arrayListA0z2, arrayListA0z3);
                return Unit.INSTANCE;
            case 5:
            case 6:
                LFW.A03((LFW) this.A00);
                return Unit.INSTANCE;
            case 7:
                zA1V = 001.A1V(obj);
                C5985Mym c5985Mym = (C5985Mym) this.A00;
                int i9 = C5985Mym.A0l;
                hnd = c5985Mym.A0O;
                AiVoiceUpdateMicIconEvent aiVoiceUpdateMicIconEvent = new AiVoiceUpdateMicIconEvent();
                aiVoiceUpdateMicIconEvent.A00 = zA1V;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                hnd.AmZ(aiVoiceUpdateMicIconEvent);
                return Unit.INSTANCE;
            case 8:
                boolean zA1V3 = 001.A1V(obj);
                C5985Mym c5985Mym2 = (C5985Mym) this.A00;
                C5985Mym.A01(c5985Mym2).A07(zA1V3);
                c5985Mym2.A0f = zA1V3;
                return Unit.INSTANCE;
            case 9:
                MetaAiSessionInfo metaAiSessionInfo = (MetaAiSessionInfo) obj;
                if (metaAiSessionInfo != null && (str14 = metaAiSessionInfo.threadId) != null) {
                    C5985Mym c5985Mym3 = (C5985Mym) this.A00;
                    int i10 = C5985Mym.A0l;
                    ML4 ml4 = (ML4) 19I.A0F(c5985Mym3.A0D);
                    ThreadKey threadKey4 = c5985Mym3.A0L;
                    csz.A0n(threadKey4);
                    if (threadKey4.A1w()) {
                        Long lA0A = 39F.A0A(str14);
                        if (lA0A == null) {
                            str15 = "switchOptimisticKeys called with invalid new key";
                        } else {
                            threadKey4.A13();
                            ml4.A03 = 02y.A00(threadKey4, lA0A);
                        }
                    } else {
                        str15 = "switchOptimisticKeys called on non-optimistic thread";
                    }
                    0sS.A0G("MetaAIThreadingVoiceHelper", str15);
                }
                return Unit.INSTANCE;
            case 10:
                5Ch r8 = (5Ch) obj;
                if ((r8 instanceof C2549LeX) && (num3 = ((C2549LeX) r8).A00) != null && num3.intValue() == 37) {
                    C5985Mym c5985Mym4 = (C5985Mym) this.A00;
                    int i11 = C5985Mym.A0l;
                    if (c5985Mym4.A0N.A02()) {
                        C5985Mym.A0F(c5985Mym4, false);
                    }
                }
                return Unit.INSTANCE;
            case 11:
                str13 = (String) obj;
                c5249MkbA0s2 = C5985Mym.A01((C5985Mym) this.A00);
                c5249MkbA0s2.A03(str13);
                return Unit.INSTANCE;
            case 12:
                1xe r9 = (5Ch) obj;
                if (r9 instanceof 1xe) {
                    j2 = r9.A00;
                    if (j2 != -1) {
                        c5249MkbA0s = C5985Mym.A01((C5985Mym) this.A00);
                        lA0w = 7Br.A0w(j2 + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()));
                        c5249MkbA0s.A02(lA0w);
                        return Unit.INSTANCE;
                    }
                }
                c5249MkbA0s = C5985Mym.A01((C5985Mym) this.A00);
                lA0w = null;
                c5249MkbA0s.A02(lA0w);
                return Unit.INSTANCE;
            case 13:
                zA1V = 001.A1V(obj);
                C5984Myl c5984Myl = (C5984Myl) this.A00;
                int i12 = C5984Myl.A0a;
                hnd = c5984Myl.A0I;
                AiVoiceUpdateMicIconEvent aiVoiceUpdateMicIconEvent2 = new AiVoiceUpdateMicIconEvent();
                aiVoiceUpdateMicIconEvent2.A00 = zA1V;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                hnd.AmZ(aiVoiceUpdateMicIconEvent2);
                return Unit.INSTANCE;
            case 14:
                boolean zA1V4 = 001.A1V(obj);
                C5984Myl c5984Myl2 = (C5984Myl) this.A00;
                int i13 = C5984Myl.A0a;
                ((C5249Mkb) c5984Myl2.A0M.getValue()).A07(zA1V4);
                c5984Myl2.A0S = zA1V4;
                return Unit.INSTANCE;
            case 15:
                AbstractC1602L6v.A0s(this.A00).A06(18m.A1G(AbstractC4947MeH.A01(((C5338Mmi) obj).A08) ? 1 : 0));
                return Unit.INSTANCE;
            case 16:
                str13 = (String) obj;
                c5249MkbA0s2 = AbstractC1602L6v.A0s(this.A00);
                c5249MkbA0s2.A03(str13);
                return Unit.INSTANCE;
            case 17:
                1xe r10 = (5Ch) obj;
                if (r10 instanceof 1xe) {
                    j2 = r10.A00;
                    if (j2 != -1) {
                        c5249MkbA0s = AbstractC1602L6v.A0s(this.A00);
                        lA0w = 7Br.A0w(j2 + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()));
                        c5249MkbA0s.A02(lA0w);
                        return Unit.INSTANCE;
                    }
                }
                c5249MkbA0s = AbstractC1602L6v.A0s(this.A00);
                lA0w = null;
                c5249MkbA0s.A02(lA0w);
                return Unit.INSTANCE;
            case 18:
                C2418Lbf c2418Lbf = (C2418Lbf) obj;
                C3839Lzd c3839Lzd = (C3839Lzd) this.A00;
                LithoView lithoView = ((I0p) c3839Lzd).A01;
                if (lithoView != null) {
                    C3839Lzd.A01(lithoView, c2418Lbf.A00, c3839Lzd, c2418Lbf.A01, c2418Lbf.A02, c2418Lbf.A03);
                }
                return Unit.INSTANCE;
            case 19:
                5sk r11 = ((C5787MvX) this.A00).A04;
                if (r11 != null) {
                    r11.EMG();
                }
                return Unit.INSTANCE;
            case 20:
                int iA00 = 001.A00(obj);
                r3 = (5fQ) this.A00;
                numA0v = 7Br.A0v(iA00);
                r3.G2a(numA0v);
                return Unit.INSTANCE;
            case 21:
                ((5fQ) this.A00).G2a(obj);
                return Unit.INSTANCE;
            case 22:
                boolean zA1V5 = 001.A1V(obj);
                C4652MYa c4652MYa = (C4652MYa) this.A00;
                c4652MYa.A04 = zA1V5;
                C4652MYa.A00(c4652MYa);
                return Unit.INSTANCE;
            case 23:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                if (threadSummary != null) {
                    String str20 = threadSummary.A1n;
                    if (threadSummary.A0M < ((0qG) ((AiBotThreadNullStateCreator) this.A00).A09.DRE()).now() - 86400000 || str20 == null) {
                        c2372Lav = null;
                    } else {
                        ThreadKey threadKey5 = threadSummary.A0e;
                        csz.A0a(threadKey5);
                        c2372Lav = new C2372Lav();
                        c2372Lav.A01 = str20;
                        c2372Lav.A00 = threadKey5;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } else {
                    c2372Lav = null;
                }
                objEmit = 1G9.A00(r36, 1EX.A01(), new NIB(c2372Lav, this.A00, (5Bx) null, 43));
                if (objEmit == 1HI.A02) {
                    return objEmit;
                }
                return Unit.INSTANCE;
            case 24:
                RD8 rd8 = (RD8) obj;
                r3 = (5fQ) this.A00;
                numA0v = rd8 != null ? rd8.A02 : null;
                r3.G2a(numA0v);
                return Unit.INSTANCE;
            case 25:
                objEmit = ((5jS) this.A00).Fch(obj, r36);
                if (objEmit == 1HI.A02) {
                    return objEmit;
                }
                return Unit.INSTANCE;
            case 26:
                C2374Lax c2374Lax = (C2374Lax) obj;
                LFH lfh = (LFH) this.A00;
                LithoView lithoView2 = lfh.A00;
                if (lithoView2 != null) {
                    FbUserSession fbUserSessionA0E = Fv3.A0E(lfh.A04);
                    MigColorScheme migColorScheme = lfh.A01;
                    if (migColorScheme == null) {
                        csz.A0x("darkColorScheme");
                        throw 0S4.createAndThrow();
                    }
                    List list7 = c2374Lax.A00;
                    UFc uFc = (UFc) 19I.A0F(lfh.A02);
                    Ui3 ui3 = lfh.A03;
                    4HX.A1O(fbUserSessionA0E, list7, uFc);
                    csz.A0h(ui3);
                    C2935Lkx c2935Lkx = new C2935Lkx();
                    c2935Lkx.A00 = fbUserSessionA0E;
                    c2935Lkx.A03 = migColorScheme;
                    c2935Lkx.A04 = list7;
                    c2935Lkx.A02 = uFc;
                    c2935Lkx.A01 = ui3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView2.A12(c2935Lkx);
                }
                return Unit.INSTANCE;
            case 27:
                ((09m) this.A00).A1I(((C2358Lah) obj).A00);
                return Unit.INSTANCE;
            case 28:
                MIK mik = (MIK) obj;
                if (!(mik instanceof C3840Lze)) {
                    throw 18k.A1A();
                }
                metaAiThreadSummaryBottomSheet = (MetaAiThreadSummaryBottomSheet) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                5Hh r12 = metaAiThreadSummaryBottomSheet.A01;
                if (r12 != null) {
                    r12.Amc(AiSummaryAppliedEvent.A00);
                }
                boolean zA1Y = 18k.A1Y(AbstractC1600L6t.A0U(metaAiThreadSummaryBottomSheet.A06), 72339459861514586L);
                5Hh r13 = metaAiThreadSummaryBottomSheet.A01;
                if (!zA1Y) {
                    if (r13 != null) {
                        r13.Amc(ReplaceTextEvent.A00(((C3840Lze) mik).A00, "ai_summary_reply", (String) null));
                    }
                    r13 = metaAiThreadSummaryBottomSheet.A01;
                    if (r13 != null) {
                        sendMessageEventA01 = FocusTextEvent.A04;
                        r13.Amc(sendMessageEventA01);
                    }
                } else if (r13 != null) {
                    AlO alO = new AlO();
                    alO.A02 = ((C3840Lze) mik).A00;
                    sendMessageEventA01 = SendMessageEvent.A01(alO, "ai_summary_reply");
                    r13.Amc(sendMessageEventA01);
                }
                metaAiThreadSummaryBottomSheet.A1O();
                return Unit.INSTANCE;
            case 29:
            case 30:
                Fuj fuj = (Fuj) this.A00;
                C3844Lzi c3844Lzi = new C3844Lzi();
                c3844Lzi.A00 = obj;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                objEmit = fuj.emit(c3844Lzi, r36);
                if (objEmit == 1HI.A02) {
                    return objEmit;
                }
                return Unit.INSTANCE;
            case 31:
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A00;
                C2524Lds c2524Lds = notesCreationFragment.A0D;
                if (c2524Lds == null) {
                    AbstractC1600L6t.A1E();
                    throw 0S4.createAndThrow();
                }
                NotesCreationFragment.A0K(c2524Lds, notesCreationFragment);
                return Unit.INSTANCE;
            case 32:
                C1791LFi c1791LFi = (C1791LFi) this.A00;
                CallerContext callerContext = C1791LFi.A0x;
                C2524Lds c2524Lds2 = c1791LFi.A09;
                if (c2524Lds2 == null) {
                    AbstractC1600L6t.A1E();
                    throw 0S4.createAndThrow();
                }
                C1791LFi.A0H(c2524Lds2, c1791LFi);
                return Unit.INSTANCE;
            case 33:
                boolean zA1V6 = 001.A1V(obj);
                C1791LFi c1791LFi2 = (C1791LFi) this.A00;
                CallerContext callerContext2 = C1791LFi.A0x;
                if (zA1V6) {
                    FrameLayout frameLayout = c1791LFi2.A05;
                    if (frameLayout != null) {
                        19I.A0F(c1791LFi2.A0k);
                        if (c1791LFi2.A06 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            0ry r14 = (0ry) 19I.A0F(c1791LFi2.A0e);
                            csz.A0o(r14);
                            boolean zA1Y2 = 18k.A1Y(1B2.A06(), r14 == 0ry.A05 ? 72342728330391650L : 72342522175499664L);
                            View view7 = c1791LFi2.A07;
                            View view8 = view7;
                            if (zA1Y2) {
                                if (view7 == null) {
                                    View lithoView3 = new LithoView(18l.A08(frameLayout), (AttributeSet) null);
                                    1PS r15 = ((LithoView) lithoView3).A0B;
                                    20b r16 = ComponentTree.A05(r15);
                                    r16.A07 = new 4o0(c1791LFi2);
                                    r16.A02 = c1791LFi2;
                                    r16.A01(04s.A00(r15.A03.A01).A00);
                                    AbstractC1600L6t.A1S(r16, lithoView3);
                                    FrameLayout.LayoutParams layoutParamsA0Q = AbstractC1602L6v.A0Q();
                                    layoutParamsA0Q.gravity = 8388691;
                                    lithoView3.setLayoutParams(layoutParamsA0Q);
                                    19I.A0F(c1791LFi2.A0k);
                                    if (c1791LFi2.A06 == null) {
                                        csz.A0x("fbUserSession");
                                    } else {
                                        lithoView3.A12(new C3278LqU(C6611NOi.A03(c1791LFi2, 47), ((LDF) c1791LFi2.A0s.getValue()).A03, 2OW.A04((0ry) 19I.A0F(c1791LFi2.A0e))));
                                        frameLayout.addView(lithoView3);
                                        c1791LFi2.A07 = lithoView3;
                                        view8 = lithoView3;
                                    }
                                }
                                i6 = 0;
                                view6 = view8;
                                view6.setVisibility(i6);
                            } else if (view7 != null) {
                                frameLayout.removeView(view7);
                                ComponentTree componentTree = ((LithoView) view7).A01;
                                if (componentTree != null) {
                                    componentTree.A0S();
                                }
                                c1791LFi2.A07 = null;
                            }
                        }
                        throw 0S4.createAndThrow();
                    }
                } else {
                    View view9 = c1791LFi2.A07;
                    if (view9 != null) {
                        i6 = 8;
                        view6 = view9;
                        view6.setVisibility(i6);
                    }
                }
                return Unit.INSTANCE;
            case 34:
                C2519LdU c2519LdU = (C2519LdU) obj;
                C1791LFi c1791LFi3 = (C1791LFi) this.A00;
                CallerContext callerContext3 = C1791LFi.A0x;
                C2524Lds c2524Lds3 = c1791LFi3.A09;
                if (c2524Lds3 == null) {
                    AbstractC1600L6t.A1E();
                    throw 0S4.createAndThrow();
                }
                C1791LFi.A0H(c2524Lds3, c1791LFi3);
                if (c1791LFi3.A0N) {
                    if (!c2519LdU.A0K) {
                        z26 = c2519LdU.A0D;
                    }
                    Boolean bool = c1791LFi3.A0D;
                    Boolean boolValueOf = Boolean.valueOf(z26);
                    if (!boolValueOf.equals(bool)) {
                        c1791LFi3.A0D = boolValueOf;
                        function1 = c1791LFi3.A0G;
                        obj9 = boolValueOf;
                        if (function1 != null) {
                            function1.invoke(obj9);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 35:
                C1791LFi c1791LFi4 = (C1791LFi) this.A00;
                Yoq yoq7 = C1791LFi.A06(c1791LFi4).A0r;
                if (yoq7.getValue() == MBL.COMPLETED_PENDING_VIEW) {
                    Dhh.A1I(yoq7, MBL.IDLE);
                    c1791LFi4.A0o.A03 = 0Rv.A01;
                    C1791LFi.A0N(c1791LFi4);
                    C2524Lds c2524Lds4 = c1791LFi4.A09;
                    if (c2524Lds4 == null) {
                        AbstractC1600L6t.A1E();
                        throw 0S4.createAndThrow();
                    }
                    C1791LFi.A0H(C2524Lds.A03(c2524Lds4, null, null, null, null, null, 49151, false, false, false, true), c1791LFi4);
                    C1791LFi.A0e(c1791LFi4, true);
                }
                return Unit.INSTANCE;
            case 36:
                statusVoiceRecorderSheetFragment = (StatusVoiceRecorderSheetFragment) this.A00;
                4OV r17 = StatusVoiceRecorderSheetFragment.A03;
                int iOrdinal = ((EnumC4074MAu) obj).ordinal();
                if (iOrdinal == 0) {
                    i5 = 2132038504;
                } else {
                    if (iOrdinal != 1) {
                        throw 18k.A1A();
                    }
                    i5 = 2132038515;
                }
                RfF.A00(HqA.A02(statusVoiceRecorderSheetFragment, 213720), Fv4.A0m(statusVoiceRecorderSheetFragment, i5));
                if (csz.areEqual(((StatusVoiceRecorderViewModel) statusVoiceRecorderSheetFragment.A02.getValue()).A05.A09.getValue(), M1X.A00)) {
                    statusVoiceRecorderSheetFragment.A1P();
                }
                return Unit.INSTANCE;
            case 37:
                190.A03(213720);
                Fragment fragment = (Fragment) this.A00;
                RfF.A00(fragment.requireContext(), Fv4.A0m(fragment, 2132038508));
                return Unit.INSTANCE;
            case 38:
                statusVoiceRecorderSheetFragment = (09m) this.A00;
                4OV r18 = StatusVoiceRecorderSheetFragment.A03;
                csz.A0n(obj);
                Bundle bundleA06 = 001.A06();
                4OV r19 = StatusVoiceRecorderSheetFragment.A03;
                0V3[] r20 = StatusElementModel$StatusAudioElementModel.A06;
                bundleA06.putString("element", r19.A02(obj, fV4.A00));
                statusVoiceRecorderSheetFragment.getParentFragmentManager().A1T("status_voice_recorder_result", bundleA06);
                statusVoiceRecorderSheetFragment.A1P();
                return Unit.INSTANCE;
            case 39:
                MIU miu = (MIU) obj;
                StatusVoiceRecorderSheetFragment statusVoiceRecorderSheetFragment2 = (StatusVoiceRecorderSheetFragment) this.A00;
                4OV r21 = StatusVoiceRecorderSheetFragment.A03;
                if (!csz.areEqual(miu, M1X.A00)) {
                    if (miu instanceof M1V) {
                        j = ((M1V) miu).A00;
                    } else {
                        if (!(miu instanceof M1W)) {
                            throw 18k.A1A();
                        }
                        j = ((M1W) miu).A00;
                    }
                    z25 = j > 3000;
                }
                statusVoiceRecorderSheetFragment2.A1I(!z25);
                statusVoiceRecorderSheetFragment2.A01.A06(z25);
                return Unit.INSTANCE;
            case 40:
                MIU miu2 = (MIU) obj;
                boolean z29 = miu2 instanceof M1W;
                StatusVoiceRecorderViewModel statusVoiceRecorderViewModel = (StatusVoiceRecorderViewModel) this.A00;
                if (z29) {
                    C4822McE c4822McE = statusVoiceRecorderViewModel.A04;
                    File file = ((M1W) miu2).A01;
                    csz.A0q(file, 0);
                    c4822McE.A03();
                    MediaPlayer mediaPlayer = (MediaPlayer) c4822McE.A01.invoke();
                    try {
                        mediaPlayer.setDataSource(file.getPath());
                        mediaPlayer.setOnPreparedListener(new C5404Mno(c4822McE, 0));
                        mediaPlayer.setOnCompletionListener(new C5399Mnj(c4822McE, 3));
                        mediaPlayer.setOnErrorListener(new C5402Mnm(c4822McE, 3));
                        mediaPlayer.prepareAsync();
                        c4822McE.A00 = mediaPlayer;
                    } catch (IOException | RuntimeException unused) {
                        mediaPlayer.release();
                        Dhh.A1I(c4822McE.A04, new C2504LdF(0.0f, false, true));
                    }
                    break;
                } else {
                    statusVoiceRecorderViewModel.A04.A03();
                }
                return Unit.INSTANCE;
            case 41:
                boolean zA1V7 = 001.A1V(obj);
                StatusVoiceRecorderViewModel statusVoiceRecorderViewModel2 = (StatusVoiceRecorderViewModel) this.A00;
                C4354MMe c4354MMe = statusVoiceRecorderViewModel2.A03;
                if (!zA1V7) {
                    c4354MMe.A00();
                } else if (!c4354MMe.A01()) {
                    boolean z30 = statusVoiceRecorderViewModel2.A05.A09.getValue() instanceof M1V;
                    statusVoiceRecorderViewModel2.A03();
                    if (z30) {
                        r2 = statusVoiceRecorderViewModel2.A07;
                        enumC4074MAu = EnumC4074MAu.MIC_UNAVAILABLE;
                    } else {
                        r2 = statusVoiceRecorderViewModel2.A08;
                        enumC4074MAu = Unit.INSTANCE;
                    }
                    r2.G1D(enumC4074MAu);
                }
                return Unit.INSTANCE;
            case 42:
                if (!(obj instanceof 5wn)) {
                    ((1G5) this.A00).element = obj;
                }
                return Unit.INSTANCE;
            case 43:
                java.util.Map map = (java.util.Map) obj;
                StatusViewerViewModel statusViewerViewModel = (StatusViewerViewModel) this.A00;
                statusViewerViewModel.A0B = map;
                if (statusViewerViewModel.A0L.retainAll(map.keySet())) {
                    StatusViewerViewModel.A04(statusViewerViewModel, statusViewerViewModel.A0A);
                }
                StatusViewerViewModel.A02(statusViewerViewModel);
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                MetaAiVoiceState metaAiVoiceState2 = (MetaAiVoiceState) obj;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A00;
                Integer numA0v2 = metaAiVoiceState2 != null ? 7Br.A0v(metaAiVoiceState2.state) : null;
                boolean z31 = true;
                if (!metaAiRsysSdkRealTimeSession.A03 && (numA0v2 == null || ((iIntValue = numA0v2.intValue()) != 1 && iIntValue != 2 && iIntValue != 3))) {
                    z31 = false;
                }
                metaAiRsysSdkRealTimeSession.A03 = z31;
                return Unit.INSTANCE;
            case 45:
                if (r36 instanceof NGb) {
                    z24 = ((NGb) r36).$t == 0;
                }
                if (z24) {
                    nGb = (NGb) r36;
                    int i14 = nGb.A01;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        nGb.A01 = i14 - Integer.MIN_VALUE;
                    } else {
                        nGb = new NGb(this, r36, 0);
                    }
                } else {
                    nGb = new NGb(this, r36, 0);
                }
                obj4 = nGb.A05;
                r4 = 1HI.A02;
                int i15 = nGb.A01;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj4);
                    return Unit.INSTANCE;
                }
                04M.A01(obj4);
                sen = (Sen) this.A00;
                MetaAiVoiceState metaAiVoiceState3 = (MetaAiVoiceState) obj;
                obj8 = (metaAiVoiceState3 == null || (metaAiUserContent = metaAiVoiceState3.userContent) == null || (metaAiCaption = metaAiUserContent.caption) == null) ? null : metaAiCaption.text;
                if (NGb.A00(obj8, nGb, sen) == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 46:
                if (obj != null) {
                    M8S m8s = (M8S) this.A00;
                    ((LDU) m8s.A03.getValue()).A0C.Fpa((Object) null);
                    m8s.A0O(null);
                }
                return Unit.INSTANCE;
            case 47:
                if (!csz.areEqual(obj, C5094Mgu.A00)) {
                    throw 18k.A1A();
                }
                metaAiThreadSummaryBottomSheet = (09m) this.A00;
                metaAiThreadSummaryBottomSheet.A1O();
                return Unit.INSTANCE;
            case 48:
                C5333Mmd c5333Mmd = (C5333Mmd) obj;
                BaseArenaMarketBottomSheetFragment baseArenaMarketBottomSheetFragment = (BaseArenaMarketBottomSheetFragment) this.A00;
                C5333Mmd c5333Mmd2 = baseArenaMarketBottomSheetFragment.A01;
                Integer num4 = c5333Mmd2 != null ? c5333Mmd2.A07 : null;
                Integer num5 = c5333Mmd.A07;
                if (num4 != num5 && num5 == 0Rv.A00 && (view5 = ((Fragment) baseArenaMarketBottomSheetFragment).mView) != null) {
                    Dialog dialogA1B = baseArenaMarketBottomSheetFragment.A1B();
                    if (dialogA1B != null && (currentFocus = dialogA1B.getCurrentFocus()) != null) {
                        currentFocus.clearFocus();
                    }
                    Dialog dialogA1B2 = baseArenaMarketBottomSheetFragment.A1B();
                    if (dialogA1B2 != null && (window = dialogA1B2.getWindow()) != null) {
                        new 0Wi(view5, window).A01(8);
                    }
                }
                baseArenaMarketBottomSheetFragment.A01 = c5333Mmd;
                C1747LDa c1747LDaA0l = AbstractC1601L6u.A0l(baseArenaMarketBottomSheetFragment);
                C1747LDa.A0F(c1747LDaA0l, c5333Mmd);
                if (c1747LDaA0l.A0X) {
                    InterfaceC6677NQx interfaceC6677NQx = c5333Mmd.A02;
                    if (!(interfaceC6677NQx instanceof C6008MzI)) {
                        c1747LDaA0l.A0X = false;
                        c1747LDaA0l.A0R = false;
                        MZt mZt = c1747LDaA0l.A05;
                        if (mZt != null) {
                            mZt.A00(c5333Mmd, interfaceC6677NQx instanceof C6007MzH ? new IllegalStateException() : null);
                        }
                    }
                }
                C1747LDa.A0E(c1747LDaA0l);
                BaseArenaMarketBottomSheetFragment.A03(baseArenaMarketBottomSheetFragment, c5333Mmd);
                return Unit.INSTANCE;
            case 49:
                C4012M8j c4012M8j = (C4012M8j) this.A00;
                if (QJb.A10(HqC.A1B(c4012M8j.getChildFragmentManager())) instanceof C3902M3s) {
                    c5341MmlA00 = c4012M8j.Bjn().A03();
                    abstractC3907M3x = c4012M8j;
                } else {
                    c5341MmlA00 = C4012M8j.A01(c4012M8j);
                    abstractC3907M3x = c4012M8j;
                }
                abstractC3907M3x.A0N(c5341MmlA00);
                return Unit.INSTANCE;
            case 50:
                if (obj == MAT.Close) {
                    AbstractC1601L6u.A1V(this.A00);
                }
                return Unit.INSTANCE;
            case 51:
                AbstractC4260MIj abstractC4260MIj = (AbstractC4260MIj) obj;
                if (!(abstractC4260MIj instanceof M4G)) {
                    if (!(abstractC4260MIj instanceof M4H)) {
                        throw 18k.A1A();
                    }
                    LDD ldd = (LDD) this.A00;
                    M4H m4h = (M4H) abstractC4260MIj;
                    boolean z32 = MUL.A00(m4h.A02, 18m.A0k(AbstractC1600L6t.A0V(ldd.A01), 72903848630223187L)) || ((str12 = m4h.A03) != null && (QJX.A1F(str12, "stp=dst-mp4") || QJX.A1F(str12, ".mp4")));
                    Yoq yoq8 = ldd.A09;
                    while (true) {
                        Object value28 = yoq8.getValue();
                        C4827McJ c4827McJ2 = (C4827McJ) value28;
                        List list8 = c4827McJ2.A06;
                        ArrayList arrayListA06 = 39B.A02(list8);
                        Iterator it9 = list8.iterator();
                        int i16 = 0;
                        while (true) {
                            if (it9.hasNext()) {
                                Object next4 = it9.next();
                                int i17 = i16 + 1;
                                if (i16 >= 0) {
                                    M7D m7d = (M7D) next4;
                                    if (i16 == c4827McJ2.A00) {
                                        String str21 = m4h.A03;
                                        String str22 = m4h.A04;
                                        String str23 = m4h.A07;
                                        Integer num6 = m4h.A01;
                                        Integer num7 = m4h.A00;
                                        String str24 = m7d.A03;
                                        csz.A0n(str21);
                                        csz.A0q(str24, 1);
                                        m7d = new M7D();
                                        m7d.A05 = str21;
                                        m7d.A03 = str24;
                                        m7d.A02 = str22;
                                        m7d.A04 = str23;
                                        m7d.A01 = num6;
                                        m7d.A00 = num7;
                                        m7d.A06 = z32;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                    arrayListA06.add(m7d);
                                    i16 = i17;
                                }
                            } else if (yoq8.AYl(value28, C4827McJ.A00(m4h.A01, m4h.A00, m4h.A03, m4h.A04, m4h.A07, arrayListA06, c4827McJ2.A00, false, z32))) {
                                Yoq yoq9 = ldd.A08;
                                do {
                                    value23 = yoq9.getValue();
                                    String str25 = m4h.A05;
                                    String str26 = m4h.A06;
                                    csz.A0o(str25);
                                    csz.A0f(str26);
                                    c4775MbS = new C4775MbS();
                                    c4775MbS.A02 = true;
                                    c4775MbS.A00 = str25;
                                    c4775MbS.A01 = str26;
                                } while (!AbstractC1600L6t.A1a(value23, c4775MbS, yoq9));
                            }
                        }
                    }
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                LDD ldd2 = (LDD) this.A00;
                Yoq yoq10 = ldd2.A09;
                do {
                    value24 = yoq10.getValue();
                    c4827McJ = (C4827McJ) value24;
                } while (!yoq10.AYl(value24, C4827McJ.A00(c4827McJ.A02, c4827McJ.A01, c4827McJ.A03, c4827McJ.A04, c4827McJ.A05, c4827McJ.A06, c4827McJ.A00, false, c4827McJ.A07)));
                Yoq yoq11 = ldd2.A08;
                do {
                    value25 = yoq11.getValue();
                    C4775MbS c4775MbS3 = (C4775MbS) value25;
                    String str27 = c4775MbS3.A00;
                    String str28 = c4775MbS3.A01;
                    csz.A0o(str27);
                    csz.A0f(str28);
                    c4775MbS2 = new C4775MbS();
                    c4775MbS2.A02 = true;
                    c4775MbS2.A00 = str27;
                    c4775MbS2.A01 = str28;
                } while (!AbstractC1600L6t.A1a(value25, c4775MbS2, yoq11));
                return Unit.INSTANCE;
            case 52:
                C5289Mld c5289Mld2 = (C5289Mld) obj;
                Yod yod2 = c5289Mld2.A06;
                if (!yod2.isEmpty()) {
                    Yoq yoq12 = ((C5335Mmf) this.A00).A02;
                    do {
                        value22 = yoq12.getValue();
                        c5289Mld = (C5289Mld) value22;
                        if (c5289Mld == null) {
                            c5289Mld = new C5289Mld(MEK.Loading, "featured_characters");
                        }
                    } while (!yoq12.AYl(value22, C5289Mld.A00(c5289Mld2.A01, c5289Mld2, c5289Mld, C5335Mmf.A06(L82.A01(86), c5289Mld.A06, yod2))));
                }
                return Unit.INSTANCE;
            case 53:
                C5335Mmf c5335Mmf = (C5335Mmf) this.A00;
                C5335Mmf.A08(c5335Mmf, "YOUR_AIS", C6615NOm.A04(obj, c5335Mmf, 35));
                return Unit.INSTANCE;
            case 54:
                8Jm r22 = (afs) obj;
                boolean z33 = r22 instanceof M4F;
                AiStudioSearchDataRepository aiStudioSearchDataRepository = (AiStudioSearchDataRepository) this.A00;
                MZZ mzz = (MZZ) aiStudioSearchDataRepository.A03.getValue();
                String str29 = z33 ? "fetch_search_global_null_state_failed" : "fetch_search_global_null_state_success";
                QuickPerformanceLogger quickPerformanceLogger = mzz.A00;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerPoint(921185940, str29);
                }
                if ((r22 instanceof 8Jm) && (r0 = r22) != null && (r1 = (63B) r0.A00) != null && (interfaceC6790NVl = (InterfaceC6790NVl) r1.Cue()) != null) {
                    interfaceC6865NYiDe3 = interfaceC6790NVl.De3();
                    if (interfaceC6865NYiDe3 != null && (interfaceC6789NVkCmp = interfaceC6865NYiDe3.Cmp()) != null && (immutableListBZF = interfaceC6789NVkCmp.BZF()) != null) {
                        ArrayList arrayListA0z4 = 001.A0z();
                        Iterator it10 = immutableListBZF.iterator();
                        while (it10.hasNext()) {
                            InterfaceC6787NVi interfaceC6787NViCQ8 = ((InterfaceC6788NVj) it10.next()).CQ8();
                            if (interfaceC6787NViCQ8 != null) {
                                arrayListA0z4.add(interfaceC6787NViCQ8.ACz());
                            }
                        }
                        i9fVarA06 = EyS.A05(arrayListA0z4);
                        if (i9fVarA06 == null) {
                        }
                    }
                    yoq4 = aiStudioSearchDataRepository.A07;
                    do {
                        value21 = yoq4.getValue();
                        if (i9fVarA06.isEmpty()) {
                            mek = MEK.Failed;
                        } else {
                            mek = MEK.Success;
                        }
                        if (interfaceC6865NYiDe3 != null || (mf3Cmw = interfaceC6865NYiDe3.Cmw()) == null) {
                            num2 = null;
                        } else {
                            int iOrdinal2 = mf3Cmw.ordinal();
                            num2 = iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : 0Rv.A01 : 0Rv.A00;
                        }
                    } while (!yoq4.AYl(value21, new C5245MkV(mek, num2, "", null, null, i9fVarA06, false)));
                    return Unit.INSTANCE;
                }
                interfaceC6865NYiDe3 = null;
                i9fVarA06 = huj.A01;
                yoq4 = aiStudioSearchDataRepository.A07;
                do {
                    value21 = yoq4.getValue();
                    if (i9fVarA06.isEmpty()) {
                        mek = MEK.Failed;
                    } else {
                        mek = MEK.Success;
                    }
                    if (interfaceC6865NYiDe3 != null) {
                        num2 = null;
                    } else {
                        num2 = null;
                    }
                } while (!yoq4.AYl(value21, new C5245MkV(mek, num2, "", null, null, i9fVarA06, false)));
                return Unit.INSTANCE;
            case 55:
                C5241MkN c5241MkN = (C5241MkN) obj;
                i9f i9fVarA07 = EyS.A05(c5241MkN.A02.values());
                ArrayList<C5289Mld> arrayListA0z5 = 001.A0z();
                for (Object obj10 : i9fVarA07) {
                    C5289Mld c5289Mld3 = (C5289Mld) obj10;
                    if (c5289Mld3.A01.A00() || !c5289Mld3.A06.isEmpty() || !c5289Mld3.A05.isEmpty()) {
                        AbstractC1602L6v.A1T(c5289Mld3.A04, obj10, "featured_characters", arrayListA0z5);
                    }
                }
                C1739LCk c1739LCk = (C1739LCk) this.A00;
                ArrayList arrayListA07 = 39B.A02(arrayListA0z5);
                for (C5289Mld c5289Mld4 : arrayListA0z5) {
                    arrayListA07.add(A01(c5289Mld4.A00, c5289Mld4.A04, AbstractC4946MeG.A01(c1739LCk.A00, c5289Mld4), c5289Mld4.A06));
                }
                i9f i9fVarA08 = EyS.A05(arrayListA07);
                int iOrdinal3 = c1739LCk.A02.A04.ordinal();
                if (iOrdinal3 == 0) {
                    arrayListA0z = 001.A0z();
                    Iterator it11 = i9fVarA07.iterator();
                    while (true) {
                        if (!it11.hasNext()) {
                            i9fVarA05 = EyS.A05(arrayListA0z);
                            yoq3 = c1739LCk.A04;
                            do {
                                value20 = yoq3.getValue();
                                C5153Mhs c5153Mhs2 = (C5153Mhs) value20;
                                MEK mek2 = c5241MkN.A00;
                                int i18 = c5153Mhs2.A03;
                                int i19 = c5153Mhs2.A02;
                                boolean z34 = c5153Mhs2.A08;
                                int i20 = c5153Mhs2.A00;
                                String str30 = c5153Mhs2.A05;
                                int i21 = c5153Mhs2.A01;
                                csz.A0o(i9fVarA08);
                                csz.A0f(i9fVarA05);
                                c5153Mhs = new C5153Mhs();
                                c5153Mhs.A04 = mek2;
                                c5153Mhs.A07 = i9fVarA08;
                                c5153Mhs.A06 = i9fVarA05;
                                c5153Mhs.A03 = i18;
                                c5153Mhs.A02 = i19;
                                c5153Mhs.A08 = z34;
                                c5153Mhs.A00 = i20;
                                c5153Mhs.A05 = str30;
                                c5153Mhs.A01 = i21;
                            } while (!AbstractC1600L6t.A1a(value20, c5153Mhs, yoq3));
                            return Unit.INSTANCE;
                        }
                        C5289Mld c5289Mld5 = (C5289Mld) it11.next();
                        Yod yod3 = c5289Mld5.A06;
                        ArrayList arrayListA08 = 39B.A02(yod3);
                        Iterator it12 = yod3.iterator();
                        boolean z35 = false;
                        int i22 = 0;
                        while (true) {
                            if (it12.hasNext()) {
                                Object next5 = it12.next();
                                int i23 = i22 + 1;
                                if (i22 >= 0) {
                                    MQG mqg = (MQG) next5;
                                    arrayListA08.add(AbstractC4946MeG.A00(c5289Mld5.A00, mqg, Integer.valueOf(i22), c5289Mld5.A04, mqg.A0B, 002.A0o(i22 % 2)));
                                    i22 = i23;
                                }
                            } else {
                                Yod yod4 = c5289Mld5.A05;
                                ArrayList arrayListA09 = 39B.A02(yod4);
                                Iterator it13 = yod4.iterator();
                                int iA0B = 0;
                                while (true) {
                                    if (it13.hasNext()) {
                                        Object next6 = it13.next();
                                        int i24 = iA0B + 1;
                                        if (iA0B >= 0) {
                                            MOA moa = (MOA) next6;
                                            String str31 = c5289Mld5.A04;
                                            gcE gce = c5289Mld5.A00;
                                            Integer numValueOf = Integer.valueOf(iA0B);
                                            boolean zA0o = 002.A0o(iA0B % 2);
                                            csz.A0q(moa, 0);
                                            String str32 = moa.A00;
                                            String str33 = moa.A02;
                                            if (str33 == null) {
                                                str33 = "";
                                            }
                                            String str34 = moa.A01;
                                            csz.A0q(str32, 0);
                                            M4N m4n = new M4N(str32, str31, false);
                                            m4n.A04 = str32;
                                            m4n.A03 = str33;
                                            m4n.A06 = zA0o;
                                            m4n.A02 = str34;
                                            m4n.A05 = str31;
                                            m4n.A00 = gce;
                                            m4n.A01 = numValueOf;
                                            iA0B = AbstractC1600L6t.A0B(m4n, arrayListA09, i24);
                                        }
                                    } else {
                                        boolean zA00 = c5289Mld5.A01.A00();
                                        if ((zA00 || !arrayListA08.isEmpty() || !arrayListA09.isEmpty()) && !"featured_characters".equals(c5289Mld5.A04)) {
                                            z35 = true;
                                        }
                                        String str35 = c5289Mld5.A04;
                                        boolean zEquals = "RECENTS_SECTION_ID".equals(str35);
                                        gcE gce2 = c5289Mld5.A00;
                                        if (zEquals) {
                                            m4qA01 = A01(gce2, str35, c1739LCk.A00.getString(2132018689), yod3);
                                            if (zA00) {
                                                M4K m4k2 = new M4K("recents_ais_list", "RECENTS_SECTION_ID", true);
                                                m4k2.A00 = "recents_ais_list";
                                                m4k2.A01 = "RECENTS_SECTION_ID";
                                                obj6 = m4k2;
                                            } else {
                                                i9f i9fVarA09 = EyS.A05(QJb.A1S(arrayListA08, 8));
                                                csz.A0f(i9fVarA09);
                                                M4L m4l = new M4L("recents_ais_list", "RECENTS_SECTION_ID", true);
                                                m4l.A00 = "recents_ais_list";
                                                m4l.A01 = "RECENTS_SECTION_ID";
                                                m4l.A02 = i9fVarA09;
                                                obj6 = m4l;
                                            }
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            listA1S = Collections.singletonList(obj6);
                                        } else if (gce2 == gcE.A03 || gce2 == gcE.A08) {
                                            m4qA01 = A01(gce2, str35, String.valueOf(c5289Mld5.A03), yod4);
                                            listA1S = QJb.A1S(arrayListA09, 6);
                                        } else {
                                            m4qA01 = A01(gce2, str35, String.valueOf(c5289Mld5.A03), yod3);
                                            listA1S = QJb.A1S(arrayListA08, 6);
                                        }
                                        if (z35) {
                                            arrayListA0z.add(m4qA01);
                                            arrayListA0z.addAll(listA1S);
                                        }
                                    }
                                }
                            }
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                    }
                }
                if (iOrdinal3 == 1) {
                    ArrayList arrayListA0z6 = 001.A0z();
                    for (Object obj11 : i9fVarA07) {
                        C5289Mld c5289Mld6 = (C5289Mld) obj11;
                        if (c5289Mld6.A01.A00() || !c5289Mld6.A06.isEmpty()) {
                            AbstractC1602L6v.A1T(c5289Mld6.A04, obj11, "featured_characters", arrayListA0z6);
                        }
                    }
                    arrayListA0z = 39B.A02(arrayListA0z6);
                    Iterator it14 = arrayListA0z6.iterator();
                    while (true) {
                        if (!it14.hasNext()) {
                            i9fVarA05 = EyS.A05(arrayListA0z);
                            yoq3 = c1739LCk.A04;
                            do {
                                value20 = yoq3.getValue();
                                C5153Mhs c5153Mhs3 = (C5153Mhs) value20;
                                MEK mek3 = c5241MkN.A00;
                                int i110 = c5153Mhs3.A03;
                                int i111 = c5153Mhs3.A02;
                                boolean z36 = c5153Mhs3.A08;
                                int i25 = c5153Mhs3.A00;
                                String str36 = c5153Mhs3.A05;
                                int i26 = c5153Mhs3.A01;
                                csz.A0o(i9fVarA08);
                                csz.A0f(i9fVarA05);
                                c5153Mhs = new C5153Mhs();
                                c5153Mhs.A04 = mek3;
                                c5153Mhs.A07 = i9fVarA08;
                                c5153Mhs.A06 = i9fVarA05;
                                c5153Mhs.A03 = i110;
                                c5153Mhs.A02 = i111;
                                c5153Mhs.A08 = z36;
                                c5153Mhs.A00 = i25;
                                c5153Mhs.A05 = str36;
                                c5153Mhs.A01 = i26;
                            } while (!AbstractC1600L6t.A1a(value20, c5153Mhs, yoq3));
                            return Unit.INSTANCE;
                        }
                        C5289Mld c5289Mld7 = (C5289Mld) it14.next();
                        MEK mek4 = c5289Mld7.A01;
                        String str37 = c5289Mld7.A04;
                        String strA01 = AbstractC4946MeG.A01(c1739LCk.A00, c5289Mld7);
                        C5138Mhd c5138Mhd = c5289Mld7.A02;
                        C4799Mbq c4799Mbq = new C4799Mbq(mek4, str37, strA01, c5138Mhd.A00, c5138Mhd.A01);
                        Yod yod5 = c5289Mld7.A06;
                        ArrayList arrayListA010 = 39B.A02(yod5);
                        Iterator it15 = yod5.iterator();
                        int i27 = 0;
                        while (true) {
                            if (it15.hasNext()) {
                                Object next7 = it15.next();
                                int i28 = i27 + 1;
                                if (i27 < 0) {
                                    3Bc.A0L();
                                    throw 0S4.createAndThrow();
                                }
                                MQG mqg2 = (MQG) next7;
                                arrayListA010.add(AbstractC4946MeG.A00(c5289Mld7.A00, mqg2, Integer.valueOf(i27), str37, mqg2.A0B, 002.A0o(i27 % 2)));
                                i27 = i28;
                            } else {
                                i9f i9fVarA010 = EyS.A05(arrayListA010);
                                csz.A0o(i9fVarA010);
                                String str38 = c4799Mbq.A02;
                                M4J m4j = new M4J(str38, str38, false);
                                m4j.A00 = c4799Mbq;
                                m4j.A01 = i9fVarA010;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(m4j);
                            }
                        }
                    }
                } else if (iOrdinal3 == 2) {
                    arrayListA0z = 001.A0z();
                    Iterator it16 = i9fVarA07.iterator();
                    while (true) {
                        if (!it16.hasNext()) {
                            i9fVarA05 = EyS.A05(arrayListA0z);
                            yoq3 = c1739LCk.A04;
                            do {
                                value20 = yoq3.getValue();
                                C5153Mhs c5153Mhs4 = (C5153Mhs) value20;
                                MEK mek5 = c5241MkN.A00;
                                int i112 = c5153Mhs4.A03;
                                int i113 = c5153Mhs4.A02;
                                boolean z37 = c5153Mhs4.A08;
                                int i29 = c5153Mhs4.A00;
                                String str39 = c5153Mhs4.A05;
                                int i210 = c5153Mhs4.A01;
                                csz.A0o(i9fVarA08);
                                csz.A0f(i9fVarA05);
                                c5153Mhs = new C5153Mhs();
                                c5153Mhs.A04 = mek5;
                                c5153Mhs.A07 = i9fVarA08;
                                c5153Mhs.A06 = i9fVarA05;
                                c5153Mhs.A03 = i112;
                                c5153Mhs.A02 = i113;
                                c5153Mhs.A08 = z37;
                                c5153Mhs.A00 = i29;
                                c5153Mhs.A05 = str39;
                                c5153Mhs.A01 = i210;
                            } while (!AbstractC1600L6t.A1a(value20, c5153Mhs, yoq3));
                            return Unit.INSTANCE;
                        }
                        C5289Mld c5289Mld8 = (C5289Mld) it16.next();
                        String str40 = c5289Mld8.A04;
                        String str41 = "featured_characters";
                        if ("featured_characters".equals(str40)) {
                            Yod<MQG> yod6 = c5289Mld8.A06;
                            ArrayList arrayListA011 = 39B.A02(yod6);
                            for (MQG mqg3 : yod6) {
                                csz.A0n(mqg3);
                                String str42 = mqg3.A07;
                                String str43 = mqg3.A0B;
                                MNG mng = mqg3.A01;
                                String str44 = mng != null ? mng.A00 : null;
                                String str45 = mqg3.A09;
                                int i30 = mqg3.A00;
                                boolean z38 = mqg3.A0I;
                                String str46 = mqg3.A0A;
                                String str47 = mqg3.A0E;
                                MPM mpm = mqg3.A02;
                                String str48 = mpm.A00;
                                String str49 = mpm.A02;
                                boolean z39 = mqg3.A0G;
                                String str50 = mqg3.A0C;
                                boolean z40 = mqg3.A0K;
                                Yod yod7 = mqg3.A0F;
                                boolean z41 = mqg3.A0J;
                                csz.A0n(str42);
                                csz.A0q(str43, 1);
                                csz.A0g(str45);
                                csz.A0m(str48);
                                M4O m4o = new M4O(str42, "featured_characters", true);
                                m4o.A05 = str42;
                                m4o.A07 = str43;
                                m4o.A01 = str44;
                                m4o.A04 = str45;
                                m4o.A00 = i30;
                                m4o.A0D = z38;
                                m4o.A06 = str46;
                                m4o.A0A = str47;
                                m4o.A08 = "featured_characters";
                                m4o.A02 = str48;
                                m4o.A03 = str49;
                                m4o.A0C = z39;
                                m4o.A09 = str50;
                                m4o.A0F = z40;
                                m4o.A0B = yod7;
                                m4o.A0E = z41;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA011.add(m4o);
                            }
                            MEK mek6 = c5289Mld8.A01;
                            if (mek6.A00()) {
                                M4K m4k3 = new M4K("featured_characters", "featured_characters", true);
                                m4k3.A00 = "featured_characters";
                                m4k = m4k3;
                            } else {
                                C5138Mhd c5138Mhd2 = c5289Mld8.A02;
                                C4799Mbq c4799Mbq2 = new C4799Mbq(mek6, "featured_characters", "", c5138Mhd2.A00, c5138Mhd2.A01);
                                i9f i9fVarA011 = EyS.A05(arrayListA011);
                                csz.A0q(i9fVarA011, 1);
                                M4I m4i = new M4I("featured_characters", "featured_characters", true);
                                m4i.A00 = c4799Mbq2;
                                m4i.A01 = i9fVarA011;
                                obj7 = m4i;
                            }
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(obj7);
                        } else {
                            str41 = "RECENTS_SECTION_ID";
                            boolean zEquals2 = "RECENTS_SECTION_ID".equals(str40);
                            boolean zA01 = c5289Mld8.A01.A00();
                            if (zEquals2) {
                                if (zA01 || !c5289Mld8.A06.isEmpty()) {
                                    gcE gce3 = c5289Mld8.A00;
                                    String strA02 = AbstractC4946MeG.A01(c1739LCk.A00, c5289Mld8);
                                    Yod yod8 = c5289Mld8.A06;
                                    arrayListA0z.add(A01(gce3, str40, strA02, yod8));
                                    if (zA01) {
                                        M4K m4k4 = new M4K("recents_ais_list", "RECENTS_SECTION_ID", true);
                                        m4k4.A00 = "recents_ais_list";
                                        m4k = m4k4;
                                    } else {
                                        List<MQG> listA1S2 = QJb.A1S(yod8, 8);
                                        arrayListA04 = 39B.A02(listA1S2);
                                        for (MQG mqg4 : listA1S2) {
                                            csz.A0n(mqg4);
                                            String str51 = mqg4.A07;
                                            MNG mng2 = mqg4.A01;
                                            String str52 = mng2 != null ? mng2.A00 : null;
                                            String str53 = mqg4.A09;
                                            String str54 = mqg4.A0A;
                                            String str55 = mqg4.A08;
                                            csz.A0n(str51);
                                            csz.A0q(str53, 2);
                                            M4M m4m = new M4M(str51, "RECENTS_SECTION_ID", true);
                                            m4m.A03 = str51;
                                            m4m.A00 = str52;
                                            m4m.A02 = str53;
                                            m4m.A04 = str54;
                                            m4m.A01 = str55;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA04.add(m4m);
                                        }
                                        arrayListA0z.addAll(arrayListA04);
                                    }
                                }
                            } else if (zA01 || !c5289Mld8.A06.isEmpty()) {
                                gcE gce4 = c5289Mld8.A00;
                                String strA03 = AbstractC4946MeG.A01(c1739LCk.A00, c5289Mld8);
                                Yod yod9 = c5289Mld8.A06;
                                arrayListA0z.add(A01(gce4, str40, strA03, yod9));
                                List listA1S3 = QJb.A1S(yod9, 6);
                                arrayListA04 = 39B.A02(listA1S3);
                                Iterator it17 = listA1S3.iterator();
                                int i31 = 0;
                                while (true) {
                                    if (it17.hasNext()) {
                                        Object next8 = it17.next();
                                        int i32 = i31 + 1;
                                        if (i31 < 0) {
                                            3Bc.A0L();
                                            throw 0S4.createAndThrow();
                                        }
                                        MQG mqg5 = (MQG) next8;
                                        arrayListA04.add(AbstractC4946MeG.A00(gce4, mqg5, Integer.valueOf(i31), str40, mqg5.A0B, 002.A0o(i31 % 2)));
                                        i31 = i32;
                                    } else {
                                        arrayListA0z.addAll(arrayListA04);
                                    }
                                }
                            }
                        }
                        m4k.A01 = str41;
                        obj7 = m4k;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(obj7);
                    }
                } else {
                    if (iOrdinal3 != 3) {
                        throw 18k.A1A();
                    }
                    arrayListA0z = 001.A0z();
                    Iterator it18 = i9fVarA07.iterator();
                    while (true) {
                        if (!it18.hasNext()) {
                            i9fVarA05 = EyS.A05(arrayListA0z);
                            yoq3 = c1739LCk.A04;
                            do {
                                value20 = yoq3.getValue();
                                C5153Mhs c5153Mhs5 = (C5153Mhs) value20;
                                MEK mek7 = c5241MkN.A00;
                                int i114 = c5153Mhs5.A03;
                                int i115 = c5153Mhs5.A02;
                                boolean z310 = c5153Mhs5.A08;
                                int i211 = c5153Mhs5.A00;
                                String str310 = c5153Mhs5.A05;
                                int i212 = c5153Mhs5.A01;
                                csz.A0o(i9fVarA08);
                                csz.A0f(i9fVarA05);
                                c5153Mhs = new C5153Mhs();
                                c5153Mhs.A04 = mek7;
                                c5153Mhs.A07 = i9fVarA08;
                                c5153Mhs.A06 = i9fVarA05;
                                c5153Mhs.A03 = i114;
                                c5153Mhs.A02 = i115;
                                c5153Mhs.A08 = z310;
                                c5153Mhs.A00 = i211;
                                c5153Mhs.A05 = str310;
                                c5153Mhs.A01 = i212;
                            } while (!AbstractC1600L6t.A1a(value20, c5153Mhs, yoq3));
                            return Unit.INSTANCE;
                        }
                        C5289Mld c5289Mld9 = (C5289Mld) it18.next();
                        String str56 = c5289Mld9.A04;
                        gcE gce5 = c5289Mld9.A00;
                        String strValueOf2 = String.valueOf(c5289Mld9.A03);
                        Yod yod10 = c5289Mld9.A06;
                        M4Q m4qA02 = A01(gce5, str56, strValueOf2, yod10);
                        ArrayList arrayListA012 = 39B.A02(yod10);
                        Iterator it19 = yod10.iterator();
                        int i33 = 0;
                        while (true) {
                            if (it19.hasNext()) {
                                Object next9 = it19.next();
                                int i34 = i33 + 1;
                                if (i33 < 0) {
                                    3Bc.A0L();
                                    throw 0S4.createAndThrow();
                                }
                                MQG mqg6 = (MQG) next9;
                                arrayListA012.add(AbstractC4946MeG.A00(gce5, mqg6, Integer.valueOf(i33), str56, mqg6.A0B, false));
                                i33 = i34;
                            } else if (c5289Mld9.A01.A00() || !arrayListA012.isEmpty()) {
                                if (!"featured_characters".equals(str56)) {
                                    arrayListA0z.add(m4qA02);
                                    arrayListA0z.addAll(arrayListA012);
                                }
                            }
                        }
                    }
                }
                break;
            case 56:
                C5153Mhs c5153Mhs6 = (C5153Mhs) obj;
                MLE mle = ((C1739LCk) this.A00).A03;
                csz.A0n(c5153Mhs6);
                mle.A01 = c5153Mhs6;
                return Unit.INSTANCE;
            case 57:
                C5241MkN c5241MkN2 = (C5241MkN) obj;
                i9f i9fVarA012 = EyS.A05(c5241MkN2.A02.values());
                ArrayList<C5289Mld> arrayListA0z7 = 001.A0z();
                for (Object obj12 : i9fVarA012) {
                    C5289Mld c5289Mld10 = (C5289Mld) obj12;
                    if (c5289Mld10.A01.A00() || !c5289Mld10.A06.isEmpty()) {
                        arrayListA0z7.add(obj12);
                    }
                }
                C1737LCi c1737LCi = (C1737LCi) this.A00;
                ArrayList arrayListA013 = 39B.A02(arrayListA0z7);
                for (C5289Mld c5289Mld11 : arrayListA0z7) {
                    arrayListA013.add(A01(c5289Mld11.A00, c5289Mld11.A04, AbstractC4946MeG.A01(c1737LCi.A00, c5289Mld11), c5289Mld11.A06));
                }
                i9f i9fVarA013 = EyS.A05(arrayListA013);
                ArrayList arrayListA0z8 = 001.A0z();
                for (Object obj13 : i9fVarA012) {
                    C5289Mld c5289Mld12 = (C5289Mld) obj13;
                    if (c5289Mld12.A01.A00() || !c5289Mld12.A06.isEmpty()) {
                        AbstractC1602L6v.A1T(c5289Mld12.A04, obj13, "featured_characters", arrayListA0z8);
                    }
                }
                ArrayList arrayListA014 = 39B.A02(arrayListA0z8);
                Iterator it20 = arrayListA0z8.iterator();
                while (true) {
                    if (!it20.hasNext()) {
                        i9f i9fVarA014 = EyS.A05(arrayListA014);
                        Yoq yoq13 = c1737LCi.A04;
                        do {
                            value19 = yoq13.getValue();
                            C4808Mc0 c4808Mc1 = (C4808Mc0) value19;
                            MEK mek8 = c5241MkN2.A00;
                            int i35 = c4808Mc1.A00;
                            boolean z42 = c4808Mc1.A05;
                            1Rt r23 = c4808Mc1.A01;
                            csz.A0o(i9fVarA013);
                            csz.A0f(i9fVarA014);
                            csz.A0i(r23);
                            c4808Mc0 = new C4808Mc0();
                            c4808Mc0.A02 = mek8;
                            c4808Mc0.A04 = i9fVarA013;
                            c4808Mc0.A03 = i9fVarA014;
                            c4808Mc0.A00 = i35;
                            c4808Mc0.A05 = z42;
                            c4808Mc0.A01 = r23;
                        } while (!AbstractC1600L6t.A1a(value19, c4808Mc0, yoq13));
                        return Unit.INSTANCE;
                    }
                    C5289Mld c5289Mld13 = (C5289Mld) it20.next();
                    MEK mek9 = c5289Mld13.A01;
                    String str57 = c5289Mld13.A04;
                    String strA04 = AbstractC4946MeG.A01(c1737LCi.A00, c5289Mld13);
                    C5138Mhd c5138Mhd3 = c5289Mld13.A02;
                    C4799Mbq c4799Mbq3 = new C4799Mbq(mek9, str57, strA04, c5138Mhd3.A00, c5138Mhd3.A01);
                    Yod yod11 = c5289Mld13.A06;
                    ArrayList arrayListA015 = 39B.A02(yod11);
                    Iterator it21 = yod11.iterator();
                    int i36 = 0;
                    while (true) {
                        if (it21.hasNext()) {
                            Object next10 = it21.next();
                            int i37 = i36 + 1;
                            if (i36 >= 0) {
                                MQG mqg7 = (MQG) next10;
                                arrayListA015.add(AbstractC4946MeG.A00(c5289Mld13.A00, mqg7, Integer.valueOf(i36), str57, mqg7.A0B, 002.A0o(i36 % 2)));
                                i36 = i37;
                            }
                        } else {
                            i9f i9fVarA015 = EyS.A05(arrayListA015);
                            csz.A0o(i9fVarA015);
                            String str58 = c4799Mbq3.A02;
                            M4J m4j2 = new M4J(str58, str58, false);
                            m4j2.A00 = c4799Mbq3;
                            m4j2.A01 = i9fVarA015;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA014.add(m4j2);
                        }
                    }
                }
                3Bc.A0L();
                throw 0S4.createAndThrow();
            case 58:
                ViewModel viewModel = (ViewModel) this.A00;
                NHX.A00(viewModel, (String) obj, ViewModelKt.getViewModelScope(viewModel), 19);
                return Unit.INSTANCE;
            case 59:
                C4832McO c4832McO = (C4832McO) obj;
                MLE mle2 = ((LDG) this.A00).A02;
                csz.A0n(c4832McO);
                mle2.A02 = c4832McO;
                return Unit.INSTANCE;
            case 60:
                C2386Lb9 c2386Lb9 = (C2386Lb9) obj;
                LDY ldy = (LDY) this.A00;
                csz.A0n(c2386Lb9);
                float f = c2386Lb9.A00 / 127.0f;
                Yoq yoq14 = ldy.A0c;
                1G9.A06(1vc.A00, new FaQ(ldy, (5Bx) null, f, (csz.areEqual(AbstractC1600L6t.A0f(yoq14).A08, M4Z.A00) || csz.areEqual(AbstractC1600L6t.A0f(yoq14).A08, C3911M4b.A00)) ? c2386Lb9.A01 / 127.0f : 0.0f, 1), AbstractC1600L6t.A15(ldy));
                return Unit.INSTANCE;
            case 61:
                02y r24 = (02y) obj;
                LDY ldy2 = (LDY) this.A00;
                long j4 = LDY.A0w;
                if (ldy2.A0i) {
                    String str59 = null;
                    FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = C5300Mlu.A00(ldy2.A07);
                    MetaAILoggingParams metaAILoggingParams = ldy2.A0E;
                    if (metaAILoggingParams != null) {
                        if (fOAMessagingAiVoiceLoggerA00 != null) {
                            fOAMessagingAiVoiceLoggerA00.updateLoggingParams(metaAILoggingParams);
                            AbstractC4520MSx abstractC4520MSxA00 = AbstractC4947MeH.A00((5Ch) r24.first, (MetaAiVoiceState) r24.second);
                            metaAiVoiceState = (MetaAiVoiceState) r24.second;
                            if (metaAiVoiceState != null && (metaAiBotContent = metaAiVoiceState.botContent) != null) {
                                str59 = metaAiBotContent.botResponseId;
                            }
                            fOAMessagingAiVoiceLoggerA00.trackVoiceResponse(abstractC4520MSxA00, str59);
                        }
                    } else if (fOAMessagingAiVoiceLoggerA00 != null) {
                        AbstractC4520MSx abstractC4520MSxA01 = AbstractC4947MeH.A00((5Ch) r24.first, (MetaAiVoiceState) r24.second);
                        metaAiVoiceState = (MetaAiVoiceState) r24.second;
                        if (metaAiVoiceState != null) {
                            str59 = metaAiBotContent.botResponseId;
                        }
                        fOAMessagingAiVoiceLoggerA00.trackVoiceResponse(abstractC4520MSxA01, str59);
                    }
                }
                return Unit.INSTANCE;
            case 62:
                if (r36 instanceof NGb) {
                    z23 = ((NGb) r36).$t == 4;
                }
                if (z23) {
                    nGb = (NGb) r36;
                    int i38 = nGb.A01;
                    if ((i38 & Integer.MIN_VALUE) != 0) {
                        nGb.A01 = i38 - Integer.MIN_VALUE;
                    } else {
                        nGb = new NGb(this, r36, 4);
                    }
                } else {
                    nGb = new NGb(this, r36, 4);
                }
                obj4 = nGb.A05;
                r4 = 1HI.A02;
                int i39 = nGb.A01;
                if (i39 != 0) {
                    if (i39 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj4);
                    return Unit.INSTANCE;
                }
                04M.A01(obj4);
                sen = (Sen) this.A00;
                8Jm r25 = (afs) obj;
                if (r25 instanceof 8Jm) {
                    List list9 = (List) r25.A00;
                    csz.A0n(list9);
                    M56 m56 = new M56();
                    m56.A00 = list9;
                    obj5 = m56;
                } else {
                    if (!(r25 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    ImagineError imagineError = (ImagineError) ((M4F) r25).A00;
                    csz.A0n(imagineError);
                    M55 m55 = new M55();
                    m55.A00 = imagineError;
                    obj5 = m55;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj8 = obj5;
                if (NGb.A00(obj8, nGb, sen) == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 63:
            case 64:
                boolean zA1V8 = 001.A1V(obj);
                Yoq yoq15 = ((CanvasCreationViewModel) this.A00).A0K;
                do {
                    value18 = yoq15.getValue();
                    c4836McS5 = (C4836McS) value18;
                } while (!yoq15.AYl(value18, C4836McS.A00(c4836McS5.A00, c4836McS5.A01, c4836McS5.A02, c4836McS5.A03, c4836McS5.A04, c4836McS5.A05, c4836McS5.A06, zA1V8, zA1V8 || (c4836McS5.A03.length() == 0 && c4836McS5.A00 == null), c4836McS5.A07, c4836McS5.A0B, c4836McS5.A0A)));
                return Unit.INSTANCE;
            case 65:
                NRW nrw = (NRW) obj;
                if (nrw instanceof N4M) {
                    CanvasCreationViewModel canvasCreationViewModel2 = (CanvasCreationViewModel) this.A00;
                    N4M n4m = (N4M) nrw;
                    ((C6085N1j) canvasCreationViewModel2.A02).A03 = n4m.A00;
                    Yoq yoq16 = canvasCreationViewModel2.A0K;
                    do {
                        value17 = yoq16.getValue();
                        c4836McS4 = (C4836McS) value17;
                    } while (!yoq16.AYl(value17, C4836McS.A00(c4836McS4.A00, c4836McS4.A01, c4836McS4.A02, c4836McS4.A03, c4836McS4.A04, c4836McS4.A05, n4m.A01, c4836McS4.A08, c4836McS4.A09, c4836McS4.A07, c4836McS4.A0B, c4836McS4.A0A)));
                } else if ((nrw instanceof N4O) || (nrw instanceof N4N)) {
                    Yoq yoq17 = ((CanvasCreationViewModel) this.A00).A0K;
                    do {
                        value16 = yoq17.getValue();
                        c4836McS3 = (C4836McS) value16;
                    } while (!yoq17.AYl(value16, C4836McS.A00(c4836McS3.A00, c4836McS3.A01, c4836McS3.A02, c4836McS3.A03, c4836McS3.A04, c4836McS3.A05, QJa.A00, c4836McS3.A08, c4836McS3.A09, c4836McS3.A07, c4836McS3.A0B, c4836McS3.A0A)));
                } else if (!(nrw instanceof N4K) && !(nrw instanceof N4J) && !(nrw instanceof N4L)) {
                    throw 18k.A1A();
                }
                return Unit.INSTANCE;
            case 66:
                C4778MbV c4778MbV2 = (C4778MbV) obj;
                if (c4778MbV2 != null) {
                    List list10 = c4778MbV2.A01;
                    if (list10.isEmpty()) {
                        z19 = false;
                    } else {
                        if (!(list10 instanceof Collection) || !list10.isEmpty()) {
                            Iterator it22 = list10.iterator();
                            while (true) {
                                if (it22.hasNext()) {
                                    if (((C5243MkT) it22.next()).A03 != 0Rv.A0C) {
                                        z19 = false;
                                    }
                                }
                            }
                        }
                        z19 = true;
                    }
                    C5243MkT c5243MkT = (C5243MkT) QJb.A0y(list10);
                    ImagineError imagineError2 = c5243MkT != null ? c5243MkT.A02 : null;
                    if (z19) {
                        if (imagineError2 instanceof ImagineError.NoMEmuProfile) {
                            z20 = ((CanvasCreationViewModel) this.A00).A0P;
                        }
                        boolean z43 = imagineError2 instanceof ImagineError.QuotaExhausted;
                        CanvasCreationViewModel canvasCreationViewModel3 = (CanvasCreationViewModel) this.A00;
                        Yoq yoq18 = canvasCreationViewModel3.A0K;
                        boolean zA1T = 001.A1T(((C4836McS) yoq18.getValue()).A01);
                        do {
                            value14 = yoq18.getValue();
                            c4836McS2 = (C4836McS) value14;
                            c4778MbV = c4836McS2.A01;
                            boolean z44 = c4778MbV == null;
                            z21 = c4836McS2.A08 || (c4836McS2.A03.length() == 0 && z44) || (z43 && z44);
                            if (!z20) {
                                z22 = z43 ? false : true;
                            }
                        } while (!yoq18.AYl(value14, C4836McS.A00(c4778MbV, null, c4836McS2.A02, c4836McS2.A03, c4836McS2.A04, c4836McS2.A05, c4836McS2.A06, c4836McS2.A08, z21, z22, c4836McS2.A0B, z43)));
                        if (z20) {
                            Yoq yoq19 = canvasCreationViewModel3.A0J;
                            do {
                                value15 = yoq19.getValue();
                                String string7 = ((C4836McS) yoq18.getValue()).A03.toString();
                                csz.A0n(string7);
                                m53 = new M53();
                                m53.A00 = string7;
                            } while (!AbstractC1600L6t.A1a(value15, m53, yoq19));
                        } else if (z43) {
                            canvasCreationViewModel3.A08.Ez1();
                        } else if (zA1T) {
                            canvasCreationViewModel3.A07.A01(new C5108Mh8(canvasCreationViewModel3.A00.getString(2132029431), AbstractC1600L6t.A14(canvasCreationViewModel3, 81)));
                        }
                    } else {
                        canvasCreationViewModel = (CanvasCreationViewModel) this.A00;
                        yoq2 = canvasCreationViewModel.A0K;
                        do {
                            value13 = yoq2.getValue();
                            c4836McS = (C4836McS) value13;
                            if (!c4836McS.A08 || (c4836McS.A03.length() == 0 && c4778MbV2 == null)) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                        } while (!yoq2.AYl(value13, C4836McS.A00(c4778MbV2, c4836McS.A01, c4836McS.A02, c4836McS.A03, c4836McS.A04, c4836McS.A05, c4836McS.A06, c4836McS.A08, z18, false, c4836McS.A0B, c4836McS.A0A)));
                        if (c4778MbV2 != null) {
                            list3 = c4778MbV2.A01;
                            if ((list3 instanceof Collection) || !list3.isEmpty()) {
                                it8 = list3.iterator();
                                while (it8.hasNext()) {
                                    if (((C5243MkT) it8.next()).A03 == 0Rv.A01) {
                                        canvasCreationViewModel.A08.ELv();
                                    }
                                }
                            }
                        }
                    }
                } else {
                    canvasCreationViewModel = (CanvasCreationViewModel) this.A00;
                    yoq2 = canvasCreationViewModel.A0K;
                    do {
                        value13 = yoq2.getValue();
                        c4836McS = (C4836McS) value13;
                        if (c4836McS.A08) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                    } while (!yoq2.AYl(value13, C4836McS.A00(c4778MbV2, c4836McS.A01, c4836McS.A02, c4836McS.A03, c4836McS.A04, c4836McS.A05, c4836McS.A06, c4836McS.A08, z18, false, c4836McS.A0B, c4836McS.A0A)));
                    if (c4778MbV2 != null) {
                        list3 = c4778MbV2.A01;
                        if (list3 instanceof Collection) {
                            it8 = list3.iterator();
                            while (it8.hasNext()) {
                                if (((C5243MkT) it8.next()).A03 == 0Rv.A01) {
                                    canvasCreationViewModel.A08.ELv();
                                }
                            }
                        } else {
                            it8 = list3.iterator();
                            while (it8.hasNext()) {
                                if (((C5243MkT) it8.next()).A03 == 0Rv.A01) {
                                    canvasCreationViewModel.A08.ELv();
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 67:
                NRW nrw2 = (NRW) obj;
                Yoq yoq20 = ((CanvasIcebreakersViewModel) this.A00).A0G;
                do {
                    value12 = yoq20.getValue();
                    C4809Mc1 c4809Mc1 = (C4809Mc1) value12;
                    if (nrw2 instanceof N4K) {
                        N4K n4k = (N4K) nrw2;
                        List list11 = n4k.A01;
                        C4368MMu c4368MMu = n4k.A00;
                        csz.A0n(list11);
                        csz.A0o(c4368MMu);
                        N4K n4k2 = new N4K();
                        n4k2.A01 = list11;
                        n4k2.A00 = c4368MMu;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj3 = n4k2;
                    } else {
                        obj3 = nrw2 instanceof N4O ? N4O.A00 : N4N.A00;
                    }
                    NRW nrw3 = (NRW) obj3;
                    ImageAspectRatio imageAspectRatio2 = c4809Mc1.A00;
                    String str60 = c4809Mc1.A02;
                    String str61 = c4809Mc1.A03;
                    boolean z45 = c4809Mc1.A04;
                    boolean z46 = c4809Mc1.A05;
                    18n.A1B(nrw3, imageAspectRatio2, str60, str61);
                    c4809Mc1A00 = C4809Mc1.A00(imageAspectRatio2, nrw3, str60, str61, z45);
                    c4809Mc1A00.A05 = z46;
                } while (!AbstractC1600L6t.A1a(value12, c4809Mc1A00, yoq20));
                return Unit.INSTANCE;
            case 68:
                boolean zA1V9 = 001.A1V(obj);
                Yoq yoq21 = ((InspirationViewModel) this.A00).A0F;
                do {
                    value11 = yoq21.getValue();
                    c5134MhY2 = (C5134MhY) value11;
                } while (!yoq21.AYl(value11, C5134MhY.A00(c5134MhY2.A00, c5134MhY2.A01, zA1V9, c5134MhY2.A02, c5134MhY2.A03)));
                return Unit.INSTANCE;
            case 69:
                NRW nrw4 = (NRW) obj;
                InspirationViewModel inspirationViewModel = (InspirationViewModel) this.A00;
                Yoq yoq22 = inspirationViewModel.A0F;
                do {
                    value10 = yoq22.getValue();
                    c5134MhY = (C5134MhY) value10;
                    if (nrw4 instanceof N4J) {
                        02y r26 = InspirationViewModel.A01(inspirationViewModel, ((N4J) nrw4).A00);
                        List list12 = (List) r26.first;
                        int iA0C = Dhh.A0C(r26.second, list12);
                        M59 m59 = new M59();
                        m59.A01 = list12;
                        m59.A00 = iA0C;
                        abstractC4269MIs2 = m59;
                    } else if (nrw4 instanceof N4O) {
                        abstractC4269MIs = M5C.A00;
                    } else if (nrw4 instanceof N4L) {
                        N4L n4l = (N4L) nrw4;
                        02y r27 = InspirationViewModel.A01(inspirationViewModel, n4l.A01);
                        List list13 = (List) r27.first;
                        int iA0D = AbstractC1602L6v.A0D(r27);
                        int i40 = n4l.A00;
                        csz.A0n(list13);
                        M5A m5a = new M5A();
                        m5a.A02 = list13;
                        m5a.A00 = iA0D;
                        m5a.A01 = i40;
                        abstractC4269MIs2 = m5a;
                    } else {
                        abstractC4269MIs = M5B.A00;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC4269MIs = abstractC4269MIs2;
                } while (!yoq22.AYl(value10, C5134MhY.A00(abstractC4269MIs, c5134MhY.A01, c5134MhY.A04, c5134MhY.A02, c5134MhY.A03)));
                return Unit.INSTANCE;
            case 70:
                AbstractC4266MIp abstractC4266MIp = (AbstractC4266MIp) obj;
                if (abstractC4266MIp instanceof C3934M4z) {
                    M8G m8g = (M8G) this.A00;
                    C3934M4z c3934M4z = (C3934M4z) abstractC4266MIp;
                    String str62 = c3934M4z.A01;
                    if (str62 == null || str62.length() == 0) {
                        M8G.A02(c3934M4z, m8g);
                    } else {
                        ((InterfaceC6751NTv) C4008M8f.A01(m8g).A0F.getValue()).Arz(C6570NMs.A00(c3934M4z, m8g, 13));
                    }
                } else if (abstractC4266MIp instanceof C3933M4y) {
                    C3933M4y c3933M4y = (C3933M4y) abstractC4266MIp;
                    String str63 = c3933M4y.A00;
                    String str64 = c3933M4y.A01;
                    M8G m8g2 = (M8G) this.A00;
                    C4008M8f c4008M8fA01 = C4008M8f.A01(m8g2);
                    N56 n56 = new N56(m8g2, str63, str64);
                    if (c4008M8fA01.isAdded() && (nrz = c4008M8fA01.A01) != null) {
                        Context contextRequireContext = c4008M8fA01.requireContext();
                        EnumC4242MHr enumC4242MHr = EnumC4242MHr.A04;
                        0V3 r28 = c4008M8fA01.A0E;
                        String str65 = AbstractC1600L6t.A0h(r28).A0N;
                        String str66 = AbstractC1600L6t.A0h(r28).A0B;
                        Integer num8 = 0Rv.A00;
                        AbstractC5294Mlo.A03(contextRequireContext, null, ((N4V) nrz).A00, new ImagineMEmuParams(enumC4242MHr, null, MB2.MODE_DEFAULT, null, num8, num8, null, str65, str66, null, null, null, QJa.A00, null, false, false, false, false, false, true, true, false, false, false, false, true), n56);
                    }
                } else if (!(abstractC4266MIp instanceof C3932M4x)) {
                    if (abstractC4266MIp instanceof M50) {
                        C4008M8f c4008M8fA02 = C4008M8f.A01((Fragment) this.A00);
                        if (c4008M8fA02.isAdded()) {
                            c4008M8fA02.A09.A00(C1618L7l.A04(c4008M8fA02, 155), C1618L7l.A04(c4008M8fA02, 156));
                        }
                    } else if (!(abstractC4266MIp instanceof M51)) {
                        throw 18k.A1A();
                    }
                }
                CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) ((M8G) this.A00).A01.getValue();
                csz.A0n(abstractC4266MIp);
                Yoq yoq23 = canvasIcebreakersViewModel.A0E;
                if (csz.areEqual(yoq23.getValue(), abstractC4266MIp)) {
                    while (!yoq23.AYl(yoq23.getValue(), M51.A00)) {
                    }
                }
                return Unit.INSTANCE;
            case 71:
                C5108Mh8 c5108Mh8 = (C5108Mh8) obj;
                C3967M6l c3967M6l = (C3967M6l) this.A00;
                if (c5108Mh8 != null && (view4 = ((Fragment) c3967M6l).mView) != null && (context4 = view4.getContext()) != null) {
                    String strA11 = c5108Mh8.A00;
                    if (strA11 == null) {
                        strA11 = AbstractC1601L6u.A11(context4);
                    }
                    String string8 = context4.getString(2132029389);
                    if (c5108Mh8.A01 == null) {
                        string8 = null;
                    }
                    C3967M6l.A02(c3967M6l, new NND(string8, strA11, 5, c5108Mh8));
                }
                return Unit.INSTANCE;
            case 72:
                C5105Mh5 c5105Mh7 = (C5105Mh5) obj;
                C4006M8d c4006M8d = (C4006M8d) this.A00;
                if (c5105Mh7 != null && (view3 = ((Fragment) c4006M8d).mView) != null && (context3 = view3.getContext()) != null) {
                    String strA12 = c5105Mh7.A00;
                    if (strA12 == null) {
                        strA12 = AbstractC1601L6u.A11(context3);
                    }
                    String string9 = context3.getString(2132029389);
                    if (c5105Mh7.A01 == null) {
                        string9 = null;
                    }
                    C4006M8d.A02(c4006M8d, new NND(string9, strA12, 6, c5105Mh7));
                }
                return Unit.INSTANCE;
            case 73:
                AbstractC4270MIt abstractC4270MIt = (AbstractC4270MIt) obj;
                if (abstractC4270MIt instanceof M5F) {
                    Fragment fragment2 = (Fragment) this.A00;
                    M5F m5f = (M5F) abstractC4270MIt;
                    C4009M8g.A02(C4009M8g.A01(fragment2), m5f.A00, new N52(fragment2, 8), m5f.A01, null, m5f.A02);
                } else if (abstractC4270MIt instanceof M5E) {
                    String str67 = ((M5E) abstractC4270MIt).A00;
                    Fragment fragment3 = (Fragment) this.A00;
                    C4009M8g c4009M8gA01 = C4009M8g.A01(fragment3);
                    N55 n55 = new N55(str67, fragment3, 1);
                    NRZ nrz2 = c4009M8gA01.A01;
                    if (nrz2 != null) {
                        Context contextRequireContext2 = c4009M8gA01.requireContext();
                        EnumC4242MHr enumC4242MHr2 = EnumC4242MHr.A04;
                        0V3 r29 = c4009M8gA01.A0B;
                        String str68 = AbstractC1600L6t.A0h(r29).A0N;
                        String str69 = AbstractC1600L6t.A0h(r29).A0B;
                        Integer num9 = 0Rv.A00;
                        AbstractC5294Mlo.A03(contextRequireContext2, null, ((N4V) nrz2).A00, new ImagineMEmuParams(enumC4242MHr2, null, MB2.MODE_DEFAULT, null, num9, num9, null, str68, str69, null, null, null, QJa.A00, null, false, false, false, false, false, true, true, false, false, false, false, true), n55);
                    }
                } else if (abstractC4270MIt instanceof M5D) {
                    String str70 = ((M5D) abstractC4270MIt).A00;
                    if (str70 != null) {
                        Fragment fragment4 = (Fragment) this.A00;
                        C4009M8g.A01(fragment4).A0R(str70, AbstractC1600L6t.A13(fragment4, 58));
                    }
                } else if (abstractC4270MIt instanceof M5G) {
                    C4009M8g c4009M8gA02 = C4009M8g.A01((Fragment) this.A00);
                    if (c4009M8gA02.isAdded()) {
                        c4009M8gA02.A06.A00(C6556NMe.A02(c4009M8gA02, 43), C6556NMe.A02(c4009M8gA02, 44));
                    }
                } else if (!(abstractC4270MIt instanceof M5H)) {
                    throw 18k.A1A();
                }
                InspirationViewModel inspirationViewModel2 = (InspirationViewModel) ((M8H) this.A00).A01.getValue();
                csz.A0n(abstractC4270MIt);
                Yoq yoq24 = inspirationViewModel2.A0E;
                if (csz.areEqual(yoq24.getValue(), abstractC4270MIt)) {
                    while (!yoq24.AYl(yoq24.getValue(), M5H.A00)) {
                    }
                }
                return Unit.INSTANCE;
            case 74:
                C4022M8t c4022M8t = (C4022M8t) this.A00;
                MJE mje = ((C5111MhB) obj).A00;
                if (mje instanceof M9L) {
                    c4022M8t.A0P(NIE.A04(c4022M8t, null, 42));
                } else {
                    if (mje instanceof M9K) {
                        if (((M9K) mje).A00) {
                            C5213Mjp.A00(c4022M8t.A07, "nux_accepted");
                        }
                        LDZ ldz = c4022M8t.A0H;
                        if (ldz == null) {
                            csz.A0x("nuxViewModel");
                        } else {
                            ldz.A0I(false);
                            C1746LCy c1746LCy = c4022M8t.A0A;
                            if (c1746LCy == null) {
                                AbstractC1600L6t.A1B();
                            } else {
                                c1746LCy.A0E();
                                5Jf r30 = c4022M8t.A0Q;
                                if (r30 != null) {
                                    r30.AUe((CancellationException) null);
                                }
                            }
                        }
                        throw 0S4.createAndThrow();
                    }
                    if (mje instanceof M9N) {
                        LDZ ldz2 = c4022M8t.A0H;
                        if (ldz2 == null) {
                            csz.A0x("nuxViewModel");
                            throw 0S4.createAndThrow();
                        }
                        ldz2.A0G();
                        5Jf r31 = c4022M8t.A0Q;
                        if (r31 != null) {
                            r31.AUe((CancellationException) null);
                        }
                        C5213Mjp.A01(c4022M8t.A07, "dropped_off_from_nux_screen");
                        c4022M8t.A0L();
                    }
                }
                return Unit.INSTANCE;
            case 75:
                ((C1746LCy) this.A00).A0B = (AbstractC4346MLr) obj;
                return Unit.INSTANCE;
            case 76:
                ((C1746LCy) this.A00).A0C = (AbstractC4272MIv) obj;
                return Unit.INSTANCE;
            case 77:
                NRY nry = (NRY) obj;
                C1746LCy c1746LCy2 = (C1746LCy) this.A00;
                if (c1746LCy2.A0B instanceof C3939M5e) {
                    boolean zA0o2 = c1746LCy2.A0i ? 002.A0o(c1746LCy2.A0j ? 1 : 0) : c1746LCy2.A0h;
                    csz.A0q(nry, 0);
                    C1746LCy.A05(c1746LCy2, new C3939M5e(nry, zA0o2), false);
                }
                return Unit.INSTANCE;
            case 78:
                C4792Mbj c4792Mbj = (C4792Mbj) obj;
                C1746LCy c1746LCy3 = (C1746LCy) this.A00;
                AbstractC4346MLr abstractC4346MLr = c1746LCy3.A0B;
                if (abstractC4346MLr instanceof C3941M5g) {
                    boolean zA1W = 001.A1W((c4792Mbj == null || (c5127MhR3 = (C5127MhR) QJb.A0y(c4792Mbj.A02)) == null || (imagineGeneratedMedia5 = c5127MhR3.A01) == null) ? null : imagineGeneratedMedia5.A01, MGL.MEMU);
                    c1746LCy3.A05.A0D(c1746LCy3.A0M, zA1W);
                    if (c4792Mbj != null) {
                        str9 = c4792Mbj.A01;
                        List list14 = c4792Mbj.A02;
                        if ((list14 instanceof Collection) && list14.isEmpty()) {
                            i4 = 0;
                        } else {
                            Iterator it23 = list14.iterator();
                            i4 = 0;
                            while (true) {
                                if (it23.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it23).A02 == 0Rv.A0C && (i4 = i4 + 1) < 0) {
                                        3Bc.A0K();
                                        throw 0S4.createAndThrow();
                                    }
                                }
                            }
                        }
                        boolean zA0q = 002.A0q(i4, c4792Mbj.A00);
                        C5127MhR c5127MhR4 = (C5127MhR) QJb.A0y(list14);
                        ImagineError imagineError3 = c5127MhR4 != null ? c5127MhR4.A00 : null;
                        if (zA0q && c1746LCy3.A0m) {
                            z16 = true;
                            if (imagineError3 instanceof ImagineError.NoMEmuProfile) {
                                if (imagineError3 instanceof ImagineError.Unknown) {
                                    z17 = true;
                                    unknown3 = (ImagineError.Unknown) imagineError3;
                                    if (unknown3 == null) {
                                    }
                                }
                                c6525NKz = null;
                            } else {
                                z16 = false;
                                if (zA0q) {
                                    if (imagineError3 instanceof ImagineError.Unknown) {
                                        z17 = true;
                                        unknown3 = (ImagineError.Unknown) imagineError3;
                                        if (unknown3 == null) {
                                        }
                                    }
                                    c6525NKz = null;
                                }
                            }
                            it7 = list14.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    next3 = it7.next();
                                    imagineGeneratedMedia4 = ((C5127MhR) next3).A01;
                                    if (imagineGeneratedMedia4 != null) {
                                    }
                                } else {
                                    next3 = null;
                                }
                            }
                            c5127MhR2 = (C5127MhR) next3;
                            if (c5127MhR2 != null) {
                                str10 = null;
                            } else {
                                str10 = null;
                            }
                            if (z16) {
                                C1746LCy.A07(c1746LCy3, new C3960M5z(null, str9, null, false));
                            } else {
                                if (z17) {
                                    c5105Mh6 = new C5105Mh5(((ImagineError.Unknown) imagineError3).A00, c6525NKz);
                                } else if (zA0q) {
                                    c5105Mh6 = new C5105Mh5(null, c6525NKz);
                                } else {
                                    if (str10 != null) {
                                        c5105Mh6 = new C5105Mh5(str10, null);
                                    }
                                    z15 = false;
                                    if (num == 0Rv.A01) {
                                        z15 = true;
                                        C1746LCy.A0C(c1746LCy3, str9, null, false, ((C5150Mhp) c1746LCy3.A0Z.getValue()).A03);
                                        c1746LCy3.A0K.ELv();
                                    }
                                    C3941M5g c3941M5g = (C3941M5g) abstractC4346MLr;
                                    C1746LCy.A05(c1746LCy3, new C3941M5g(c4792Mbj != null ? new C4792Mbj(c4792Mbj.A01, c4792Mbj.A02, c4792Mbj.A00, Dhi.A1Y(c1746LCy3.A0b)) : null, c3941M5g.A01, z15, c3941M5g.A02), false);
                                }
                                c1746LCy3.A0A.A00(c5105Mh6);
                            }
                            C5127MhR c5127MhR5 = (C5127MhR) QJb.A0y(list14);
                            num = c5127MhR5 != null ? c5127MhR5.A02 : null;
                            z15 = false;
                            if (num == 0Rv.A01) {
                                z15 = true;
                                C1746LCy.A0C(c1746LCy3, str9, null, false, ((C5150Mhp) c1746LCy3.A0Z.getValue()).A03);
                                c1746LCy3.A0K.ELv();
                            }
                            C3941M5g c3941M5g2 = (C3941M5g) abstractC4346MLr;
                            C1746LCy.A05(c1746LCy3, new C3941M5g(c4792Mbj != null ? new C4792Mbj(c4792Mbj.A01, c4792Mbj.A02, c4792Mbj.A00, Dhi.A1Y(c1746LCy3.A0b)) : null, c3941M5g2.A01, z15, c3941M5g2.A02), false);
                        } else {
                            z16 = false;
                            if (zA0q) {
                                if (imagineError3 instanceof ImagineError.Unknown) {
                                    z17 = true;
                                    unknown3 = (ImagineError.Unknown) imagineError3;
                                    if (unknown3 == null && unknown3.A01) {
                                        c6525NKz = new C6525NKz(c1746LCy3, str9, 4, zA1W);
                                    }
                                }
                                c6525NKz = null;
                            }
                            it7 = list14.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    next3 = it7.next();
                                    imagineGeneratedMedia4 = ((C5127MhR) next3).A01;
                                    if (imagineGeneratedMedia4 != null || (str11 = imagineGeneratedMedia4.A0I) == null || QJX.A19(str11)) {
                                    }
                                } else {
                                    next3 = null;
                                }
                            }
                            c5127MhR2 = (C5127MhR) next3;
                            if (c5127MhR2 != null || (imagineGeneratedMedia3 = c5127MhR2.A01) == null) {
                                str10 = null;
                            } else {
                                str10 = imagineGeneratedMedia3.A0I;
                            }
                            if (z16) {
                                C1746LCy.A07(c1746LCy3, new C3960M5z(null, str9, null, false));
                            } else {
                                if (z17) {
                                    c5105Mh6 = new C5105Mh5(((ImagineError.Unknown) imagineError3).A00, c6525NKz);
                                } else if (zA0q) {
                                    c5105Mh6 = new C5105Mh5(null, c6525NKz);
                                } else {
                                    if (str10 != null) {
                                        c5105Mh6 = new C5105Mh5(str10, null);
                                    }
                                    z15 = false;
                                    if (num == 0Rv.A01) {
                                        z15 = true;
                                        C1746LCy.A0C(c1746LCy3, str9, null, false, ((C5150Mhp) c1746LCy3.A0Z.getValue()).A03);
                                        c1746LCy3.A0K.ELv();
                                    }
                                    C3941M5g c3941M5g3 = (C3941M5g) abstractC4346MLr;
                                    C1746LCy.A05(c1746LCy3, new C3941M5g(c4792Mbj != null ? new C4792Mbj(c4792Mbj.A01, c4792Mbj.A02, c4792Mbj.A00, Dhi.A1Y(c1746LCy3.A0b)) : null, c3941M5g3.A01, z15, c3941M5g3.A02), false);
                                }
                                c1746LCy3.A0A.A00(c5105Mh6);
                            }
                            C5127MhR c5127MhR6 = (C5127MhR) QJb.A0y(list14);
                            if (c5127MhR6 != null) {
                            }
                            z15 = false;
                            if (num == 0Rv.A01) {
                                z15 = true;
                                C1746LCy.A0C(c1746LCy3, str9, null, false, ((C5150Mhp) c1746LCy3.A0Z.getValue()).A03);
                                c1746LCy3.A0K.ELv();
                            }
                            C3941M5g c3941M5g4 = (C3941M5g) abstractC4346MLr;
                            C1746LCy.A05(c1746LCy3, new C3941M5g(c4792Mbj != null ? new C4792Mbj(c4792Mbj.A01, c4792Mbj.A02, c4792Mbj.A00, Dhi.A1Y(c1746LCy3.A0b)) : null, c3941M5g4.A01, z15, c3941M5g4.A02), false);
                        }
                        z17 = false;
                        c6525NKz = null;
                        it7 = list14.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                next3 = it7.next();
                                imagineGeneratedMedia4 = ((C5127MhR) next3).A01;
                                if (imagineGeneratedMedia4 != null) {
                                }
                            } else {
                                next3 = null;
                            }
                        }
                        c5127MhR2 = (C5127MhR) next3;
                        if (c5127MhR2 != null) {
                            str10 = null;
                        } else {
                            str10 = null;
                        }
                        if (z16) {
                            C1746LCy.A07(c1746LCy3, new C3960M5z(null, str9, null, false));
                        } else {
                            if (z17) {
                                c5105Mh6 = new C5105Mh5(((ImagineError.Unknown) imagineError3).A00, c6525NKz);
                            } else if (zA0q) {
                                c5105Mh6 = new C5105Mh5(null, c6525NKz);
                            } else {
                                if (str10 != null) {
                                    c5105Mh6 = new C5105Mh5(str10, null);
                                }
                                z15 = false;
                                if (num == 0Rv.A01) {
                                    z15 = true;
                                    C1746LCy.A0C(c1746LCy3, str9, null, false, ((C5150Mhp) c1746LCy3.A0Z.getValue()).A03);
                                    c1746LCy3.A0K.ELv();
                                }
                                C3941M5g c3941M5g5 = (C3941M5g) abstractC4346MLr;
                                C1746LCy.A05(c1746LCy3, new C3941M5g(c4792Mbj != null ? new C4792Mbj(c4792Mbj.A01, c4792Mbj.A02, c4792Mbj.A00, Dhi.A1Y(c1746LCy3.A0b)) : null, c3941M5g5.A01, z15, c3941M5g5.A02), false);
                            }
                            c1746LCy3.A0A.A00(c5105Mh6);
                        }
                        C5127MhR c5127MhR7 = (C5127MhR) QJb.A0y(list14);
                        if (c5127MhR7 != null) {
                        }
                        z15 = false;
                        if (num == 0Rv.A01) {
                            z15 = true;
                            C1746LCy.A0C(c1746LCy3, str9, null, false, ((C5150Mhp) c1746LCy3.A0Z.getValue()).A03);
                            c1746LCy3.A0K.ELv();
                        }
                        C3941M5g c3941M5g6 = (C3941M5g) abstractC4346MLr;
                        C1746LCy.A05(c1746LCy3, new C3941M5g(c4792Mbj != null ? new C4792Mbj(c4792Mbj.A01, c4792Mbj.A02, c4792Mbj.A00, Dhi.A1Y(c1746LCy3.A0b)) : null, c3941M5g6.A01, z15, c3941M5g6.A02), false);
                    } else {
                        str9 = null;
                    }
                    z15 = false;
                    if (num == 0Rv.A01) {
                        z15 = true;
                        C1746LCy.A0C(c1746LCy3, str9, null, false, ((C5150Mhp) c1746LCy3.A0Z.getValue()).A03);
                        c1746LCy3.A0K.ELv();
                    }
                    C3941M5g c3941M5g7 = (C3941M5g) abstractC4346MLr;
                    C1746LCy.A05(c1746LCy3, new C3941M5g(c4792Mbj != null ? new C4792Mbj(c4792Mbj.A01, c4792Mbj.A02, c4792Mbj.A00, Dhi.A1Y(c1746LCy3.A0b)) : null, c3941M5g7.A01, z15, c3941M5g7.A02), false);
                }
                return Unit.INSTANCE;
            case 79:
                MNV mnv = (MNV) obj;
                Yoq yoq25 = ((C1746LCy) this.A00).A0X;
                do {
                    value9 = yoq25.getValue();
                    objA00 = (AbstractC4346MLr) value9;
                    if ((objA00 instanceof C3942M5h) && (c3942M5h = (C3942M5h) objA00) != null) {
                        List list15 = mnv.A01;
                        String str71 = c3942M5h.A01;
                        String str72 = c3942M5h.A00;
                        boolean z47 = c3942M5h.A03;
                        18m.A1A(str71, str72, list15);
                        objA00 = C3942M5h.A00(str71, str72, list15, z47);
                    }
                } while (!yoq25.AYl(value9, objA00));
                return Unit.INSTANCE;
            case 80:
                MOG mog = (MOG) obj;
                if (mog != null) {
                    C1746LCy c1746LCy4 = (C1746LCy) this.A00;
                    if (18k.A1Y(AbstractC1600L6t.A0W(c1746LCy4.A03), 36318887700281402L)) {
                        Yoq yoq26 = c1746LCy4.A0X;
                        do {
                            value8 = yoq26.getValue();
                            Object obj14 = value8;
                            obj2 = obj14;
                            if (value8 instanceof C3940M5f) {
                                obj2 = obj14;
                                if (18k.A1Y(AbstractC1600L6t.A0W(c1746LCy4.A03), 36318887700805698L)) {
                                    C6124N2y c6124N2y2 = new C6124N2y();
                                    c6124N2y2.A00 = mog;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    String str73 = c1746LCy4.A0L;
                                    C3940M5f c3940M5f = new C3940M5f();
                                    c3940M5f.A00 = c6124N2y2;
                                    c3940M5f.A01 = str73;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    obj2 = c3940M5f;
                                }
                            }
                        } while (!yoq26.AYl(value8, obj2));
                    }
                }
                return Unit.INSTANCE;
            case 81:
                boolean zA1V10 = 001.A1V(obj);
                C1746LCy c1746LCy5 = (C1746LCy) this.A00;
                AbstractC4346MLr abstractC4346MLr2 = c1746LCy5.A0B;
                if (18k.A1Y(AbstractC1600L6t.A0W(c1746LCy5.A03), 36318887700281402L) && c1746LCy5.A0E != ImagineFeature.STICKER_CREATION) {
                    if (((abstractC4346MLr2 instanceof C3939M5e) && zA1V10) || ((abstractC4346MLr2 instanceof C3942M5h) && zA1V10)) {
                        C6125N2z c6125N2z = C6125N2z.A00;
                        C3940M5f c3940M5f2 = new C3940M5f();
                        c3940M5f2.A00 = c6125N2z;
                        c3940M5f2.A01 = null;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C1746LCy.A05(c1746LCy5, c3940M5f2, false);
                    } else if ((abstractC4346MLr2 instanceof C3940M5f) && !zA1V10) {
                        c1746LCy5.A0G();
                    }
                }
                return Unit.INSTANCE;
            case 82:
                if (obj instanceof ImagineError.NoMEmuProfile) {
                    Function1 function2 = ((C1745LCx) this.A00).A0B;
                    C3958M5x c3958M5x = new C3958M5x();
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function2.invoke(c3958M5x);
                }
                return Unit.INSTANCE;
            case 83:
                NRY nry2 = (NRY) obj;
                Yoq yoq27 = ((C1738LCj) this.A00).A0E;
                do {
                    value7 = yoq27.getValue();
                    MP0 mp1 = (MP0) value7;
                    ImageAspectRatio imageAspectRatio3 = mp1.A00;
                    String str74 = mp1.A02;
                    boolean z48 = mp1.A03;
                    18m.A1A(nry2, imageAspectRatio3, str74);
                    mp0 = new MP0();
                    mp0.A01 = nry2;
                    mp0.A00 = imageAspectRatio3;
                    mp0.A02 = str74;
                    mp0.A03 = z48;
                } while (!AbstractC1600L6t.A1a(value7, mp0, yoq27));
                return Unit.INSTANCE;
            case 84:
                MOG mog2 = (MOG) obj;
                LD0 ld0 = (LD0) this.A00;
                Yoq yoq28 = ld0.A0B;
                do {
                    value6 = yoq28.getValue();
                    c4793Mbk = (C4793Mbk) value6;
                    if (mog2 != null) {
                        c6124N2y = new C6124N2y();
                        c6124N2y.A00 = mog2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    return Unit.INSTANCE;
                } while (!AbstractC1600L6t.A1a(value6, C4793Mbk.A00(c6124N2y, c4793Mbk.A02, ld0.A07, c4793Mbk.A03), yoq28));
                return Unit.INSTANCE;
            case 85:
                C4792Mbj c4792Mbj2 = (C4792Mbj) obj;
                LD1 ld1 = (LD1) this.A00;
                boolean z49 = false;
                if (c4792Mbj2 != null && (listA1X = QJb.A1X(c4792Mbj2.A02, ld1.A07.A00)) != null && (!(listA1X instanceof Collection) || !listA1X.isEmpty())) {
                    Iterator it24 = listA1X.iterator();
                    while (it24.hasNext()) {
                        ImagineGeneratedMedia imagineGeneratedMedia6 = AbstractC1600L6t.A0g(it24).A01;
                        if (imagineGeneratedMedia6 != null && imagineGeneratedMedia6.A01.A00()) {
                            z49 = true;
                        }
                    }
                }
                ld1.A02.A0D(LD1.A00(ld1, c4792Mbj2 != null ? c4792Mbj2.A01 : "user_generated"), z49);
                Yoq yoq29 = ld1.A0E;
                do {
                    value5 = yoq29.getValue();
                    C4833McP c4833McP = (C4833McP) value5;
                    list = c4792Mbj2 != null ? c4792Mbj2.A02 : QJa.A00;
                    i2 = c4833McP.A00;
                    imageAspectRatio = c4833McP.A01;
                    z6 = c4833McP.A06;
                    z7 = c4833McP.A09;
                    z8 = c4833McP.A08;
                    str4 = c4833McP.A03;
                    str5 = c4833McP.A02;
                    z9 = c4833McP.A05;
                    z10 = c4833McP.A0A;
                    csz.A0j(str4);
                } while (!yoq29.AYl(value5, new C4833McP(imageAspectRatio, str4, str5, list, i2, z6, z7, z8, z9, z10)));
                if (c4792Mbj2 != null) {
                    List list16 = c4792Mbj2.A02;
                    if ((list16 instanceof Collection) && list16.isEmpty()) {
                        i3 = 0;
                    } else {
                        Iterator it25 = list16.iterator();
                        i3 = 0;
                        while (true) {
                            if (it25.hasNext()) {
                                if (AbstractC1600L6t.A0g(it25).A02 == 0Rv.A0C && (i3 = i3 + 1) < 0) {
                                    3Bc.A0K();
                                    throw 0S4.createAndThrow();
                                }
                            }
                        }
                    }
                    z11 = i3 == c4792Mbj2.A00;
                }
                ImagineError imagineError4 = (c4792Mbj2 == null || (c5127MhR = (C5127MhR) QJb.A0y(c4792Mbj2.A02)) == null) ? null : c5127MhR.A00;
                if (z11) {
                    z12 = true;
                    if (!(imagineError4 instanceof ImagineError.Unknown)) {
                        z12 = false;
                        if (z11) {
                            if (AbstractC5190Mia.A02(ld1.A01, ld1.A07)) {
                                z13 = true;
                                if (!(imagineError4 instanceof ImagineError.NoMEmuProfile)) {
                                }
                            }
                        }
                    } else if (AbstractC5190Mia.A02(ld1.A01, ld1.A07)) {
                        z13 = true;
                        if (!(imagineError4 instanceof ImagineError.NoMEmuProfile)) {
                        }
                    }
                    if (z12 || !(imagineError4 instanceof ImagineError.Unknown) || (unknown2 = (ImagineError.Unknown) imagineError4) == null || !unknown2.A01) {
                        c6570NMsA00 = null;
                        if (c4792Mbj2 == null) {
                            str6 = null;
                        }
                        z14 = false;
                        ld1.A0G = z14;
                        if (z13) {
                            C3960M5z c3960M5z = new C3960M5z(null, c4792Mbj2.A01, null, false);
                            function1 = ld1.A0A;
                            obj9 = c3960M5z;
                            function1.invoke(obj9);
                        } else {
                            if (z12) {
                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                            } else if (str6 != null) {
                                c5105Mh5 = new C5105Mh5(str6, null);
                            } else if (z11) {
                                c5105Mh5 = new C5105Mh5(null, null);
                            }
                            c4693Ma0 = ld1.A06;
                            c4693Ma0.A00(c5105Mh5);
                        }
                        return Unit.INSTANCE;
                    }
                    c6570NMsA00 = C6570NMs.A00(c4792Mbj2, ld1, 67);
                    list2 = c4792Mbj2.A02;
                    arrayListA03 = 39B.A02(list2);
                    it4 = list2.iterator();
                    while (it4.hasNext()) {
                        imagineGeneratedMedia2 = AbstractC1600L6t.A0g(it4).A01;
                        if (imagineGeneratedMedia2 != null) {
                            str8 = imagineGeneratedMedia2.A0I;
                        } else {
                            str8 = null;
                        }
                        arrayListA03.add(str8);
                    }
                    it5 = arrayListA03.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next2 = it5.next();
                            str7 = (String) next2;
                            if (str7 != null || QJX.A19(str7)) {
                            }
                        } else {
                            next2 = null;
                        }
                    }
                    str6 = (String) next2;
                    if (str6 != null || QJX.A19(str6)) {
                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                    }
                                }
                            }
                        }
                        z14 = false;
                        ld1.A0G = z14;
                        if (z13) {
                            C3960M5z c3960M5z2 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                            function1 = ld1.A0A;
                            obj9 = c3960M5z2;
                            function1.invoke(obj9);
                        } else {
                            if (z12) {
                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                            } else if (str6 != null) {
                                c5105Mh5 = new C5105Mh5(str6, null);
                            } else if (z11) {
                                c5105Mh5 = new C5105Mh5(null, null);
                            }
                            c4693Ma0 = ld1.A06;
                            c4693Ma0.A00(c5105Mh5);
                        }
                        return Unit.INSTANCE;
                    }
                    z14 = true;
                    ld1.A0G = z14;
                    if (z13) {
                        C3960M5z c3960M5z3 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                        function1 = ld1.A0A;
                        obj9 = c3960M5z3;
                        function1.invoke(obj9);
                    } else {
                        if (z12) {
                            c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                        } else if (str6 != null) {
                            c5105Mh5 = new C5105Mh5(str6, null);
                        } else if (z11) {
                            c5105Mh5 = new C5105Mh5(null, null);
                        }
                        c4693Ma0 = ld1.A06;
                        c4693Ma0.A00(c5105Mh5);
                    }
                    return Unit.INSTANCE;
                }
                z12 = false;
                if (z11) {
                    if (AbstractC5190Mia.A02(ld1.A01, ld1.A07)) {
                        z13 = true;
                        if (!(imagineError4 instanceof ImagineError.NoMEmuProfile)) {
                        }
                    }
                }
                if (z12) {
                    c6570NMsA00 = null;
                    if (c4792Mbj2 == null) {
                        list2 = c4792Mbj2.A02;
                        arrayListA03 = 39B.A02(list2);
                        it4 = list2.iterator();
                        while (it4.hasNext()) {
                            imagineGeneratedMedia2 = AbstractC1600L6t.A0g(it4).A01;
                            if (imagineGeneratedMedia2 != null) {
                                str8 = imagineGeneratedMedia2.A0I;
                            } else {
                                str8 = null;
                            }
                            arrayListA03.add(str8);
                        }
                        it5 = arrayListA03.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                next2 = it5.next();
                                str7 = (String) next2;
                                if (str7 != null) {
                                }
                            } else {
                                next2 = null;
                            }
                        }
                        str6 = (String) next2;
                        if (str6 != null) {
                            if (list2 instanceof Collection) {
                                it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                            z14 = true;
                                            ld1.A0G = z14;
                                            if (z13) {
                                                C3960M5z c3960M5z4 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                                function1 = ld1.A0A;
                                                obj9 = c3960M5z4;
                                                function1.invoke(obj9);
                                            } else {
                                                if (z12) {
                                                    c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                                } else if (str6 != null) {
                                                    c5105Mh5 = new C5105Mh5(str6, null);
                                                } else if (z11) {
                                                    c5105Mh5 = new C5105Mh5(null, null);
                                                }
                                                c4693Ma0 = ld1.A06;
                                                c4693Ma0.A00(c5105Mh5);
                                            }
                                        }
                                    }
                                }
                            } else {
                                it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                            z14 = true;
                                            ld1.A0G = z14;
                                            if (z13) {
                                                C3960M5z c3960M5z5 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                                function1 = ld1.A0A;
                                                obj9 = c3960M5z5;
                                                function1.invoke(obj9);
                                            } else {
                                                if (z12) {
                                                    c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                                } else if (str6 != null) {
                                                    c5105Mh5 = new C5105Mh5(str6, null);
                                                } else if (z11) {
                                                    c5105Mh5 = new C5105Mh5(null, null);
                                                }
                                                c4693Ma0 = ld1.A06;
                                                c4693Ma0.A00(c5105Mh5);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (list2 instanceof Collection) {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                        z14 = true;
                                        ld1.A0G = z14;
                                        if (z13) {
                                            C3960M5z c3960M5z6 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                            function1 = ld1.A0A;
                                            obj9 = c3960M5z6;
                                            function1.invoke(obj9);
                                        } else {
                                            if (z12) {
                                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                            } else if (str6 != null) {
                                                c5105Mh5 = new C5105Mh5(str6, null);
                                            } else if (z11) {
                                                c5105Mh5 = new C5105Mh5(null, null);
                                            }
                                            c4693Ma0 = ld1.A06;
                                            c4693Ma0.A00(c5105Mh5);
                                        }
                                    }
                                }
                            }
                        } else {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                        z14 = true;
                                        ld1.A0G = z14;
                                        if (z13) {
                                            C3960M5z c3960M5z7 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                            function1 = ld1.A0A;
                                            obj9 = c3960M5z7;
                                            function1.invoke(obj9);
                                        } else {
                                            if (z12) {
                                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                            } else if (str6 != null) {
                                                c5105Mh5 = new C5105Mh5(str6, null);
                                            } else if (z11) {
                                                c5105Mh5 = new C5105Mh5(null, null);
                                            }
                                            c4693Ma0 = ld1.A06;
                                            c4693Ma0.A00(c5105Mh5);
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    str6 = null;
                } else {
                    c6570NMsA00 = null;
                    if (c4792Mbj2 == null) {
                        list2 = c4792Mbj2.A02;
                        arrayListA03 = 39B.A02(list2);
                        it4 = list2.iterator();
                        while (it4.hasNext()) {
                            imagineGeneratedMedia2 = AbstractC1600L6t.A0g(it4).A01;
                            if (imagineGeneratedMedia2 != null) {
                                str8 = imagineGeneratedMedia2.A0I;
                            } else {
                                str8 = null;
                            }
                            arrayListA03.add(str8);
                        }
                        it5 = arrayListA03.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                next2 = it5.next();
                                str7 = (String) next2;
                                if (str7 != null) {
                                }
                            } else {
                                next2 = null;
                            }
                        }
                        str6 = (String) next2;
                        if (str6 != null) {
                            if (list2 instanceof Collection) {
                                it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                            z14 = true;
                                            ld1.A0G = z14;
                                            if (z13) {
                                                C3960M5z c3960M5z8 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                                function1 = ld1.A0A;
                                                obj9 = c3960M5z8;
                                                function1.invoke(obj9);
                                            } else {
                                                if (z12) {
                                                    c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                                } else if (str6 != null) {
                                                    c5105Mh5 = new C5105Mh5(str6, null);
                                                } else if (z11) {
                                                    c5105Mh5 = new C5105Mh5(null, null);
                                                }
                                                c4693Ma0 = ld1.A06;
                                                c4693Ma0.A00(c5105Mh5);
                                            }
                                        }
                                    }
                                }
                            } else {
                                it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                            z14 = true;
                                            ld1.A0G = z14;
                                            if (z13) {
                                                C3960M5z c3960M5z9 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                                function1 = ld1.A0A;
                                                obj9 = c3960M5z9;
                                                function1.invoke(obj9);
                                            } else {
                                                if (z12) {
                                                    c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                                } else if (str6 != null) {
                                                    c5105Mh5 = new C5105Mh5(str6, null);
                                                } else if (z11) {
                                                    c5105Mh5 = new C5105Mh5(null, null);
                                                }
                                                c4693Ma0 = ld1.A06;
                                                c4693Ma0.A00(c5105Mh5);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (list2 instanceof Collection) {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                        z14 = true;
                                        ld1.A0G = z14;
                                        if (z13) {
                                            C3960M5z c3960M5z10 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                            function1 = ld1.A0A;
                                            obj9 = c3960M5z10;
                                            function1.invoke(obj9);
                                        } else {
                                            if (z12) {
                                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                            } else if (str6 != null) {
                                                c5105Mh5 = new C5105Mh5(str6, null);
                                            } else if (z11) {
                                                c5105Mh5 = new C5105Mh5(null, null);
                                            }
                                            c4693Ma0 = ld1.A06;
                                            c4693Ma0.A00(c5105Mh5);
                                        }
                                    }
                                }
                            }
                        } else {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                        z14 = true;
                                        ld1.A0G = z14;
                                        if (z13) {
                                            C3960M5z c3960M5z11 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                            function1 = ld1.A0A;
                                            obj9 = c3960M5z11;
                                            function1.invoke(obj9);
                                        } else {
                                            if (z12) {
                                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                            } else if (str6 != null) {
                                                c5105Mh5 = new C5105Mh5(str6, null);
                                            } else if (z11) {
                                                c5105Mh5 = new C5105Mh5(null, null);
                                            }
                                            c4693Ma0 = ld1.A06;
                                            c4693Ma0.A00(c5105Mh5);
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    str6 = null;
                }
                z14 = false;
                ld1.A0G = z14;
                if (z13) {
                    C3960M5z c3960M5z12 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                    function1 = ld1.A0A;
                    obj9 = c3960M5z12;
                    function1.invoke(obj9);
                } else {
                    if (z12) {
                        c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                    } else if (str6 != null) {
                        c5105Mh5 = new C5105Mh5(str6, null);
                    } else if (z11) {
                        c5105Mh5 = new C5105Mh5(null, null);
                    }
                    c4693Ma0 = ld1.A06;
                    c4693Ma0.A00(c5105Mh5);
                }
                return Unit.INSTANCE;
                z13 = false;
                if (z12) {
                    c6570NMsA00 = null;
                    if (c4792Mbj2 == null) {
                        list2 = c4792Mbj2.A02;
                        arrayListA03 = 39B.A02(list2);
                        it4 = list2.iterator();
                        while (it4.hasNext()) {
                            imagineGeneratedMedia2 = AbstractC1600L6t.A0g(it4).A01;
                            if (imagineGeneratedMedia2 != null) {
                                str8 = imagineGeneratedMedia2.A0I;
                            } else {
                                str8 = null;
                            }
                            arrayListA03.add(str8);
                        }
                        it5 = arrayListA03.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                next2 = it5.next();
                                str7 = (String) next2;
                                if (str7 != null) {
                                }
                            } else {
                                next2 = null;
                            }
                        }
                        str6 = (String) next2;
                        if (str6 != null) {
                            if (list2 instanceof Collection) {
                                it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                            z14 = true;
                                            ld1.A0G = z14;
                                            if (z13) {
                                                C3960M5z c3960M5z13 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                                function1 = ld1.A0A;
                                                obj9 = c3960M5z13;
                                                function1.invoke(obj9);
                                            } else {
                                                if (z12) {
                                                    c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                                } else if (str6 != null) {
                                                    c5105Mh5 = new C5105Mh5(str6, null);
                                                } else if (z11) {
                                                    c5105Mh5 = new C5105Mh5(null, null);
                                                }
                                                c4693Ma0 = ld1.A06;
                                                c4693Ma0.A00(c5105Mh5);
                                            }
                                        }
                                    }
                                }
                            } else {
                                it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                            z14 = true;
                                            ld1.A0G = z14;
                                            if (z13) {
                                                C3960M5z c3960M5z14 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                                function1 = ld1.A0A;
                                                obj9 = c3960M5z14;
                                                function1.invoke(obj9);
                                            } else {
                                                if (z12) {
                                                    c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                                } else if (str6 != null) {
                                                    c5105Mh5 = new C5105Mh5(str6, null);
                                                } else if (z11) {
                                                    c5105Mh5 = new C5105Mh5(null, null);
                                                }
                                                c4693Ma0 = ld1.A06;
                                                c4693Ma0.A00(c5105Mh5);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (list2 instanceof Collection) {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                        z14 = true;
                                        ld1.A0G = z14;
                                        if (z13) {
                                            C3960M5z c3960M5z15 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                            function1 = ld1.A0A;
                                            obj9 = c3960M5z15;
                                            function1.invoke(obj9);
                                        } else {
                                            if (z12) {
                                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                            } else if (str6 != null) {
                                                c5105Mh5 = new C5105Mh5(str6, null);
                                            } else if (z11) {
                                                c5105Mh5 = new C5105Mh5(null, null);
                                            }
                                            c4693Ma0 = ld1.A06;
                                            c4693Ma0.A00(c5105Mh5);
                                        }
                                    }
                                }
                            }
                        } else {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                        z14 = true;
                                        ld1.A0G = z14;
                                        if (z13) {
                                            C3960M5z c3960M5z16 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                            function1 = ld1.A0A;
                                            obj9 = c3960M5z16;
                                            function1.invoke(obj9);
                                        } else {
                                            if (z12) {
                                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                            } else if (str6 != null) {
                                                c5105Mh5 = new C5105Mh5(str6, null);
                                            } else if (z11) {
                                                c5105Mh5 = new C5105Mh5(null, null);
                                            }
                                            c4693Ma0 = ld1.A06;
                                            c4693Ma0.A00(c5105Mh5);
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    str6 = null;
                } else {
                    c6570NMsA00 = null;
                    if (c4792Mbj2 == null) {
                        list2 = c4792Mbj2.A02;
                        arrayListA03 = 39B.A02(list2);
                        it4 = list2.iterator();
                        while (it4.hasNext()) {
                            imagineGeneratedMedia2 = AbstractC1600L6t.A0g(it4).A01;
                            if (imagineGeneratedMedia2 != null) {
                                str8 = imagineGeneratedMedia2.A0I;
                            } else {
                                str8 = null;
                            }
                            arrayListA03.add(str8);
                        }
                        it5 = arrayListA03.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                next2 = it5.next();
                                str7 = (String) next2;
                                if (str7 != null) {
                                }
                            } else {
                                next2 = null;
                            }
                        }
                        str6 = (String) next2;
                        if (str6 != null) {
                            if (list2 instanceof Collection) {
                                it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                            z14 = true;
                                            ld1.A0G = z14;
                                            if (z13) {
                                                C3960M5z c3960M5z17 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                                function1 = ld1.A0A;
                                                obj9 = c3960M5z17;
                                                function1.invoke(obj9);
                                            } else {
                                                if (z12) {
                                                    c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                                } else if (str6 != null) {
                                                    c5105Mh5 = new C5105Mh5(str6, null);
                                                } else if (z11) {
                                                    c5105Mh5 = new C5105Mh5(null, null);
                                                }
                                                c4693Ma0 = ld1.A06;
                                                c4693Ma0.A00(c5105Mh5);
                                            }
                                        }
                                    }
                                }
                            } else {
                                it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                            z14 = true;
                                            ld1.A0G = z14;
                                            if (z13) {
                                                C3960M5z c3960M5z18 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                                function1 = ld1.A0A;
                                                obj9 = c3960M5z18;
                                                function1.invoke(obj9);
                                            } else {
                                                if (z12) {
                                                    c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                                } else if (str6 != null) {
                                                    c5105Mh5 = new C5105Mh5(str6, null);
                                                } else if (z11) {
                                                    c5105Mh5 = new C5105Mh5(null, null);
                                                }
                                                c4693Ma0 = ld1.A06;
                                                c4693Ma0.A00(c5105Mh5);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (list2 instanceof Collection) {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                        z14 = true;
                                        ld1.A0G = z14;
                                        if (z13) {
                                            C3960M5z c3960M5z19 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                            function1 = ld1.A0A;
                                            obj9 = c3960M5z19;
                                            function1.invoke(obj9);
                                        } else {
                                            if (z12) {
                                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                            } else if (str6 != null) {
                                                c5105Mh5 = new C5105Mh5(str6, null);
                                            } else if (z11) {
                                                c5105Mh5 = new C5105Mh5(null, null);
                                            }
                                            c4693Ma0 = ld1.A06;
                                            c4693Ma0.A00(c5105Mh5);
                                        }
                                    }
                                }
                            }
                        } else {
                            it6 = list2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC1600L6t.A0g(it6).A00 != null) {
                                        z14 = true;
                                        ld1.A0G = z14;
                                        if (z13) {
                                            C3960M5z c3960M5z110 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                                            function1 = ld1.A0A;
                                            obj9 = c3960M5z110;
                                            function1.invoke(obj9);
                                        } else {
                                            if (z12) {
                                                c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                                            } else if (str6 != null) {
                                                c5105Mh5 = new C5105Mh5(str6, null);
                                            } else if (z11) {
                                                c5105Mh5 = new C5105Mh5(null, null);
                                            }
                                            c4693Ma0 = ld1.A06;
                                            c4693Ma0.A00(c5105Mh5);
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    str6 = null;
                }
                z14 = false;
                ld1.A0G = z14;
                if (z13) {
                    C3960M5z c3960M5z111 = new C3960M5z(null, c4792Mbj2.A01, null, false);
                    function1 = ld1.A0A;
                    obj9 = c3960M5z111;
                    function1.invoke(obj9);
                } else {
                    if (z12) {
                        c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError4).A00, c6570NMsA00);
                    } else if (str6 != null) {
                        c5105Mh5 = new C5105Mh5(str6, null);
                    } else if (z11) {
                        c5105Mh5 = new C5105Mh5(null, null);
                    }
                    c4693Ma0 = ld1.A06;
                    c4693Ma0.A00(c5105Mh5);
                }
                return Unit.INSTANCE;
            case 86:
                C1736LCh c1736LCh = (C1736LCh) this.A00;
                List list17 = ((MNV) obj).A01;
                List listA1X2 = QJb.A1X(list17, c1736LCh.A07.A00);
                boolean z50 = false;
                if (!(listA1X2 instanceof Collection) || !listA1X2.isEmpty()) {
                    Iterator it26 = listA1X2.iterator();
                    while (it26.hasNext()) {
                        ImagineGeneratedMedia imagineGeneratedMedia7 = AbstractC1600L6t.A0g(it26).A01;
                        if (imagineGeneratedMedia7 != null && imagineGeneratedMedia7.A01.A00()) {
                            z50 = true;
                        }
                    }
                }
                c1736LCh.A02.A0D("suggested", z50);
                Yoq yoq30 = c1736LCh.A0J;
                do {
                    value4 = yoq30.getValue();
                    C4442MPr c4442MPr2 = (C4442MPr) value4;
                    String str75 = c4442MPr2.A03;
                    String str76 = c4442MPr2.A02;
                    ImageAspectRatio imageAspectRatio4 = c4442MPr2.A00;
                    String str77 = c4442MPr2.A01;
                    boolean z51 = c4442MPr2.A05;
                    boolean z52 = c4442MPr2.A06;
                    18n.A1B(str75, str76, list17, imageAspectRatio4);
                    csz.A0h(str77);
                    c4442MPr = new C4442MPr();
                    c4442MPr.A03 = str75;
                    c4442MPr.A02 = str76;
                    c4442MPr.A04 = list17;
                    c4442MPr.A00 = imageAspectRatio4;
                    c4442MPr.A01 = str77;
                    c4442MPr.A05 = z51;
                    c4442MPr.A06 = z52;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!yoq30.AYl(value4, c4442MPr));
                if (list17.isEmpty()) {
                    z2 = false;
                } else {
                    if (!(list17 instanceof Collection) || !list17.isEmpty()) {
                        Iterator it27 = list17.iterator();
                        while (true) {
                            if (it27.hasNext()) {
                                if (AbstractC1600L6t.A0g(it27).A02 != 0Rv.A0C) {
                                    z2 = false;
                                }
                            }
                        }
                    }
                    z2 = true;
                }
                C5127MhR c5127MhR8 = (C5127MhR) QJb.A0y(list17);
                ImagineError imagineError5 = c5127MhR8 != null ? c5127MhR8.A00 : null;
                if (!z2) {
                    z3 = false;
                    if (z2) {
                        if (AbstractC5190Mia.A02(c1736LCh.A01, c1736LCh.A07)) {
                            z4 = true;
                            if (!(imagineError5 instanceof ImagineError.NoMEmuProfile)) {
                            }
                        }
                    }
                    if (!z3) {
                    }
                    c6556NMeA02 = C6556NMe.A02(c1736LCh, 144);
                    if (!z5) {
                        c6556NMeA02 = null;
                    }
                    arrayListA02 = 39B.A02(list17);
                    it2 = list17.iterator();
                    while (it2.hasNext()) {
                        imagineGeneratedMedia = AbstractC1600L6t.A0g(it2).A01;
                        if (imagineGeneratedMedia != null) {
                            str3 = imagineGeneratedMedia.A0I;
                        } else {
                            str3 = null;
                        }
                        arrayListA02.add(str3);
                    }
                    it3 = arrayListA02.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            str2 = (String) next;
                            if (str2 != null) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    str = (String) next;
                    if (z4) {
                        spotlightItem = c1736LCh.A08;
                        if (spotlightItem == null) {
                            csz.A0x("spotlightItem");
                            throw 0S4.createAndThrow();
                        }
                        int iA0C2 = 18k.A0C(list17);
                        C3957M5w c3957M5w = new C3957M5w();
                        c3957M5w.A02 = spotlightItem;
                        c3957M5w.A00 = 0;
                        c3957M5w.A01 = iA0C2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        function1 = c1736LCh.A0D;
                        obj9 = c3957M5w;
                        function1.invoke(obj9);
                    } else {
                        if (z3) {
                            c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError5).A00, c6556NMeA02);
                        } else if (str != null) {
                            c5105Mh5 = new C5105Mh5(str, null);
                        } else if (z2) {
                            c5105Mh5 = new C5105Mh5(null, null);
                        }
                        c4693Ma0 = c1736LCh.A06;
                        c4693Ma0.A00(c5105Mh5);
                    }
                    return Unit.INSTANCE;
                }
                z3 = true;
                if (!(imagineError5 instanceof ImagineError.Unknown)) {
                    z3 = false;
                    if (z2) {
                        if (AbstractC5190Mia.A02(c1736LCh.A01, c1736LCh.A07)) {
                            z4 = true;
                            if (!(imagineError5 instanceof ImagineError.NoMEmuProfile)) {
                            }
                        }
                    }
                } else if (AbstractC5190Mia.A02(c1736LCh.A01, c1736LCh.A07)) {
                    z4 = true;
                    if (!(imagineError5 instanceof ImagineError.NoMEmuProfile)) {
                    }
                }
                if (!z3 && (imagineError5 instanceof ImagineError.Unknown) && (unknown = (ImagineError.Unknown) imagineError5) != null) {
                    z5 = unknown.A01;
                }
                c6556NMeA02 = C6556NMe.A02(c1736LCh, 144);
                if (!z5) {
                    c6556NMeA02 = null;
                }
                arrayListA02 = 39B.A02(list17);
                it2 = list17.iterator();
                while (it2.hasNext()) {
                    imagineGeneratedMedia = AbstractC1600L6t.A0g(it2).A01;
                    if (imagineGeneratedMedia != null) {
                        str3 = imagineGeneratedMedia.A0I;
                    } else {
                        str3 = null;
                    }
                    arrayListA02.add(str3);
                }
                it3 = arrayListA02.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        str2 = (String) next;
                        if (str2 != null || QJX.A19(str2)) {
                        }
                    } else {
                        next = null;
                    }
                }
                str = (String) next;
                if (z4) {
                    spotlightItem = c1736LCh.A08;
                    if (spotlightItem == null) {
                        csz.A0x("spotlightItem");
                        throw 0S4.createAndThrow();
                    }
                    int iA0C3 = 18k.A0C(list17);
                    C3957M5w c3957M5w2 = new C3957M5w();
                    c3957M5w2.A02 = spotlightItem;
                    c3957M5w2.A00 = 0;
                    c3957M5w2.A01 = iA0C3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1 = c1736LCh.A0D;
                    obj9 = c3957M5w2;
                    function1.invoke(obj9);
                } else {
                    if (z3) {
                        c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError5).A00, c6556NMeA02);
                    } else if (str != null) {
                        c5105Mh5 = new C5105Mh5(str, null);
                    } else if (z2) {
                        c5105Mh5 = new C5105Mh5(null, null);
                    }
                    c4693Ma0 = c1736LCh.A06;
                    c4693Ma0.A00(c5105Mh5);
                }
                return Unit.INSTANCE;
                z4 = false;
                if (!z3) {
                }
                c6556NMeA02 = C6556NMe.A02(c1736LCh, 144);
                if (!z5) {
                    c6556NMeA02 = null;
                }
                arrayListA02 = 39B.A02(list17);
                it2 = list17.iterator();
                while (it2.hasNext()) {
                    imagineGeneratedMedia = AbstractC1600L6t.A0g(it2).A01;
                    if (imagineGeneratedMedia != null) {
                        str3 = imagineGeneratedMedia.A0I;
                    } else {
                        str3 = null;
                    }
                    arrayListA02.add(str3);
                }
                it3 = arrayListA02.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        str2 = (String) next;
                        if (str2 != null) {
                        }
                    } else {
                        next = null;
                    }
                }
                str = (String) next;
                if (z4) {
                    spotlightItem = c1736LCh.A08;
                    if (spotlightItem == null) {
                        csz.A0x("spotlightItem");
                        throw 0S4.createAndThrow();
                    }
                    int iA0C4 = 18k.A0C(list17);
                    C3957M5w c3957M5w3 = new C3957M5w();
                    c3957M5w3.A02 = spotlightItem;
                    c3957M5w3.A00 = 0;
                    c3957M5w3.A01 = iA0C4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1 = c1736LCh.A0D;
                    obj9 = c3957M5w3;
                    function1.invoke(obj9);
                } else {
                    if (z3) {
                        c5105Mh5 = new C5105Mh5(((ImagineError.Unknown) imagineError5).A00, c6556NMeA02);
                    } else if (str != null) {
                        c5105Mh5 = new C5105Mh5(str, null);
                    } else if (z2) {
                        c5105Mh5 = new C5105Mh5(null, null);
                    }
                    c4693Ma0 = c1736LCh.A06;
                    c4693Ma0.A00(c5105Mh5);
                }
                return Unit.INSTANCE;
            case 87:
                C5108Mh8 c5108Mh9 = (C5108Mh8) obj;
                C3968M6m c3968M6m = (C3968M6m) this.A00;
                if (c5108Mh9 != null && (view2 = ((Fragment) c3968M6m).mView) != null && (context2 = view2.getContext()) != null) {
                    String strA13 = c5108Mh9.A00;
                    if (strA13 == null) {
                        strA13 = AbstractC1601L6u.A11(context2);
                    }
                    Function0 function0 = c5108Mh9.A01;
                    String string10 = context2.getString(2132029389);
                    if (function0 == null) {
                        string10 = null;
                    }
                    C3968M6m.A03(c3968M6m, new NND(strA13, string10, 7, function0));
                }
                return Unit.INSTANCE;
            case 88:
                C5108Mh8 c5108Mh10 = (C5108Mh8) obj;
                C4007M8e c4007M8e = (C4007M8e) this.A00;
                if (c5108Mh10 != null && (view = ((Fragment) c4007M8e).mView) != null && (context = view.getContext()) != null) {
                    String strA14 = c5108Mh10.A00;
                    if (strA14 == null) {
                        strA14 = AbstractC1601L6u.A11(context);
                    }
                    String string11 = context.getString(2132029389);
                    if (c5108Mh10.A01 == null) {
                        string11 = null;
                    }
                    C4007M8e.A03(c4007M8e, new NND(string11, strA14, 8, c5108Mh10));
                }
                return Unit.INSTANCE;
            case 89:
                boolean zA1V11 = 001.A1V(obj);
                C4007M8e c4007M8e2 = (C4007M8e) this.A00;
                c5341MmlA00 = C5341Mml.A00(null, null, null, null, AbstractC1600L6t.A0p(c4007M8e2.A0A), null, null, null, c4007M8e2.requireContext().getString(zA1V11 ? 2132029270 : 2132029395), null, null, null, 1073741806, 0L, false, !zA1V11, false, false, false, false, false);
                abstractC3907M3x = c4007M8e2;
                abstractC3907M3x.A0N(c5341MmlA00);
                return Unit.INSTANCE;
            case 90:
            case 91:
            default:
                ((2Vu) this.A00).A03(obj);
                return Unit.INSTANCE;
            case 92:
                boolean zA1V12 = 001.A1V(obj);
                C1744LCw c1744LCw = (C1744LCw) this.A00;
                c1744LCw.A0R = zA1V12;
                Yoq yoq31 = c1744LCw.A0N;
                do {
                    value3 = yoq31.getValue();
                } while (!yoq31.AYl(value3, C5317MmK.A01(null, null, (C5317MmK) value3, null, null, null, null, null, null, null, 0.0f, 4194295, zA1V12 ? true : c1744LCw.A04.A0Q, false, false, false, false, false, false)));
                return Unit.INSTANCE;
            case 93:
                boolean zA1V13 = 001.A1V(obj);
                LCo lCo = (LCo) this.A00;
                Yoq yoq32 = lCo.A0E;
                if (zA1V13) {
                    do {
                        value2 = yoq32.getValue();
                    } while (!yoq32.AYl(value2, C5169Mi8.A01(null, null, (C5169Mi8) value2, null, null, lCo.A00.getString(2132029378), null, 0.0f, 1834495, false, false, false, false, false, false)));
                } else {
                    do {
                        value = yoq32.getValue();
                    } while (!yoq32.AYl(value, C5169Mi8.A01(null, null, (C5169Mi8) value, null, null, lCo.A00.getString(2132029379), null, 0.0f, 1834495, false, false, false, false, true, false)));
                }
                return Unit.INSTANCE;
            case 94:
                mcl = (MCL) obj;
                MCL mcl2 = MCL.SHOW_PHOTO_VALIDATION_FAILURE_DIALOG;
                C4005M8c c4005M8c = (C4005M8c) this.A00;
                c5079Mgc = (C5079Mgc) c4005M8c.A08.getValue();
                if (mcl != mcl2) {
                    switch (7Br.A07(mcl, 0)) {
                        case TonePalette.NEUTRAL /* 1 */:
                            Context context5 = c5079Mgc.A00;
                            C5079Mgc.A00(c5079Mgc, new C4746May(new DialogInterfaceOnClickListenerC5390Mna(c5079Mgc, 16), context5.getString(2132028324)), new C4746May(DialogInterfaceOnClickListenerC5384MnU.A00, context5.getString(2132028323)), context5.getString(2132028326), context5.getString(2132028325));
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            Context context6 = c5079Mgc.A00;
                            string4 = context6.getString(2132028350);
                            string5 = context6.getString(2132028349);
                            string6 = context6.getString(2132028348);
                            i = 15;
                            dialogInterfaceOnClickListenerC5390Mna2 = new DialogInterfaceOnClickListenerC5390Mna(c5079Mgc, i);
                            C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna2, string6), string4, string5);
                            break;
                        case 3:
                            Context context7 = c5079Mgc.A00;
                            string = context7.getString(2132028413);
                            string2 = context7.getString(2132028349);
                            string3 = context7.getString(2132028323);
                            dialogInterfaceOnClickListenerC5390Mna = new DialogInterfaceOnClickListenerC5390Mna(c5079Mgc, 18);
                            C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna, string3), string, string2);
                            Mm8.A02(EnumC4244MHt.A0K, c5079Mgc.A01);
                            break;
                        case 4:
                            Context context8 = c5079Mgc.A00;
                            string4 = context8.getString(2132028389);
                            string5 = context8.getString(2132028388);
                            string6 = context8.getString(2132028387);
                            i = 17;
                            dialogInterfaceOnClickListenerC5390Mna2 = new DialogInterfaceOnClickListenerC5390Mna(c5079Mgc, i);
                            C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna2, string6), string4, string5);
                            break;
                        case 5:
                            Context context9 = c5079Mgc.A00;
                            string4 = context9.getString(2132028379);
                            string5 = context9.getString(2132028378);
                            string6 = context9.getString(2132028348);
                            dialogInterfaceOnClickListenerC5390Mna2 = DialogInterfaceOnClickListenerC5386MnW.A00;
                            C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna2, string6), string4, string5);
                            break;
                        case 6:
                            Context context10 = c5079Mgc.A00;
                            string = context10.getString(2132028377);
                            string2 = context10.getString(2132028376);
                            string3 = context10.getString(2132028348);
                            dialogInterfaceOnClickListenerC5390Mna = DialogInterfaceOnClickListenerC5385MnV.A00;
                            C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna, string3), string, string2);
                            Mm8.A02(EnumC4244MHt.A0K, c5079Mgc.A01);
                            break;
                    }
                } else {
                    c5079Mgc.A01(((Fragment) c4005M8c).mView, mcl);
                }
                return Unit.INSTANCE;
            case 95:
                mcl = (MCL) obj;
                c5079Mgc = ((C4019M8q) this.A00).A02;
                switch (7Br.A07(mcl, 0)) {
                    case TonePalette.NEUTRAL /* 1 */:
                        Context context11 = c5079Mgc.A00;
                        C5079Mgc.A00(c5079Mgc, new C4746May(new DialogInterfaceOnClickListenerC5390Mna(c5079Mgc, 16), context11.getString(2132028324)), new C4746May(DialogInterfaceOnClickListenerC5384MnU.A00, context11.getString(2132028323)), context11.getString(2132028326), context11.getString(2132028325));
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        Context context12 = c5079Mgc.A00;
                        string4 = context12.getString(2132028350);
                        string5 = context12.getString(2132028349);
                        string6 = context12.getString(2132028348);
                        i = 15;
                        dialogInterfaceOnClickListenerC5390Mna2 = new DialogInterfaceOnClickListenerC5390Mna(c5079Mgc, i);
                        C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna2, string6), string4, string5);
                        break;
                    case 3:
                        Context context13 = c5079Mgc.A00;
                        string = context13.getString(2132028413);
                        string2 = context13.getString(2132028349);
                        string3 = context13.getString(2132028323);
                        dialogInterfaceOnClickListenerC5390Mna = new DialogInterfaceOnClickListenerC5390Mna(c5079Mgc, 18);
                        C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna, string3), string, string2);
                        Mm8.A02(EnumC4244MHt.A0K, c5079Mgc.A01);
                        break;
                    case 4:
                        Context context14 = c5079Mgc.A00;
                        string4 = context14.getString(2132028389);
                        string5 = context14.getString(2132028388);
                        string6 = context14.getString(2132028387);
                        i = 17;
                        dialogInterfaceOnClickListenerC5390Mna2 = new DialogInterfaceOnClickListenerC5390Mna(c5079Mgc, i);
                        C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna2, string6), string4, string5);
                        break;
                    case 5:
                        Context context15 = c5079Mgc.A00;
                        string4 = context15.getString(2132028379);
                        string5 = context15.getString(2132028378);
                        string6 = context15.getString(2132028348);
                        dialogInterfaceOnClickListenerC5390Mna2 = DialogInterfaceOnClickListenerC5386MnW.A00;
                        C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna2, string6), string4, string5);
                        break;
                    case 6:
                        Context context16 = c5079Mgc.A00;
                        string = context16.getString(2132028377);
                        string2 = context16.getString(2132028376);
                        string3 = context16.getString(2132028348);
                        dialogInterfaceOnClickListenerC5390Mna = DialogInterfaceOnClickListenerC5385MnV.A00;
                        C5079Mgc.A00(c5079Mgc, null, new C4746May(dialogInterfaceOnClickListenerC5390Mna, string3), string, string2);
                        Mm8.A02(EnumC4244MHt.A0K, c5079Mgc.A01);
                        break;
                }
                return Unit.INSTANCE;
            case 96:
                MCL mcl3 = (MCL) obj;
                C4021M8s c4021M8s = (C4021M8s) this.A00;
                C5079Mgc c5079Mgc2 = c4021M8s.A06;
                Fragment fragmentA0F = c4021M8s.A0F();
                c5079Mgc2.A01(fragmentA0F != null ? fragmentA0F.mView : null, mcl3);
                return Unit.INSTANCE;
            case 97:
                List list18 = (List) obj;
                M6T m6t = (M6T) this.A00;
                C5177MiI c5177MiI = m6t.A09;
                if (c5177MiI == null) {
                    csz.A0x("navigationManager");
                    throw 0S4.createAndThrow();
                }
                if (c5177MiI.A00 instanceof C6150N3y) {
                    csz.A0n(list18);
                    c5177MiI.A03(new C6150N3y(list18));
                    boolean z53 = list18 instanceof Collection;
                    if (!z53 || !list18.isEmpty()) {
                        Iterator it28 = list18.iterator();
                        while (it28.hasNext()) {
                            if (it28.next() instanceof N3S) {
                            }
                        }
                        if (!z53) {
                            it = list18.iterator();
                            while (it.hasNext()) {
                                if (it.next() instanceof N3U) {
                                    yoq = ((AbstractC1742LCp) m6t).A02;
                                    while (!yoq.AYl(yoq.getValue(), MCL.SHOW_PREVIEW_FAILURE_DIALOG)) {
                                    }
                                }
                            }
                        } else if (!list18.isEmpty()) {
                            it = list18.iterator();
                            while (it.hasNext()) {
                                if (it.next() instanceof N3U) {
                                    yoq = ((AbstractC1742LCp) m6t).A02;
                                    while (!yoq.AYl(yoq.getValue(), MCL.SHOW_PREVIEW_FAILURE_DIALOG)) {
                                    }
                                }
                            }
                        }
                    } else if (!list18.isEmpty()) {
                        it = list18.iterator();
                        while (it.hasNext()) {
                            if (it.next() instanceof N3U) {
                                yoq = ((AbstractC1742LCp) m6t).A02;
                                while (!yoq.AYl(yoq.getValue(), MCL.SHOW_PREVIEW_FAILURE_DIALOG)) {
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 98:
                nrr = (NRR) obj;
                c4696Ma3 = ((M6T) this.A00).A08;
                if (c4696Ma3 == null) {
                    csz.A0x("bottomSheetConfigProvider");
                    throw 0S4.createAndThrow();
                }
                z = false;
                c4696Ma3.A00(nrr, z);
                return Unit.INSTANCE;
            case 99:
                nrr = (NRR) obj;
                c4696Ma3 = ((M6U) this.A00).A09;
                if (c4696Ma3 == null) {
                    csz.A0x("bottomSheetConfigProvider");
                    throw 0S4.createAndThrow();
                }
                z = true;
                c4696Ma3.A00(nrr, z);
                return Unit.INSTANCE;
        }
    }
}
