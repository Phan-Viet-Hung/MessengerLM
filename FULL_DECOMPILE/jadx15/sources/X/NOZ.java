package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.os.Environment;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.aibot.psi.util.PsiUtil;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOZ extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOZ(1PS r3) {
        super(1);
        this.$t = 1;
        this.A00 = r3;
        this.A01 = "UNKNOWN";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:79:0x0288  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [X.LbS, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        Object obj2;
        String str;
        String strA04;
        String str2;
        String str3;
        Bitmap bitmap;
        Function1 function1;
        Object obj3;
        String strValueOf;
        Function1 function2;
        String strA01;
        switch (this.$t) {
            case 0:
                return Boolean.valueOf(4HW.A15(this.A01).equals(((C2987Lln) this.A00).A05));
            case TonePalette.NEUTRAL /* 1 */:
                MWT mwt = (MWT) 190.A03(131374);
                Context context = ((1PS) this.A00).A0B;
                String str4 = this.A01;
                csz.A0n(context);
                Intent intent = new Intent();
                intent.setComponent((ComponentName) 18k.A0n(mwt.A00));
                intent.putExtra("target_fragment", 701);
                intent.putExtra("source_ref", str4);
                if ("PYMK".length() != 0) {
                    intent.putExtra("content_hint_type", "PYMK");
                }
                0e7.A09(context, intent);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C3387LsF c3387LsF = (C3387LsF) this.A00;
                CallerContext callerContext = C3387LsF.A06;
                function2 = c3387LsF.A04;
                function2.invoke(this.A01);
                return Unit.INSTANCE;
            case 3:
                csz.A0n(obj);
                ((fum) this.A00).invoke(this.A01, obj);
                return Unit.INSTANCE;
            case 4:
                C5314MmH c5314MmH = (C5314MmH) obj;
                csz.A0n(c5314MmH);
                c5314MmH.A03 = this.A01;
                EnumC4097MBr enumC4097MBr = (EnumC4097MBr) this.A00;
                if (enumC4097MBr != null) {
                    c5314MmH.A00 = enumC4097MBr;
                }
                return Unit.INSTANCE;
            case 5:
                if (!001.A1V(obj)) {
                    String str5 = BqJ.A00;
                    MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = (MessageRepliesBottomSheetFragment) this.A00;
                    ConcurrentHashMap concurrentHashMap = MessageRepliesBottomSheetFragment.A0O;
                    FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
                    String str6 = messageRepliesBottomSheetFragment.A03;
                    Long lA0A = str6 != null ? 39F.A0A(str6) : null;
                    String str7 = this.A01;
                    csz.A0q(fbUserSession, 0);
                    BqJ.A01(fbUserSession, lA0A, 39C.A04("reason", "server_refused", 02y.A00("reply_id", str7)), 434);
                }
                MessageRepliesBottomSheetFragment.A0A((MessageRepliesBottomSheetFragment) this.A00, null);
                return Unit.INSTANCE;
            case 6:
                csz.A0n(obj);
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment2 = (MessageRepliesBottomSheetFragment) this.A00;
                ConcurrentHashMap concurrentHashMap2 = MessageRepliesBottomSheetFragment.A0O;
                PopupWindow popupWindow = messageRepliesBottomSheetFragment2.A0L;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                }
                messageRepliesBottomSheetFragment2.A0L = null;
                String str8 = this.A01;
                String str9 = (String) XDj.A00.get(obj);
                if (str9 == null) {
                    String str10 = BqJ.A00;
                    FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment2).fbUserSession;
                    String str11 = messageRepliesBottomSheetFragment2.A03;
                    Long lA0A2 = str11 != null ? 39F.A0A(str11) : null;
                    csz.A0q(fbUserSession2, 0);
                    BqJ.A01(fbUserSession2, lA0A2, 39C.A04("reason", "unsupported_pair", 02y.A00("reply_id", str8)), 434);
                } else {
                    MessageRepliesBottomSheetFragment.A0C(messageRepliesBottomSheetFragment2, str8, str9, null);
                }
                return Unit.INSTANCE;
            case 7:
            case 8:
            default:
                C3294Lqk c3294Lqk = (C3294Lqk) this.A00;
                List list = C3294Lqk.A03;
                function2 = c3294Lqk.A02;
                function2.invoke(this.A01);
                return Unit.INSTANCE;
            case 9:
                function2 = ((C3574LvH) this.A00).A09;
                function2.invoke(this.A01);
                return Unit.INSTANCE;
            case 10:
                obj2 = (C2405LbS) obj;
                csz.A0n((Object) obj2);
                String str12 = this.A01;
                MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) this.A00;
                csz.A0n(str12);
                csz.A0o(msgrQuicksnapArchive);
                String str13 = obj2.A01;
                if (str12.equals(str13)) {
                    Set set = obj2.A02;
                    csz.A0f(set);
                    C2405LbS c2405LbS = new C2405LbS();
                    c2405LbS.A01 = str13;
                    c2405LbS.A00 = msgrQuicksnapArchive;
                    c2405LbS.A02 = set;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c2405LbS;
                }
                return obj2;
            case 11:
                function2 = (Function1) this.A00;
                function2.invoke(this.A01);
                return Unit.INSTANCE;
            case 12:
                MME mme = (MME) obj;
                csz.A0q(mme, 0);
                Iterator it = QJX.A14(this.A01, new char[]{'{', '}'}, 0).iterator();
                while (it.hasNext()) {
                    String strA0n = 001.A0n(it);
                    if (QJX.A1K(strA0n, "|", false)) {
                        List listA14 = QJX.A14(strA0n, new char[]{'|'}, 0);
                        String str14 = (String) QJb.A0y(listA14);
                        if (str14 == null) {
                            str14 = "";
                        }
                        if (listA14.size() <= 3 || (strA01 = 39B.A01("|", QJb.A1R(listA14, 3))) == null || QJX.A19(strA01)) {
                            mme.A01.append((CharSequence) str14);
                        } else {
                            mme.A00(str14, str14, new NOZ(strA01, 11, (Function1) this.A00));
                        }
                    } else {
                        mme.A01.append((CharSequence) strA0n);
                    }
                }
                return Unit.INSTANCE;
            case 13:
                B3W b3w = (B3W) obj;
                csz.A0n(b3w);
                Function3 function3 = ((C3617Lvy) this.A00).A0E;
                if (function3 != null) {
                    function3.invoke(Integer.valueOf(b3w.A01), Integer.valueOf(b3w.A00), this.A01);
                }
                return Unit.INSTANCE;
            case 14:
                AbstractC5180MiP.A02(Fv3.A0L(obj).A00(), MDZ.SELECTION);
                function2 = (Function1) this.A00;
                function2.invoke(this.A01);
                return Unit.INSTANCE;
            case 15:
                List list2 = (List) obj;
                csz.A0n(list2);
                C5233MkC c5233MkC = (C5233MkC) this.A00;
                if (csz.areEqual(c5233MkC.A06.A06, this.A01)) {
                    19I.A0D(c5233MkC.A04).markerPoint(544418043, c5233MkC.A00, "open_messages_loaded");
                    C4719MaX c4719MaX = c5233MkC.A06;
                    c4719MaX.A09 = PsiUtil.A0B(list2);
                    C4719MaX.A00(c4719MaX);
                }
                return Unit.INSTANCE;
            case 16:
                List list3 = (List) obj;
                csz.A0n(list3);
                C5233MkC c5233MkC2 = (C5233MkC) this.A00;
                String str15 = c5233MkC2.A06.A06;
                String str16 = this.A01;
                if (csz.areEqual(str15, str16)) {
                    19I.A0D(c5233MkC2.A04).markerPoint(544418043, c5233MkC2.A00, "relevant_open_messages_received");
                    if (list3.isEmpty()) {
                        C4719MaX c4719MaX2 = c5233MkC2.A06;
                        c4719MaX2.A09 = QJa.A00;
                        C4719MaX.A00(c4719MaX2);
                    } else {
                        PsiUtil.A0G(c5233MkC2.A02, list3, new NOZ(str16, c5233MkC2, 15));
                    }
                }
                return Unit.INSTANCE;
            case 17:
                MetaAiVoiceStateApi metaAiVoiceStateApiA0b = AbstractC1603L6w.A0b(obj);
                if (metaAiVoiceStateApiA0b != null) {
                    metaAiVoiceStateApiA0b.sendMessage(this.A01, (ChatHistory) this.A00);
                }
                return Unit.INSTANCE;
            case 18:
                69K r8 = (69K) obj;
                csz.A0q(r8, 0);
                Integer num = (Integer) this.A00;
                String str17 = this.A01;
                if (str17 == null) {
                    str17 = r8.A03;
                }
                java.util.Map map = r8.A04;
                Integer num2 = r8.A01;
                csz.A0n(map);
                return new 69K(num, (Integer) null, num2, str17, map, false, false);
            case 19:
                C5314MmH c5314MmH2 = (C5314MmH) obj;
                csz.A0n(c5314MmH2);
                c5314MmH2.A03 = this.A01;
                c5314MmH2.A00 = (EnumC4097MBr) this.A00;
                return Unit.INSTANCE;
            case 20:
                bitmap = (Bitmap) obj;
                function1 = ((C3431Lsx) this.A00).A04;
                strValueOf = String.valueOf(this.A01);
                if (bitmap != null) {
                    N2M n2m = new N2M();
                    n2m.A01 = strValueOf;
                    n2m.A00 = bitmap;
                    obj3 = n2m;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(obj3);
                }
                return Unit.INSTANCE;
            case 21:
                Bitmap bitmap2 = (Bitmap) obj;
                function1 = ((C3351Lrf) this.A00).A02;
                String strValueOf2 = String.valueOf(this.A01);
                if (bitmap2 != null) {
                    N3B n3b = new N3B();
                    n3b.A01 = strValueOf2;
                    n3b.A00 = bitmap2;
                    obj3 = n3b;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(obj3);
                }
                return Unit.INSTANCE;
            case 22:
                bitmap = (Bitmap) obj;
                function1 = ((C3401LsT) this.A00).A02;
                strValueOf = String.valueOf(this.A01);
                if (bitmap != null) {
                    N2M n2m2 = new N2M();
                    n2m2.A01 = strValueOf;
                    n2m2.A00 = bitmap;
                    obj3 = n2m2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(obj3);
                }
                return Unit.INSTANCE;
            case 23:
                Bitmap bitmap3 = (Bitmap) obj;
                if (bitmap3 != null) {
                    Context context2 = (Context) this.A00;
                    String str18 = this.A01;
                    LinkedHashSet linkedHashSet = MgP.A01;
                    File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                    File file = new File(externalStoragePublicDirectory, 0SF.A0b(str18, ".jpg"));
                    Intent intent2 = new Intent("com.meta.ai.notify.ACTION_DOWNLOAD_COMPLETE");
                    try {
                        externalStoragePublicDirectory.mkdir();
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            bitmap3.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            MediaScannerConnection.scanFile(context2, new String[]{file.toString()}, null, C5406Mnq.A00);
                            intent2.putExtra("download_success", true);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ct0.A00(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (IOException e) {
                        0sS.A0H("MediaDownloader", "Failed to save bitmap to Pictures", e);
                        intent2.putExtra("download_success", false);
                    }
                    18l.A0Q().A0H(context2, intent2);
                }
                return Unit.INSTANCE;
            case 24:
                ViewModel viewModel = (ViewModel) this.A00;
                1G9.A07(new C6445NHa(obj, viewModel, this.A01, null, 13), ViewModelKt.getViewModelScope(viewModel));
                return Unit.INSTANCE;
            case 25:
                6KS r9 = (Fragment) obj;
                csz.A0n(r9);
                C4015M8m c4015M8m = (C4015M8m) this.A00;
                if (c4015M8m.isAdded() && !AbstractC1601L6u.A1Y(c4015M8m)) {
                    6KS r2 = c4015M8m.getChildFragmentManager().A0a("SideChatFragment");
                    if (r2 != null) {
                        if (r2.isHidden()) {
                            C4015M8m.A02(r2, c4015M8m);
                        }
                        str3 = this.A01;
                        if (str3 != null && (r2 instanceof 6KS)) {
                            r2.A1j(str3);
                        }
                    } else {
                        C4015M8m.A02(r9, c4015M8m);
                        str3 = this.A01;
                        if (str3 != null && (r9 instanceof 6KS)) {
                            r2 = r9;
                            r2.A1j(str3);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 26:
                java.util.Map map2 = (java.util.Map) obj;
                csz.A0n(map2);
                return Dhh.A0o(this.A01, this.A00, map2);
            case 27:
                java.util.Map map3 = (java.util.Map) obj;
                csz.A0n(map3);
                return Dhh.A0o(this.A01, this.A00, map3);
            case 28:
                C4381MNi c4381MNi = (C4381MNi) obj;
                csz.A0n(c4381MNi);
                C4382MNj c4382MNj = c4381MNi.A01;
                String strA05 = null;
                strA05 = null;
                if (c4382MNj != null && (str2 = c4382MNj.A01) != null) {
                    strA05 = C5337Mmh.A04(str2);
                }
                String str19 = "";
                obj2 = strA05;
                if (strA05 == null) {
                    obj2 = "";
                }
                C4382MNj c4382MNj2 = c4381MNi.A00;
                if (c4382MNj2 != null && (str = c4382MNj2.A01) != null && (strA04 = C5337Mmh.A04(str)) != null) {
                    str19 = strA04;
                }
                int length = obj2.length();
                if (length > 0 && str19.length() > 0) {
                    return 0SF.A0o((String) obj2, "-", str19);
                }
                if (length <= 0) {
                    return this.A01;
                }
                return obj2;
            case 29:
                csz.A0n(obj);
                ((fum) this.A00).invoke(obj, this.A01);
                return Unit.INSTANCE;
            case 30:
                csz.A0n(obj);
                ((fum) this.A00).invoke(obj, this.A01);
                return Unit.INSTANCE;
            case 31:
                csz.A0n(obj);
                ((fum) this.A00).invoke(this.A01, obj);
                return Unit.INSTANCE;
            case 32:
                csz.A0n(obj);
                ((fum) this.A00).invoke(this.A01, obj);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOZ(String str, int i, Function1 function1) {
        super(1);
        this.$t = i;
        switch (i) {
            case 11:
            case 14:
                this.A00 = function1;
                this.A01 = str;
                break;
            case 12:
            case 13:
            default:
                this.A01 = str;
                this.A00 = function1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOZ(String str, Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
    }
}
