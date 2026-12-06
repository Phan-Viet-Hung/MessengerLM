package X;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerSaveHelper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.bloks.messenger.hosting.screens.MSGAppScreenConfig;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.messaging.aiagent.artifact.MessengerArtifactFileForwardHandler$onSaveFile$3;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.presence.status.viewer.closefriends.CloseFriendsConsumptionBottomSheetFragment;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import com.meta.metaai.shared.consentnux.data.MAINuxPrivacyConfig;
import com.meta.metaai.shared.consentnux.data.MAITextWithEntitiesModel;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6571NMt extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public static Object A00(2Gk r1, Object obj, Object obj2, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C6571NMt(i, r1, obj, obj2), objArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:205:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:250:0x09b3 A[PHI: r3
      0x09b3: PHI (r3v59 X.ex6) = (r3v43 X.ex6), (r3v47 X.ex6), (r3v58 X.ex6), (r3v61 X.ex6) binds: [B:248:0x097c, B:243:0x0938, B:189:0x0764, B:184:0x0748] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:345:0x0d14 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:346:0x0d16  */
    /* JADX WARN: Code duplicated, block: B:348:0x0d1c  */
    /* JADX WARN: Code duplicated, block: B:432:0x1097  */
    /* JADX WARN: Code duplicated, block: B:465:0x1174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:466:0x1176  */
    /* JADX WARN: Code duplicated, block: B:468:0x117c  */
    /* JADX WARN: Code duplicated, block: B:471:0x1186  */
    /* JADX WARN: Code duplicated, block: B:473:0x1190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:474:0x1192  */
    /* JADX WARN: Code duplicated, block: B:477:0x11a3  */
    /* JADX WARN: Code duplicated, block: B:480:0x11ab  */
    /* JADX WARN: Code duplicated, block: B:483:0x11ba  */
    /* JADX WARN: Code duplicated, block: B:485:0x11dd  */
    /* JADX WARN: Code duplicated, block: B:488:0x1220  */
    /* JADX WARN: Code duplicated, block: B:489:0x1227  */
    /* JADX WARN: Code duplicated, block: B:490:0x122b  */
    /* JADX WARN: Code duplicated, block: B:491:0x122f  */
    /* JADX WARN: Code duplicated, block: B:496:0x1243  */
    /* JADX WARN: Code duplicated, block: B:498:0x1248  */
    /* JADX WARN: Code duplicated, block: B:500:0x124d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:501:0x124f  */
    /* JADX WARN: Code duplicated, block: B:503:0x1256  */
    /* JADX WARN: Instruction removed from duplicated block: B:483:0x11ba, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [X.1Rt, X.MGY] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [X.1NX, X.MEJ] */
    /* JADX WARN: Type inference failed for: r9v25 */
    public static Object A01(C6571NMt c6571NMt, int i) throws JSONException, 0S4, 0Up {
        Context context;
        boolean z;
        Object objA0L;
        C5283MlA c5283MlA;
        Object objA0L2;
        String str;
        Integer num;
        String str2;
        int i2;
        String str3;
        L9P l9p;
        Activity activity;
        java.util.Map mapA03;
        Function0 function0;
        Object obj;
        String str4;
        Function1 function1;
        ArrayList arrayListA02;
        List listA11;
        boolean z2;
        String strA11;
        ex6 ex6Var;
        N4S n4s;
        C3061Lmz c3061LmzA0P;
        boolean z3;
        Object obj2;
        Object string;
        Function1 function2;
        Function0 function3;
        Object obj3;
        C5341Mml c5341Mml;
        Fuk fuk;
        ?? r9;
        ?? r10;
        C5305Mm2 c5305Mm2;
        Fqo fqo;
        fum fumVar;
        switch (i) {
            case 74:
                ((Lifecycle) c6571NMt.A00).removeObserver((LifecycleObserver) c6571NMt.A01);
                ((C2870Lju) c6571NMt.A02).A00.A0N(MCI.DISMISSED);
                return Unit.INSTANCE;
            case 75:
                return ((NSW) c6571NMt.A02).FZM(Fv3.A06(c6571NMt.A01), (NS1) c6571NMt.A00);
            case 76:
                2Gk r8 = (2Gk) c6571NMt.A01;
                1PS r7 = r8.A0D;
                1Px r2 = AbstractC1646L8n.A00(r7.A0B);
                C3487Ltr c3487Ltr = (C3487Ltr) c6571NMt.A02;
                int i3 = c3487Ltr.A00;
                if (i3 > 0) {
                    r2.A0M = i3;
                    if (c3487Ltr.A03 == null) {
                        r2.A0Z = TextUtils.TruncateAt.END;
                    }
                }
                int i4 = c3487Ltr.A01;
                if (i4 > 0) {
                    r2.A0P = i4;
                }
                r2.A0b = c3487Ltr.A06;
                5dD r1 = c3487Ltr.A04;
                if (r1 != null) {
                    r2.A0a = r1;
                }
                r2.A0q = c3487Ltr.A0F;
                Integer num2 = c3487Ltr.A0C;
                if (num2 != null) {
                    r2.A0C = num2.intValue();
                }
                AbstractC4258MIh abstractC4258MIh = c3487Ltr.A09;
                if (abstractC4258MIh instanceof M3b) {
                    M3b m3b = (M3b) abstractC4258MIh;
                    r2.A0J = r8.Fzs(m3b.A00);
                    r2.A0K = r8.Fzs(m3b.A01);
                }
                C4426MPb c4426MPb = (C4426MPb) c6571NMt.A00;
                r2.A06 = 0.0f;
                r2.A0B = c4426MPb.A02;
                r2.A0X = null;
                r2.A0Y = c4426MPb.A03;
                int i5 = c3487Ltr.A02;
                int iFzs = r8.Fzs(2J6.A0b(i5 > 0 ? i5 : c4426MPb.A00));
                r2.A0V = iFzs;
                2RC r3 = c4426MPb.A04;
                if (r3 instanceof 2RC) {
                    r2.A04 = Fv3.A00(r8, 2J6.A0b(r3.A00));
                } else if (!(r3 instanceof C1662L9d)) {
                    throw 18k.A1A();
                }
                TextUtils.TruncateAt truncateAt = c3487Ltr.A03;
                if (truncateAt != null) {
                    r2.A0Z = truncateAt;
                }
                NQH nqh = c4426MPb.A04;
                if (!(nqh instanceof 2RC)) {
                    if (!(nqh instanceof C1662L9d)) {
                        throw 18k.A1A();
                    }
                    r2.A05 = ((C1662L9d) nqh).A00;
                }
                r2.A03 = c4426MPb.A01 / (iFzs / r7.A0E.A02.getDisplayMetrics().scaledDensity);
                r2.A0d = c3487Ltr.A08;
                CharSequence charSequence = c3487Ltr.A0A;
                if (charSequence != null) {
                    r2.A0f = charSequence;
                }
                if (c4426MPb.A05) {
                    r2.A0g = 0Rv.A00;
                }
                Integer num3 = c3487Ltr.A0D;
                if (num3 == null) {
                    return r2;
                }
                r2.A0H = num3.intValue();
                return r2;
            case 77:
            case 79:
                return ((NSW) c6571NMt.A00).FZM(Fv3.A06(c6571NMt.A02), (NS1) c6571NMt.A01);
            case 78:
                return 0Uz.A01(A02(c6571NMt.A01, c6571NMt.A00, c6571NMt.A02, 77));
            case 80:
                return 0Uz.A01(A02(c6571NMt.A01, c6571NMt.A00, c6571NMt.A02, 79));
            case 81:
                Fv3.A1W(c6571NMt.A02);
                Fv3.A1X(c6571NMt.A00);
                Fv3.A1X(c6571NMt.A01);
                return Unit.INSTANCE;
            case 82:
                2Gk r6 = (2Gk) c6571NMt.A00;
                1PS r11 = r6.A0D;
                Object objA0L3 = r11.A0L(C5283MlA.class);
                if (objA0L3 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                C5283MlA c5283MlA2 = (C5283MlA) objA0L3;
                c5283MlA2.A03("login_button_clicked", "", 4NS.A0N());
                C3107Lnj c3107Lnj = (C3107Lnj) c6571NMt.A02;
                String strA02 = L9P.A02(c3107Lnj.A01);
                String strA03 = L9P.A02(c3107Lnj.A00);
                int length = strA02.length();
                if (length != 0 && strA03.length() != 0) {
                    c3107Lnj.A05.invoke();
                    Context context2 = r11.A0B;
                    AbstractC4942MeC.A01(context2);
                    Object objA0L4 = r11.A0L(C5090Mgp.class);
                    if (objA0L4 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    C5090Mgp c5090Mgp = (C5090Mgp) objA0L4;
                    2Vu r12 = (2Vu) c6571NMt.A01;
                    int iA04 = Fv7.A04(r12);
                    boolean z4 = c3107Lnj.A07;
                    C1664L9f c1664L9fA03 = C1664L9f.A03(r12, c3107Lnj, 125);
                    L7M l7mA00 = L7M.A00(c5283MlA2, c3107Lnj, r12, r6, 38);
                    csz.A0q(context2, 0);
                    c5090Mgp.A03.invoke();
                    Activity activityA00 = C5090Mgp.A00(context2);
                    19I r0 = UoM.A00;
                    R90 r90 = ((CredentialManagerSaveHelper) 1FV.A01(activityA00, 166389)).A01;
                    r90.A01 = strA02;
                    r90.A00 = strA03;
                    C5090Mgp.A01("password", "NATIVE_LOGIN_FORM", iA04);
                    HashMap mapA12 = 001.A12();
                    mapA12.put("credential_type", "password");
                    String strA0L = 1Y8.A0L(strA03);
                    csz.A0t(strA0L, 4HV.A00(54));
                    mapA12.put("password", strA0L);
                    mapA12.put(QJC.A00(34), strA02);
                    mapA12.put("try_num", String.valueOf(iA04));
                    mapA12.put("device_id", 1Y8.A0H());
                    mapA12.put("family_device_id", 1Y8.A0I());
                    19I r13 = UoM.A00;
                    19I.A0H(r13);
                    mapA12.put("waterfall_id", L74.A00.A02());
                    mapA12.put("machine_id", 1Y8.A0J());
                    mapA12.put("server_login_source", "login");
                    mapA12.put("event_flow", "login_manual");
                    mapA12.put("event_step", "home_page");
                    mapA12.put("from_native_screen", 001.A0M());
                    18l.A1R(QJC.A00(176), mapA12, z4);
                    LinkedHashMap linkedHashMapA0D = 4NS.A0D(02y.A01("username", strA02));
                    if (c5090Mgp.A00.isDone()) {
                        try {
                            String str5 = (String) c5090Mgp.A00.get();
                            SettableFuture settableFuture = new SettableFuture();
                            c5090Mgp.A00 = settableFuture;
                            1Y8.A0W(settableFuture);
                            if (!Dhg.A1W(str5)) {
                                linkedHashMapA0D.put("challenge_nonce", str5);
                                19I.A0H(r13);
                                HashMap map = new HashMap(linkedHashMapA0D);
                                map.put("challenge_nonce", str5);
                                mapA03 = ((Uqc) 19I.A0F(19h.A00(196695))).A01(18k.A0w(new JSONObject(map)));
                                csz.A0a(mapA03);
                            } else {
                                mapA03 = 39C.A03("errorMessage", "Login request fired before challenge nonce fetch has finished");
                            }
                        } catch (Exception e) {
                            SettableFuture settableFuture2 = new SettableFuture();
                            c5090Mgp.A00 = settableFuture2;
                            1Y8.A0W(settableFuture2);
                            mapA03 = 39C.A03("errorMessage", 0SF.A0b("Missing challenge nonce. Fetch failed due to ", e.getMessage()));
                        }
                    } else {
                        mapA03 = 39C.A03("errorMessage", "Login request fired before challenge nonce fetch has finished");
                    }
                    mapA12.put("attestation_result", mapA03);
                    Swz swzA00 = UoM.A00(activityA00);
                    UjV ujV = new UjV("com.bloks.www.bloks.caa.login.async.send_login_request");
                    ujV.A02 = 3oF.A01(mapA12);
                    ujV.A00 = new Mz9(c5090Mgp, c1664L9fA03, l7mA00, 2);
                    ujV.A00(activityA00, swzA00);
                    break;
                } else {
                    boolean zA0o = 002.A0o(length);
                    02y r14 = 02y.A00("login_source", "Login");
                    String str6 = (zA0o ? 0Rv.A00 : 0Rv.A01).intValue() != 0 ? "auth" : "id";
                    String strA00 = fv3.A00(23);
                    java.util.Map mapA04 = 39C.A04(strA00, str6, r14);
                    long j = zA0o ? 3540020 : 3540021;
                    LinkedHashMap linkedHashMapA0B = 4NS.A0B(4NS.A0D(02y.A01("login_credential_type", zA0o ? "Username" : "Password")), mapA04);
                    LinkedHashMap linkedHashMapA00 = C5283MlA.A00();
                    linkedHashMapA00.put("fblite_client_id", "");
                    1Y8.A0Z("login_failed", "login_manual", "login_failure", 4NS.A0B(linkedHashMapA00, linkedHashMapA0B), "", j);
                    boolean zA0o2 = 002.A0o(length);
                    boolean zA0o3 = 002.A0o(strA03.length());
                    MBS mbs = c3107Lnj.A02;
                    MBS mbs2 = MBS.USERNAME;
                    boolean z5 = (mbs == mbs2 && zA0o2) || (mbs == MBS.PASSWORD && zA0o3);
                    if (!18m.A1V(c3107Lnj.A03, true)) {
                        Context context3 = r11.A0B;
                        if (!(context3 instanceof Activity) || (activity = (Activity) context3) == null || activity.getCurrentFocus() == null) {
                            if (length == 0) {
                                l9p = c3107Lnj.A01;
                            } else {
                                l9p = c3107Lnj.A00;
                            }
                            l9p.A07();
                        } else if (z5) {
                            context = r11.A0B;
                            z = c3107Lnj.A02 == mbs2;
                            csz.A0o(context);
                            objA0L = r11.A0L(C5283MlA.class);
                            if (objA0L != null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            c5283MlA = (C5283MlA) objA0L;
                            objA0L2 = r11.A0L(C5090Mgp.class);
                            if (objA0L2 != null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            if (z) {
                                str = "Username";
                            } else {
                                str = "Password";
                            }
                            String strA0o = 0SF.A0o("Empty ", str, ".");
                            02y r4 = 02y.A00("login_source", "Login");
                            if (z) {
                                num = 0Rv.A00;
                            } else {
                                num = 0Rv.A01;
                            }
                            if (num.intValue() != 0) {
                                str2 = "auth";
                            } else {
                                str2 = "id";
                            }
                            c5283MlA.A03("login_error_dialog_shown", strA0o, 39C.A04(strA00, str2, r4));
                            if (z) {
                                Comparator comparator = DiP.A02;
                                i2 = QJb.A1f(3Bc.A0C(new String[]{000.A00(81), 000.A00(522)}), context.getPackageName()) ? 2132023110 : 2132023109;
                                str3 = "login_no_username_error_dialog_ok_clicked";
                            } else {
                                i2 = 2132023104;
                                str3 = "login_no_password_error_dialog_ok_clicked";
                            }
                            String string2 = context.getString(2132027242);
                            DialogInterfaceOnClickListenerC5367MnD dialogInterfaceOnClickListenerC5367MnD = new DialogInterfaceOnClickListenerC5367MnD(str3, c5283MlA, 2);
                            MN8 mn8 = new MN8();
                            mn8.A01 = string2;
                            mn8.A00 = dialogInterfaceOnClickListenerC5367MnD;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String string3 = context.getString(2132027243);
                            DialogInterfaceOnClickListenerC5368MnE dialogInterfaceOnClickListenerC5368MnE = new DialogInterfaceOnClickListenerC5368MnE(1, context, c5283MlA, objA0L2, z);
                            MN8 mn9 = new MN8();
                            mn9.A01 = string3;
                            mn9.A00 = dialogInterfaceOnClickListenerC5368MnE;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC4511MSm.A00(r6, mn8, mn9, context.getString(i2), "");
                        } else {
                            if (length == 0) {
                                l9p = c3107Lnj.A01;
                            } else {
                                l9p = c3107Lnj.A00;
                            }
                            l9p.A07();
                        }
                    } else if (z5) {
                        context = r11.A0B;
                        if (c3107Lnj.A02 == mbs2) {
                        }
                        csz.A0o(context);
                        objA0L = r11.A0L(C5283MlA.class);
                        if (objA0L != null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        c5283MlA = (C5283MlA) objA0L;
                        objA0L2 = r11.A0L(C5090Mgp.class);
                        if (objA0L2 != null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        if (z) {
                            str = "Username";
                        } else {
                            str = "Password";
                        }
                        String strA0o2 = 0SF.A0o("Empty ", str, ".");
                        02y r5 = 02y.A00("login_source", "Login");
                        if (z) {
                            num = 0Rv.A00;
                        } else {
                            num = 0Rv.A01;
                        }
                        if (num.intValue() != 0) {
                            str2 = "auth";
                        } else {
                            str2 = "id";
                        }
                        c5283MlA.A03("login_error_dialog_shown", strA0o2, 39C.A04(strA00, str2, r5));
                        if (z) {
                            Comparator comparator2 = DiP.A02;
                            if (QJb.A1f(3Bc.A0C(new String[]{000.A00(81), 000.A00(522)}), context.getPackageName())) {
                            }
                            str3 = "login_no_username_error_dialog_ok_clicked";
                        } else {
                            i2 = 2132023104;
                            str3 = "login_no_password_error_dialog_ok_clicked";
                        }
                        String string4 = context.getString(2132027242);
                        DialogInterfaceOnClickListenerC5367MnD dialogInterfaceOnClickListenerC5367MnD2 = new DialogInterfaceOnClickListenerC5367MnD(str3, c5283MlA, 2);
                        MN8 mn10 = new MN8();
                        mn10.A01 = string4;
                        mn10.A00 = dialogInterfaceOnClickListenerC5367MnD2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        String string5 = context.getString(2132027243);
                        DialogInterfaceOnClickListenerC5368MnE dialogInterfaceOnClickListenerC5368MnE2 = new DialogInterfaceOnClickListenerC5368MnE(1, context, c5283MlA, objA0L2, z);
                        MN8 mn11 = new MN8();
                        mn11.A01 = string5;
                        mn11.A00 = dialogInterfaceOnClickListenerC5368MnE2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC4511MSm.A00(r6, mn10, mn11, context.getString(i2), "");
                    } else {
                        if (length == 0) {
                            l9p = c3107Lnj.A01;
                        } else {
                            l9p = c3107Lnj.A00;
                        }
                        l9p.A07();
                    }
                }
                return Unit.INSTANCE;
            case 83:
                C5090Mgp c5090Mgp2 = (C5090Mgp) c6571NMt.A02;
                Context context4 = (Context) c6571NMt.A01;
                List list = (List) c6571NMt.A00;
                arrayListA02 = null;
                U9p u9p = T1o.A0b;
                T1n t1n = T1o.A0d;
                T1m t1m = T1m.A05;
                U9o u9o = U9o.A04;
                T1o t1oA03 = UvK.A03(u9p, t1n, t1m, (CdsOpenScreenDismissCallback) null);
                String str7 = c5090Mgp2.A02.A00;
                19I r15 = UoM.A00;
                QOK qok = new QOK();
                qok.A0A = t1oA03;
                MSGAppScreenConfig mSGAppScreenConfig = new MSGAppScreenConfig(qok);
                MLZ mlz = new MLZ();
                HashMap mapA13 = 001.A12();
                mlz.A05 = mapA13;
                mlz.A04 = 001.A12();
                mlz.A03 = 001.A12();
                mlz.A02 = Fv3.A0y(0);
                mlz.A01 = context4;
                mlz.A00 = 719983200;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                18l.A1R("feta_remove_profile_in_f2", mapA13, true);
                if (list != null && !list.isEmpty()) {
                    mlz.A04.put("account_list", list);
                }
                mlz.A04.put("remove_profile", new T06(new YK6(new C1664L9f(context4, c5090Mgp2, 128), mlz, 80)));
                mlz.A05.put("device_id", 1Y8.A0H());
                19I.A0H(UoM.A00);
                mlz.A05.put("waterfall_id", L74.A00.A02());
                mlz.A05.put("calling_screen_id", str7);
                HashMap mapA01 = 3oF.A01(mlz.A05);
                java.util.Map map2 = mlz.A04;
                ArrayList arrayListA0z = 001.A0z();
                HashMap mapA14 = 001.A12();
                int i6 = mlz.A00;
                mapA14.putAll(mlz.A03);
                Skk.A00(mlz.A01, (SparseArray) null, mSGAppScreenConfig, (Srx) null, (ViJ) null, "com.bloks.www.bloks.caa.login.feta_aymh_removal_screen", (String) null, arrayListA0z, mapA14, map2, mapA01, i6, 32);
                return arrayListA02;
            case 84:
                4HW.A1R(c6571NMt.A01);
                C5057MgD.A00.A00((65P) c6571NMt.A02, (C5283MlA) c6571NMt.A00);
                return Unit.INSTANCE;
            case 85:
                function0 = ((C2873Ljx) c6571NMt.A02).A02;
                function0.invoke();
                C5057MgD.A00.A00((2Gk) c6571NMt.A01, (C5283MlA) c6571NMt.A00);
                return Unit.INSTANCE;
            case 86:
                function0 = ((C3017LmH) c6571NMt.A02).A02;
                function0.invoke();
                C5057MgD.A00.A00((2Gk) c6571NMt.A01, (C5283MlA) c6571NMt.A00);
                return Unit.INSTANCE;
            case 87:
                View view = (View) c6571NMt.A02;
                view.removeOnLayoutChangeListener((View.OnLayoutChangeListener) c6571NMt.A00);
                view.removeCallbacks((Runnable) c6571NMt.A01);
                return Unit.INSTANCE;
            case 88:
                C3639LwL c3639LwL = (C3639LwL) c6571NMt.A02;
                if (c3639LwL.A0E && (obj = c6571NMt.A01) != null) {
                    ((2Vu) c6571NMt.A00).A04(C6615NOm.A04(obj, c3639LwL, 34));
                }
                return C6567NMp.A00(57);
            case 89:
                if (!((C3639LwL) c6571NMt.A02).A0E) {
                    return null;
                }
                TextPaint textPaint = new TextPaint(1);
                2Gk r16 = (2Gk) c6571NMt.A01;
                MPL mpl = (MPL) c6571NMt.A00;
                textPaint.setTextSize(Fv3.A00(r16, 2J6.A0b(mpl.A02)));
                textPaint.setTypeface(mpl.A04);
                textPaint.setLetterSpacing(mpl.A00);
                return textPaint;
            case 90:
                C3109Lnl c3109Lnl = (C3109Lnl) c6571NMt.A02;
                Fv3.A1Z(c3109Lnl.A05, c3109Lnl.A00);
                M4O m4o = (M4O) c6571NMt.A00;
                if (m4o != null && (str4 = m4o.A07) != null) {
                    Long.parseLong(str4);
                }
                2np r17 = (2np) c6571NMt.A01;
                Dhg.A1I(Fv3.A0u(r17));
                AbstractC1600L6t.A1T(r17, c3109Lnl.A00);
                return C6567NMp.A00(84);
            case 91:
                CharSequence charSequenceA0Y = QJX.A0Y(((L9P) c6571NMt.A01).A04());
                C1612L7f.A04((2Vu) c6571NMt.A00, charSequenceA0Y, 110);
                function1 = ((C3148LoO) c6571NMt.A02).A08;
                string = charSequenceA0Y.toString();
                function1.invoke(string);
                return Unit.INSTANCE;
            case 92:
                2Gk r18 = (2Gk) c6571NMt.A01;
                Function0 function4 = (Function0) c6571NMt.A00;
                7HS r19 = 7HS.A0z;
                String strA0I = 2ZT.A0I(r18, 2132018704);
                MGY mgy = MGY.A2n;
                MGY mgy2 = MGY.A3N;
                MGW mgw = MGW.A2B;
                MGW mgw2 = MGW.A2C;
                Integer num4 = 0Rv.A00;
                MGT mgt = MGT.A0m;
                MGX mgx = MGX.A2N;
                return new C4036M9h(r19, mgy2, mgy, mgt, MGU.A1D, mgw2, mgw, mgx, mgx, num4, 0Rv.A01, strA0I, function4, true);
            case 93:
                C5281Ml8.A03((C5281Ml8) c6571NMt.A02, (C5155Mhu) c6571NMt.A01, (Function0) c6571NMt.A00);
                return Unit.INSTANCE;
            case 94:
                C5281Ml8.A02((C5281Ml8) c6571NMt.A02, (C5155Mhu) c6571NMt.A01, (Function0) c6571NMt.A00);
                return Unit.INSTANCE;
            case 95:
                ImagineEditCanvasParams imagineEditCanvasParams = (ImagineEditCanvasParams) c6571NMt.A00;
                Function1 function5 = (Function1) c6571NMt.A01;
                C4008M8f c4008M8f = (C4008M8f) c6571NMt.A02;
                Function1 function6 = c4008M8f.A04;
                if (function6 == null) {
                    csz.A0x("onMEmuOnboardingResult");
                    throw 0S4.createAndThrow();
                }
                Function0 function7 = c4008M8f.A03;
                if (function7 == null) {
                    csz.A0x("onDestroy");
                    throw 0S4.createAndThrow();
                }
                NRZ nrz = c4008M8f.A01;
                18n.A19(imagineEditCanvasParams, function5);
                csz.A0f(function6);
                C3968M6m c3968M6m = new C3968M6m();
                HqE.A0x(c3968M6m, "fragment_props", imagineEditCanvasParams);
                c3968M6m.A06 = function5;
                c3968M6m.A05 = function6;
                c3968M6m.A04 = function7;
                ((M8N) c3968M6m).A00 = nrz;
                return c3968M6m;
            case 96:
                ImagineEditCanvasParams imagineEditCanvasParams2 = (ImagineEditCanvasParams) c6571NMt.A00;
                Function1 function8 = (Function1) c6571NMt.A01;
                C3967M6l c3967M6l = (C3967M6l) c6571NMt.A02;
                Function1 function9 = c3967M6l.A03;
                if (function9 == null) {
                    csz.A0x("onMEmuOnboardingResult");
                    throw 0S4.createAndThrow();
                }
                Function0 function10 = c3967M6l.A02;
                if (function10 == null) {
                    csz.A0x("onDestroy");
                    throw 0S4.createAndThrow();
                }
                NRZ nrz2 = ((M8N) c3967M6l).A00;
                18n.A19(imagineEditCanvasParams2, function8);
                csz.A0f(function9);
                C3968M6m c3968M6m2 = new C3968M6m();
                HqE.A0x(c3968M6m2, "fragment_props", imagineEditCanvasParams2);
                c3968M6m2.A06 = function8;
                c3968M6m2.A05 = function9;
                c3968M6m2.A04 = function10;
                ((M8N) c3968M6m2).A00 = nrz2;
                return c3968M6m2;
            case 97:
                if (((C3580LvN) c6571NMt.A02).A03 != 0Rv.A01 || !AbstractC1602L6v.A1Z(c6571NMt.A00)) {
                    return null;
                }
                ((62i) c6571NMt.A01).A02(0, 0);
                return null;
            case 98:
                C4836McS c4836McS = (C4836McS) c6571NMt.A02;
                boolean z6 = false;
                if (!c4836McS.A08 && !c4836McS.A0B && !c4836McS.A0A) {
                    List list2 = (List) c6571NMt.A00;
                    if (list2 != null) {
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    C5243MkT c5243MkT = (C5243MkT) it.next();
                                    if (c5243MkT.A03 != 0Rv.A00 || !c5243MkT.A04) {
                                    }
                                } else if (list2 != null || list2.isEmpty()) {
                                    z6 = true;
                                }
                            }
                        } else if (list2 != null) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                    } else if (!c4836McS.A07) {
                        if (list2 != null) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                    }
                }
                Fv4.A1H((2Vu) c6571NMt.A01, z6);
                return Unit.INSTANCE;
            case 99:
                CanvasCreationViewModel canvasCreationViewModel = ((C3283LqZ) c6571NMt.A02).A01;
                C6085N1j.A04((C6085N1j) canvasCreationViewModel.A02, "begin_typing", CanvasCreationViewModel.A05(canvasCreationViewModel, ((L9P) c6571NMt.A01).A04().toString()));
                L82.A02((2Vu) c6571NMt.A00, 144);
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                C4447MPw c4447MPw = (C4447MPw) c6571NMt.A00;
                if (c4447MPw == null) {
                    return QJa.A00;
                }
                List<C5160Mhz> list3 = c4447MPw.A07;
                Object objA0w = Fv3.A0w(c6571NMt.A01);
                2Vu r110 = (2Vu) c6571NMt.A02;
                csz.A0f(r110);
                arrayListA02 = 39B.A02(list3);
                for (C5160Mhz c5160Mhz : list3) {
                    boolean z7 = false;
                    if (objA0w != null && (listA11 = ANR.A11(objA0w, (java.util.Map) r110.getValue())) != null && listA11.contains(c5160Mhz)) {
                        z7 = true;
                    }
                    csz.A0n(c5160Mhz);
                    String str8 = c5160Mhz.A02;
                    String str9 = c5160Mhz.A06;
                    String str10 = c5160Mhz.A08;
                    String str11 = c5160Mhz.A07;
                    String str12 = c5160Mhz.A03;
                    String str13 = c5160Mhz.A05;
                    String str14 = c5160Mhz.A04;
                    MPx mPx = new MPx();
                    mPx.A00 = str8;
                    mPx.A04 = str9;
                    mPx.A07 = z7;
                    mPx.A06 = str10;
                    mPx.A05 = str11;
                    mPx.A01 = str12;
                    mPx.A03 = str13;
                    mPx.A02 = str14;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(mPx);
                }
                return arrayListA02;
            case 101:
                C3110Lnm c3110Lnm = (C3110Lnm) c6571NMt.A02;
                2Gk r20 = (2Gk) c6571NMt.A01;
                NRY nry = (NRY) c6571NMt.A00;
                Function1 function11 = c3110Lnm.A06;
                1nX r21 = 39B.A05();
                int i7 = 0;
                if (nry instanceof N4S) {
                    if (c3110Lnm.A08) {
                        MB3 mb3 = c3110Lnm.A04;
                        csz.A0q(mb3, 1);
                        M5X m5x = new M5X(0, true);
                        m5x.A00 = mb3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r21.add(m5x);
                    }
                    if (c3110Lnm.A07) {
                        r21.add(new M5W(1, true));
                    }
                    N4S n4s2 = (N4S) nry;
                    List list4 = n4s2.A00.A00;
                    if (!list4.isEmpty()) {
                        M5Y m5y = new M5Y(2, true);
                        m5y.A00 = list4;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r21.add(m5y);
                    }
                    List<ImagineSuggestion> list5 = n4s2.A01;
                    ArrayList arrayListA03 = 39B.A02(list5);
                    for (ImagineSuggestion imagineSuggestion : list5) {
                        if (imagineSuggestion.A03 == MC4.MEMU) {
                            z2 = true;
                            strA11 = AbstractC1600L6t.A11(2ZT.A0I(r20, 2132029392), imagineSuggestion.A05);
                        } else {
                            z2 = false;
                            strA11 = imagineSuggestion.A05;
                        }
                        int size = r21.size();
                        CreatorAttribution creatorAttribution = imagineSuggestion.A02;
                        csz.A0n(strA11);
                        C3092LnU c3092LnU = new C3092LnU();
                        c3092LnU.A02 = strA11;
                        c3092LnU.A00 = creatorAttribution;
                        c3092LnU.A06 = z2;
                        c3092LnU.A05 = true;
                        c3092LnU.A07 = false;
                        c3092LnU.A03 = null;
                        c3092LnU.A04 = null;
                        c3092LnU.A01 = null;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C3936M5b c3936M5b = new C3936M5b(c3092LnU, imagineSuggestion, size);
                        if (!18n.A1W(strA11, function11)) {
                            r21.add(c3936M5b);
                        }
                        arrayListA03.add(Unit.INSTANCE);
                    }
                } else if (nry instanceof N4U) {
                    do {
                        r21.add(new C3936M5b(null, null, r21.size()));
                        i7++;
                    } while (i7 < 6);
                }
                return 39B.A07(r21);
            case 102:
                2Gk r22 = (2Gk) c6571NMt.A00;
                Bitmap bitmapCopy = ((C2796Lii) c6571NMt.A02).A01.A01;
                Paint paint = (Paint) c6571NMt.A01;
                if (bitmapCopy != null && !bitmapCopy.isRecycled() && paint != null) {
                    try {
                        if (!bitmapCopy.isMutable()) {
                            bitmapCopy = bitmapCopy.copy(Bitmap.Config.ARGB_8888, true);
                        }
                        csz.A0p(bitmapCopy);
                        Bitmap bitmapA00 = AbstractC1605L6y.A00(bitmapCopy, 8.0f);
                        NativeBlurFilter.iterativeBoxBlur(bitmapA00, 2, 3);
                        new Canvas(bitmapA00).drawPaint(paint);
                        return new BitmapDrawable(r22.A0D.A0B.getResources(), bitmapA00);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                return null;
            case 103:
                2Gk r23 = (2Gk) c6571NMt.A01;
                C2796Lii c2796Lii = (C2796Lii) c6571NMt.A02;
                Bitmap bitmapCopy2 = c2796Lii.A01.A01;
                Paint paint2 = (Paint) c6571NMt.A00;
                BitmapDrawable bitmapDrawable = null;
                if (!bitmapCopy2.isRecycled() && paint2 != null) {
                    try {
                        if (!bitmapCopy2.isMutable()) {
                            bitmapCopy2 = bitmapCopy2.copy(Bitmap.Config.ARGB_8888, true);
                        }
                        new Canvas(bitmapCopy2).drawPaint(paint2);
                        bitmapDrawable = new BitmapDrawable(r23.A0D.A0B.getResources(), bitmapCopy2);
                        break;
                    } catch (OutOfMemoryError unused2) {
                    }
                }
                c2796Lii.A02.invoke(c2796Lii.A01);
                return bitmapDrawable;
            case 104:
                if (((C3581LvO) c6571NMt.A02).A04 != 0Rv.A01 || !AbstractC1602L6v.A1Z(c6571NMt.A00)) {
                    return null;
                }
                ((62i) c6571NMt.A01).A02(0, 0);
                return null;
            case 105:
                function1 = (Function1) c6571NMt.A01;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) c6571NMt.A00;
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) c6571NMt.A02;
                String str15 = imagineGeneratedMedia.A0C;
                String str16 = imagineGeneratedMedia.A0D;
                N2T n2t = new N2T();
                n2t.A00 = feedbackSuggestionPreviewState;
                n2t.A03 = false;
                n2t.A01 = str15;
                n2t.A02 = str16;
                obj2 = n2t;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                string = obj2;
                function1.invoke(string);
                return Unit.INSTANCE;
            case 106:
                C1745LCx c1745LCx = ((C3090LnS) c6571NMt.A02).A00;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState2 = (FeedbackSuggestionPreviewState) c6571NMt.A00;
                ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) c6571NMt.A01;
                String str17 = imagineGeneratedMedia2.A0C;
                String str18 = imagineGeneratedMedia2.A0D;
                N2T n2t2 = new N2T();
                n2t2.A00 = feedbackSuggestionPreviewState2;
                n2t2.A03 = true;
                n2t2.A01 = str17;
                n2t2.A02 = str18;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1745LCx.A09(n2t2);
                return Unit.INSTANCE;
            case 107:
                if (Build.VERSION.SDK_INT < 33) {
                    ex6Var = (NSE) c6571NMt.A01;
                    if (ex6Var.A00 != 0) {
                        ex6Var.requestPermission();
                    }
                    return Unit.INSTANCE;
                }
                LD1 ld1 = ((C2707LhH) c6571NMt.A02).A01;
                ImagineGeneratedMedia imagineGeneratedMedia3 = (ImagineGeneratedMedia) c6571NMt.A00;
                csz.A0n(imagineGeneratedMedia3);
                C5178MiL c5178MiL = ld1.A02;
                String strA01 = LD1.A00(ld1, imagineGeneratedMedia3.A09);
                boolean zA1W = 001.A1W(imagineGeneratedMedia3.A01, MGL.MEMU);
                String str19 = imagineGeneratedMedia3.A0A;
                String str20 = imagineGeneratedMedia3.A0C;
                String str21 = imagineGeneratedMedia3.A0D;
                String str22 = imagineGeneratedMedia3.A08;
                c5178MiL.A0B(strA01, str19, str20, str21, str22, zA1W);
                AbstractC1603L6w.A0y(ld1.A00, MgP.A00, imagineGeneratedMedia3, AbstractC1603L6w.A0o(str22, str22));
                return Unit.INSTANCE;
            case 108:
                if (Build.VERSION.SDK_INT < 33) {
                    ex6Var = (NSE) c6571NMt.A01;
                    if (ex6Var.A00 != 0) {
                        ex6Var.requestPermission();
                    }
                    return Unit.INSTANCE;
                }
                C1736LCh c1736LCh = ((C2709LhJ) c6571NMt.A02).A01;
                ImagineGeneratedMedia imagineGeneratedMedia4 = (ImagineGeneratedMedia) c6571NMt.A00;
                csz.A0n(imagineGeneratedMedia4);
                C5178MiL c5178MiL2 = c1736LCh.A02;
                boolean zA1W2 = 001.A1W(imagineGeneratedMedia4.A01, MGL.MEMU);
                String str23 = imagineGeneratedMedia4.A0A;
                String str24 = imagineGeneratedMedia4.A0C;
                String str25 = imagineGeneratedMedia4.A0D;
                String str26 = imagineGeneratedMedia4.A08;
                c5178MiL2.A0B("suggested", str23, str24, str25, str26, zA1W2);
                AbstractC1603L6w.A0y(c1736LCh.A00, MgP.A00, imagineGeneratedMedia4, AbstractC1603L6w.A0o(str26, str26));
                return Unit.INSTANCE;
            case 109:
                InterfaceC6739NTh interfaceC6739NTh = (InterfaceC6739NTh) c6571NMt.A00;
                C3507LuB c3507LuB = (C3507LuB) c6571NMt.A02;
                1Rt r24 = C3507LuB.A03;
                InterfaceC6707NSb interfaceC6707NSb = c3507LuB.A01;
                65P r25 = (65P) c6571NMt.A01;
                interfaceC6739NTh.ECF(Fv3.A05(r25), interfaceC6707NSb);
                interfaceC6739NTh.DjQ(Fv3.A05(r25), c3507LuB.A01);
                return Unit.INSTANCE;
            case 110:
                InterfaceC6739NTh interfaceC6739NTh2 = (InterfaceC6739NTh) c6571NMt.A00;
                C3507LuB c3507LuB2 = (C3507LuB) c6571NMt.A02;
                1Rt r26 = C3507LuB.A03;
                interfaceC6739NTh2.ECG(Fv4.A04(c6571NMt.A01), c3507LuB2.A01);
                return Unit.INSTANCE;
            case 111:
                NRY nry2 = (NRY) c6571NMt.A00;
                if (!(nry2 instanceof N4S) || (n4s = (N4S) nry2) == null) {
                    return QJa.A00;
                }
                List list6 = n4s.A01;
                ArrayList arrayListA04 = 39B.A02(list6);
                int i8 = 0;
                for (Object obj4 : list6) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    arrayListA04.add(new C3936M5b(null, (ImagineSuggestion) obj4, i8));
                    i8 = i9;
                }
                return arrayListA04;
            case 112:
                20X r27 = 1Rt.A02;
                1Rt r28 = Fv5.A0Q(r27, 100.0f);
                C3091LnT c3091LnT = (C3091LnT) c6571NMt.A02;
                2Gk r29 = (2Gk) c6571NMt.A01;
                Drawable drawable = (Drawable) c6571NMt.A00;
                ArrayList arrayListA0z2 = 001.A0z();
                List list7 = c3091LnT.A04;
                if (((ImagineSuggestion) QJb.A0x(list7)).A01 == MCF.IMAGE) {
                    List list8 = c3091LnT.A04;
                    ArrayList arrayListA0z3 = 001.A0z();
                    Iterator it2 = list8.iterator();
                    while (it2.hasNext()) {
                        String str27 = ((ImagineSuggestion) it2.next()).A08;
                        if (str27 != null) {
                            arrayListA0z3.add(09E.A04(str27));
                        }
                    }
                    if (c3091LnT.A06 && arrayListA0z3.size() > 1) {
                        z3 = 3fc.A00 ? false : true;
                    }
                    1Rt r30 = Fv5.A0Q(r27, 100.0f);
                    c3061LmzA0P = new C3061Lmz();
                    c3061LmzA0P.A05 = arrayListA0z3;
                    c3061LmzA0P.A04 = "SpotlightMediaItemComponent";
                    c3061LmzA0P.A02 = drawable;
                    c3061LmzA0P.A06 = z3;
                    c3061LmzA0P.A00 = 1750;
                    c3061LmzA0P.A01 = 2500;
                    c3061LmzA0P.A03 = r30;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    ImagineSuggestion imagineSuggestion2 = (ImagineSuggestion) QJb.A0x(list7);
                    String str28 = imagineSuggestion2.A08;
                    c3061LmzA0P = str28 == null ? AbstractC1600L6t.A0P() : new TjU((Drawable) null, Fv5.A0Q(r27, 100.0f), (Integer) null, (Integer) null, str28, imagineSuggestion2.A07, (Function1) null, 0L, true, true, false);
                }
                arrayListA0z2.add(c3061LmzA0P);
                ImagineSuggestion imagineSuggestion3 = (ImagineSuggestion) QJb.A0x(c3091LnT.A04);
                String str29 = c3091LnT.A02;
                if (str29 == null) {
                    str29 = imagineSuggestion3.A05;
                }
                String strA0I2 = 2ZT.A0I(r29, imagineSuggestion3.A03 != MC4.IMAGINE_USER_UPLOADED_IMAGE ? 2132029804 : 2132029805);
                if (!QJX.A19(str29)) {
                    1Rt r31 = 2QL.A0E(2QL.A06(r27), Fv8.A0o());
                    ArrayList arrayListA0z4 = 001.A0z();
                    CreatorAttribution creatorAttribution2 = imagineSuggestion3.A02;
                    boolean z8 = !c3091LnT.A07;
                    String str30 = c3091LnT.A03;
                    csz.A0n(str29);
                    C3092LnU c3092LnU2 = new C3092LnU();
                    c3092LnU2.A02 = str29;
                    c3092LnU2.A00 = creatorAttribution2;
                    c3092LnU2.A06 = true;
                    c3092LnU2.A05 = z8;
                    c3092LnU2.A07 = true;
                    c3092LnU2.A03 = str30;
                    c3092LnU2.A04 = strA0I2;
                    c3092LnU2.A01 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z4.add(c3092LnU2);
                    arrayListA0z2.add(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                }
                return new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            case 113:
                if (Build.VERSION.SDK_INT < 33) {
                    ex6Var = (NSE) c6571NMt.A01;
                    if (ex6Var.A00 != 0) {
                        ex6Var.requestPermission();
                    }
                    return Unit.INSTANCE;
                }
                function1 = ((C3351Lrf) c6571NMt.A02).A02;
                ImagineGeneratedMedia imagineGeneratedMedia5 = (ImagineGeneratedMedia) c6571NMt.A00;
                csz.A0n(imagineGeneratedMedia5);
                N3A n3a = new N3A();
                n3a.A00 = imagineGeneratedMedia5;
                obj2 = n3a;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                string = obj2;
                function1.invoke(string);
                return Unit.INSTANCE;
            case 114:
                if (Build.VERSION.SDK_INT < 33) {
                    ex6Var = (NSE) c6571NMt.A01;
                    if (ex6Var.A00 != 0) {
                        ex6Var.requestPermission();
                    }
                    return Unit.INSTANCE;
                }
                function1 = ((C3401LsT) c6571NMt.A02).A05;
                string = c6571NMt.A00;
                function1.invoke(string);
                return Unit.INSTANCE;
            case 115:
                if (002.A0q(((NSE) c6571NMt.A01).A00, 0)) {
                    C6143N3r c6143N3r = (C6143N3r) c6571NMt.A00;
                    if ((c6143N3r != null ? c6143N3r.A00 : null) instanceof N3Z) {
                        ((C2885Lk9) c6571NMt.A02).A02.A0G(M6P.A00);
                        return null;
                    }
                }
                return null;
            case 116:
                if (002.A0q(((NSE) c6571NMt.A01).A00, 0)) {
                    C6143N3r c6143N3r2 = (C6143N3r) c6571NMt.A00;
                    if ((c6143N3r2 != null ? c6143N3r2.A00 : null) instanceof N3Z) {
                        ((C2965LlR) c6571NMt.A02).A02.A0G(M6P.A00);
                        return null;
                    }
                }
                return null;
            case 117:
                2Vu r32 = (2Vu) c6571NMt.A01;
                Object obj5 = c6571NMt.A00;
                C6613NOk.A05(r32, obj5, 135);
                function2 = ((C3139LoF) c6571NMt.A02).A09;
                obj3 = obj5;
                function2.invoke(obj3);
                return Unit.INSTANCE;
            case 118:
                Object obj6 = c6571NMt.A01;
                C6615NOm c6615NOmA04 = C6615NOm.A04(c6571NMt.A00, c6571NMt.A02, 76);
                csz.A0q(obj6, 0);
                C3966M6k c3966M6k = new C3966M6k();
                HqE.A0x(c3966M6k, "fragment_props", obj6);
                c3966M6k.A00 = c6615NOmA04;
                return c3966M6k;
            case 119:
                C3484Lto c3484Lto = (C3484Lto) c6571NMt.A02;
                CharSequence charSequence2 = c3484Lto.A01;
                if (charSequence2.length() > 0 || c3484Lto.A00.A04().length() == 0) {
                    L9P l9p2 = c3484Lto.A00;
                    l9p2.A0A(charSequence2);
                    int length2 = AbstractC1602L6v.A1Z(c6571NMt.A00) ? charSequence2.length() : 0;
                    L9P.A03(l9p2, length2, length2);
                }
                C6613NOk.A05((2Vu) c6571NMt.A01, c3484Lto, 147);
                return null;
            case 120:
                C3176Loq c3176Loq = (C3176Loq) c6571NMt.A02;
                CharSequence charSequenceA04 = c3176Loq.A03.A04();
                c3176Loq.A03.A06();
                C6607NOe.A03((2Vu) c6571NMt.A00, 6);
                if (!3C9.A0J(charSequenceA04, (CharSequence) Fv3.A0w(c6571NMt.A01)) && (function3 = c3176Loq.A06) != null) {
                    function3.invoke();
                }
                function2 = c3176Loq.A0D;
                obj3 = charSequenceA04;
                function2.invoke(obj3);
                return Unit.INSTANCE;
            case 121:
                2Vu r33 = (2Vu) c6571NMt.A01;
                C3176Loq c3176Loq2 = (C3176Loq) c6571NMt.A02;
                C6613NOk.A05(r33, c3176Loq2, 151);
                C6607NOe.A03((2Vu) c6571NMt.A00, 7);
                c3176Loq2.A07.invoke();
                return Unit.INSTANCE;
            case 122:
                C6607NOe.A03((2Vu) c6571NMt.A00, 8);
                ((C3176Loq) c6571NMt.A02).A08.invoke();
                C6607NOe.A03((2Vu) c6571NMt.A01, 9);
                return Unit.INSTANCE;
            case 123:
                M8E.A02((M8E) c6571NMt.A02, null);
                ((ImagineVideoViewModel) c6571NMt.A01).A0J((ImagineVideoPromptPiece) c6571NMt.A00, null);
                return Unit.INSTANCE;
            case 124:
                Function1 function12 = (Function1) c6571NMt.A00;
                MNZ mnz = (MNZ) c6571NMt.A01;
                function12.invoke(mnz);
                View viewA06 = ((65P) c6571NMt.A02).BMg().A06(mnz.A00);
                if (viewA06 != null) {
                    viewA06.performHapticFeedback(1);
                }
                return Unit.INSTANCE;
            case 125:
                6wr r34 = (Hq3) c6571NMt.A02;
                N6I n6i = (N6I) c6571NMt.A00;
                6wr r35 = r34;
                csz.A0o(n6i);
                if (RoK.A00(n6i.A05) == null) {
                    L8I.A0S(r35, r35.A08, r35.A0H, 2);
                } else {
                    6wr.A01(r35, n6i, new C6438NGg(r35, null, 1), new MessengerArtifactFileForwardHandler$onSaveFile$3(r35, n6i, null));
                }
                return Unit.INSTANCE;
            case 126:
                1PS r36 = (1PS) c6571NMt.A01;
                C5110MhA c5110MhA = (C5110MhA) c6571NMt.A00;
                Object obj7 = c6571NMt.A02;
                AbstractC5259Mkl.A01(r36, c5110MhA, C6563NMl.A03(obj7, 48), C6563NMl.A03(obj7, 49), C1655L8w.A01(30));
                return Unit.INSTANCE;
            case 127:
                1PS r37 = (1PS) c6571NMt.A01;
                C5110MhA c5110MhA2 = (C5110MhA) c6571NMt.A00;
                Object obj8 = c6571NMt.A02;
                AbstractC5259Mkl.A01(r37, c5110MhA2, C6563NMl.A03(obj8, 54), C6563NMl.A03(obj8, 55), C1655L8w.A01(30));
                return Unit.INSTANCE;
            case 128:
                L9P l9p3 = (L9P) c6571NMt.A00;
                String strA12 = 4HW.A12(l9p3.A04());
                if (!QJX.A19(strA12)) {
                    l9p3.A06();
                    l9p3.A0A("");
                    C6607NOe.A03((2Vu) c6571NMt.A01, 21);
                    function2 = (Function1) c6571NMt.A02;
                    obj3 = strA12;
                    function2.invoke(obj3);
                }
                return Unit.INSTANCE;
            case 129:
                if (!AbstractC1602L6v.A1Z(c6571NMt.A00)) {
                    return null;
                }
                C3410Lsc c3410Lsc = (C3410Lsc) c6571NMt.A02;
                long j2 = C3410Lsc.A07;
                if (!c3410Lsc.A06) {
                    return null;
                }
                2np r38 = (2np) c6571NMt.A01;
                if (Fv7.A1a(r38)) {
                    return null;
                }
                c3410Lsc.A01.A06();
                r38.A01();
                return null;
            case 130:
                M40 m40 = (M40) c6571NMt.A02;
                ScheduleMessageViewModel scheduleMessageViewModelA0o = AbstractC1600L6t.A0o(m40.A01);
                N0Q n0q = (N0Q) c6571NMt.A00;
                C4431MPg c4431MPg = n0q.A03;
                boolean z9 = n0q.A07;
                Context context5 = m40.getContext();
                if (context5 == null) {
                    1Rt r39 = null;
                    fuk = null;
                    MGY mgy3 = null;
                    MGV mgv = null;
                    c5341Mml = new C5341Mml(r39, fuk, mgy3, mgv, "", r39, r39, 1073741822, false);
                    r9 = mgy3;
                    r10 = mgv;
                } else {
                    fuk = null;
                    r9 = 0;
                    r10 = 0;
                    c5341Mml = new C5341Mml(null, null, null, null, MEJ.Default, null, new C5161Mi0(7HS.A11, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6612NOj.A03(m40, 65), 2132029188), M9I.A00, null, MGY.A2d, null, MGV.A0E, context5.getString(((N0Q) m40.A0D()).A03 == null ? 2132029755 : 2132029269), null, null, QJa.A00, null, null, null, 2J6.A08(), false, false, false, true, true, false, false, false, true, false);
                }
                C3246Lpy c3246LpyA00 = C6208N6m.A00(c5341Mml, m40, 2);
                Context context6 = m40.getContext();
                C3246Lpy c3246LpyA01 = C6208N6m.A00(context6 == null ? new C5341Mml(fuk, r9, r10, fuk, "", fuk, fuk, 1073741822, false) : new C5341Mml(fuk, r9, r10, fuk, MEJ.Default, fuk, new C5161Mi0(7HS.A0v, MGY.A2b, fuk, fuk, fuk, MGV.A02, fuk, 0Rv.A00, C6612NOj.A03(m40, 66), 2132029181), M9I.A00, fuk, MGY.A2d, fuk, MGV.A0E, context6.getString(2132024088), fuk, fuk, QJa.A00, fuk, fuk, fuk, 2J6.A08(), false, false, false, true, true, false, false, false, true, false), m40, 3);
                C5305Mm2 c5305Mm3 = (C5305Mm2) c6571NMt.A01;
                csz.A0n(scheduleMessageViewModelA0o);
                C3025LmP c3025LmP = new C3025LmP();
                c3025LmP.A01 = scheduleMessageViewModelA0o;
                c3025LmP.A02 = c4431MPg;
                c3025LmP.A03 = c3246LpyA00;
                c3025LmP.A04 = c3246LpyA01;
                c3025LmP.A00 = c5305Mm3;
                c3025LmP.A05 = z9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3025LmP;
            case 131:
                M40 m41 = new M40();
                N0Q n0q2 = (N0Q) c6571NMt.A02;
                InterfaceC6707NSb interfaceC6707NSb2 = (InterfaceC6707NSb) c6571NMt.A01;
                AbstractC6054N0c abstractC6054N0c = (AbstractC6054N0c) c6571NMt.A00;
                if (!(abstractC6054N0c instanceof NR8)) {
                    abstractC6054N0c = null;
                }
                m41.setArguments(AbstractC5257Mkj.A00(n0q2, abstractC6054N0c, interfaceC6707NSb2));
                return m41;
            case 132:
                Date date = ((C5331Mmb) c6571NMt.A01).A08;
                Context context7 = (Context) c6571NMt.A00;
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(date);
                if (calendar2.get(1) == calendar.get(1) && calendar2.get(6) == calendar.get(6)) {
                    return context7.getString(2132029749);
                }
                String strA17 = AbstractC1602L6v.A17("EEE, MMM d", date, Fv8.A14());
                csz.A0a(strA17);
                return strA17;
            case 133:
                if (c6571NMt.A00 == null || (c5305Mm2 = ((C2971LlX) c6571NMt.A02).A00) == null) {
                    return null;
                }
                return new C5305Mm2((C4377MNe) c6571NMt.A01, 0Rv.A0N, 0Rv.A1G, c5305Mm2.A08, c5305Mm2.A07, 24);
            case 134:
                6wj r40 = FoaLinkLauncher.A00;
                Context context8 = (Context) c6571NMt.A00;
                InterfaceC6707NSb interfaceC6707NSb3 = (InterfaceC6707NSb) c6571NMt.A02;
                String str31 = ((86f) c6571NMt.A01).A02;
                if (str31 == null) {
                    throw 18l.A0W();
                }
                r40.A00(context8, interfaceC6707NSb3, 0Rv.A0u, 0Rv.A00, str31);
                return Unit.INSTANCE;
            case 135:
                MAITextWithEntitiesModel mAITextWithEntitiesModel = ((MAINuxPrivacyConfig) c6571NMt.A00).A02;
                if (mAITextWithEntitiesModel == null) {
                    return null;
                }
                2Gk r41 = (2Gk) c6571NMt.A01;
                return AbstractC4533MTk.A00(r41.A0D.A0B, r41, ((C3505Lu9) c6571NMt.A02).A00, mAITextWithEntitiesModel).toString();
            case 136:
                1PS r42 = (1PS) c6571NMt.A01;
                C5110MhA c5110MhA3 = (C5110MhA) c6571NMt.A00;
                Object obj9 = c6571NMt.A02;
                AbstractC5259Mkl.A01(r42, c5110MhA3, C6563NMl.A03(obj9, 115), C6563NMl.A03(obj9, 116), C1655L8w.A01(30));
                return Unit.INSTANCE;
            case 137:
                20X r43 = 1Rt.A02;
                1Rt r44 = Fv5.A0Q(r43, 100.0f);
                C3579LvM c3579LvM = (C3579LvM) c6571NMt.A02;
                2Gk r45 = (2Gk) c6571NMt.A01;
                Drawable drawable2 = (Drawable) c6571NMt.A00;
                Function1 function13 = c3579LvM.A0B;
                1Jx r46 = c3579LvM.A04;
                InterfaceC6691NRl interfaceC6691NRl = c3579LvM.A05;
                if ((interfaceC6691NRl instanceof C6205N6j) && function13 != null) {
                    return function13.invoke(r44);
                }
                if (!(interfaceC6691NRl instanceof C6206N6k) || (fqo = c3579LvM.A03) == null) {
                    return AbstractC1600L6t.A0P();
                }
                8f6 r111 = c3579LvM.A0D ? 8f6.A00(Fv3.A00(r45, c3579LvM.A01)) : null;
                ArrayList arrayListA0z5 = 001.A0z();
                1Rt r47 = c3579LvM.A07 != null ? 4bK.A01(r45.A0D, r43, "image_fade_in_transition") : null;
                ImageView.ScaleType scaleType = c3579LvM.A02;
                ewE ewe = c3579LvM.A06;
                int i10 = c3579LvM.A00;
                1Rt r112 = Fv5.A0Q(2QR.A01(r43, C6612NOj.A03(c3579LvM, 90)), 100.0f).A00(r47);
                boolean z10 = c3579LvM.A0C;
                Fv6.A1a(new GZk((ColorFilter) null, drawable2, scaleType, ewe, r111, fqo, (1Jx) null, r112, z10 ? MC9.GIF : MC9.PHOTO, (CharSequence) null, (Object) null, "MetaAiImageComponent", (Function1) null, i10, true, z10, true, false, false), r46, arrayListA0z5);
                return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
            case 138:
                C4838McU c4838McU = (C4838McU) c6571NMt.A02;
                if (c4838McU.A0C && (fumVar = c4838McU.A0B) != null) {
                    fumVar.invoke(c6571NMt.A01, c6571NMt.A00);
                }
                return Unit.INSTANCE;
            case 139:
                20X r48 = 1Rt.A02;
                C5341Mml c5341Mml2 = (C5341Mml) c6571NMt.A00;
                1Rt r49 = r48.A00(c5341Mml2.A0H != null ? 4bK.A02(((2Gk) c6571NMt.A01).A0D, r48, "header_animation_key") : null);
                C2721LhV c2721LhV = (C2721LhV) c6571NMt.A02;
                ArrayList arrayListA0z6 = 001.A0z();
                arrayListA0z6.add(new C3246Lpy(c5341Mml2, c2721LhV.A00));
                return Fv7.A0d(r49, arrayListA0z6);
            case 140:
            case 141:
                fum fumVar2 = ((C4838McU) c6571NMt.A00).A0B;
                if (fumVar2 != null) {
                    fumVar2.invoke(c6571NMt.A02, c6571NMt.A01);
                }
                return Unit.INSTANCE;
            case 142:
                Context contextA06 = Fv3.A06(c6571NMt.A01);
                C3612Lvt c3612Lvt = (C3612Lvt) c6571NMt.A02;
                Integer num5 = C3612Lvt.A09;
                return new M7T(contextA06, c6571NMt.A00, 1, c3612Lvt.A06).A00();
            case 143:
                ((2Vu) c6571NMt.A00).A02((Object) null);
                long j3 = C3391LsJ.A0I;
                return Fv3.A0K(new C6563NMl(157));
            case 144:
                ((2Vu) c6571NMt.A01).A02((Object) null);
                long j4 = C3391LsJ.A0I;
                return Fv3.A0K(new C6563NMl(158));
            case 145:
                Context contextA07 = Fv3.A06(c6571NMt.A01);
                C3459LtP c3459LtP = (C3459LtP) c6571NMt.A02;
                Set set = C3459LtP.A0D;
                return new M7T(contextA07, c6571NMt.A00, 2, c3459LtP.A09).A00();
            case 146:
                C4843Mca c4843Mca = (C4843Mca) c6571NMt.A00;
                Object obj10 = c6571NMt.A02;
                65P r50 = (65P) c6571NMt.A01;
                20X r51 = 1Rt.A02;
                ArrayList arrayListA0z7 = 001.A0z();
                MGY mgy4 = MGY.A2d;
                MGV mgv2 = MGV.A03;
                String str32 = c4843Mca.A0E;
                if (str32 == null) {
                    str32 = "";
                }
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                1QN r113 = 1QN.A07;
                1RT r114 = 1RT.A03;
                GqK gqK = GqK.A00;
                arrayListA0z7.add(new C3489Ltt(truncateAt2, null, null, r113, null, r114, mgy4, mgv2, gqK, str32, null, null, null, null, null, 1, 1, 0, false, false, false, false));
                MGV mgv3 = MGV.A02;
                String str33 = c4843Mca.A0A;
                String str34 = str33 != null ? str33 : "";
                long jA0T = 2J6.A0T();
                arrayListA0z7.add(new C3489Ltt(truncateAt2, null, ANS.A0P(r51, jA0T), r113, null, r114, mgy4, mgv3, gqK, str34, null, null, null, null, null, 2, 2, 0, false, false, false, false));
                1PS r52 = r50.BMg();
                ArrayList arrayListA0z8 = 001.A0z();
                String strA0I3 = 2ZT.A0I(r50, 2132029682);
                Integer num6 = 0Rv.A00;
                Integer num7 = 0Rv.A01;
                MGY mgy5 = MGY.A2j;
                MGY mgy6 = MGY.A3c;
                1Rt r115 = AbstractC5321MmQ.A00(jA0T);
                C6571NMt c6571NMtA02 = A02(c4843Mca, r52, obj10, 147);
                Integer numA0w = AbstractC1600L6t.A0w();
                arrayListA0z8.add(new C3485Ltp(r115, null, null, mgy5, mgy4, mgy6, null, mgv2, strA0I3, num6, num6, num7, numA0w, numA0w, c6571NMtA02, true, false));
                arrayListA0z7.add(new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                return new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
            case 147:
                Context context9 = ((1PS) c6571NMt.A00).A0B;
                C4843Mca c4843Mca2 = (C4843Mca) c6571NMt.A01;
                String str35 = c4843Mca2.A0E;
                Float f = c4843Mca2.A03;
                Float f2 = c4843Mca2.A04;
                StringBuilder sbA0w = 001.A0w("geo:0,0?q=", str35);
                sbA0w.append("@");
                sbA0w.append(f);
                String strA0J = 002.A0J(f2, ",", sbA0w);
                LruCache lruCache = 09E.A00;
                Uri uri = Uri.parse(strA0J);
                csz.A0a(uri);
                Intent intentA0F = 4HW.A0F(uri);
                intentA0F.setPackage("com.google.android.apps.maps");
                if (intentA0F.resolveActivity(context9.getPackageManager()) != null) {
                    context9.startActivity(intentA0F, null);
                }
                return Unit.INSTANCE;
            case 148:
                Dhj.A14((2np) c6571NMt.A01);
                Dhj.A14((2np) c6571NMt.A00);
                ((2np) c6571NMt.A02).A02();
                return Unit.INSTANCE;
            case 149:
                2np r53 = (2np) c6571NMt.A00;
                if (!Fv7.A1a(r53)) {
                    r53.A01();
                    C3634LwG c3634LwG = (C3634LwG) c6571NMt.A02;
                    5lx r54 = C3634LwG.A05;
                    if (c3634LwG.A01 != null) {
                        ((List) c6571NMt.A01).size();
                    }
                }
                return Unit.INSTANCE;
            case 150:
                InterfaceC7005Nba interfaceC7005Nba = (InterfaceC7005Nba) c6571NMt.A00;
                java.util.Map mapA05 = 39C.A03(MGV.A0l, ((C3378Ls6) c6571NMt.A02).A04);
                csz.A0n(interfaceC7005Nba);
                csz.A0o(mapA05);
                N7Z n7z = new N7Z();
                n7z.A01 = interfaceC7005Nba;
                n7z.A02 = mapA05;
                n7z.A00 = 1.0f;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                boolean zDwR = ((NS1) c6571NMt.A01).DwR();
                C5583MsF c5583MsF = new C5583MsF();
                c5583MsF.A00 = n7z;
                c5583MsF.A01 = zDwR;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5583MsF;
            default:
                return null;
        }
    }

    public static C6571NMt A02(Object obj, Object obj2, Object obj3, int i) {
        return new C6571NMt(i, obj, obj2, obj3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:75:0x0241  */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4, 0Up {
        ArrayList arrayListA0z;
        Context contextA02;
        Drawable drawableMutate;
        InterfaceC6740NTi interfaceC6740NTi;
        1G5 r5;
        3DF r3;
        Object objG0G;
        Object objG0G2;
        Function0 function0A02;
        3DF r6;
        C5237MkH c5237MkH;
        2Vu r2;
        Function1 function1A01;
        Function3 function3;
        Function0 c6569NMr;
        Object objInvoke;
        Function0 function0;
        C1684LAa c1684LAa;
        5yS r4;
        long j;
        boolean z;
        FragmentActivity activity;
        EnumC4231MHg enumC4231MHg;
        int i = this.$t;
        switch (i) {
            case 0:
                2Gk r7 = (2Gk) this.A02;
                Integer num = (Integer) this.A00;
                Object obj = this.A01;
                C5176MiH c5176MiH = C5176MiH.A01;
                arrayListA0z = null;
                if (num != null) {
                    boolean zA00 = MQX.A00(num);
                    Context context = r7.A0D.A0B;
                    if (zA00) {
                        csz.A0n(context);
                        contextA02 = 1k7.A02.A06(context);
                    } else {
                        contextA02 = 1k7.A02(context);
                    }
                } else {
                    if (obj != EHg.A04) {
                        return 2ZT.A0G(r7, Integer.valueOf(c5176MiH.A02(MCR.RingBold, null)));
                    }
                    contextA02 = r7.A0D.A0B;
                }
                csz.A0n(contextA02);
                int iA04 = new 1k7(contextA02, (SparseIntArray) null).A04(1js.A1e);
                Drawable drawableA0G = 2ZT.A0G(r7, Integer.valueOf(c5176MiH.A02(MCR.Orbit7MonochromeIcon, null)));
                if (drawableA0G != null && (drawableMutate = drawableA0G.mutate()) != null) {
                    AbstractC1602L6v.A1A(drawableMutate, iA04);
                    return drawableMutate;
                }
                return arrayListA0z;
            case TonePalette.NEUTRAL /* 1 */:
                ((C3132Lo8) this.A02).A0A.invoke(new HqZ(this.A00, this.A01, 0));
                return C6566NMo.A00(38);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C3204LpI c3204LpI = (C3204LpI) this.A02;
                2Vu r8 = (2Vu) this.A00;
                Function0 function1 = (Function0) this.A01;
                20X r9 = 1Rt.A02;
                ArrayList arrayListA0z2 = 001.A0z();
                emx emxVar = c3204LpI.A00;
                boolean zA1X = 4HX.A1X(r8);
                csz.A0n(emxVar);
                csz.A0f(function1);
                C2738Lhm c2738Lhm = new C2738Lhm();
                c2738Lhm.A00 = emxVar;
                c2738Lhm.A02 = zA1X;
                c2738Lhm.A01 = function1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c2738Lhm);
                if (4HX.A1X(r8)) {
                    csz.A0n(emxVar);
                    C2606Lfd c2606Lfd = new C2606Lfd();
                    c2606Lfd.A00 = emxVar;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c2606Lfd);
                }
                return Fv7.A0d(r9, arrayListA0z2);
            case 3:
                C3069Ln7 c3069Ln7 = (C3069Ln7) this.A02;
                0V3 r10 = (0V3) this.A01;
                3ET r1 = (3ET) r10.getValue();
                String str = c3069Ln7.A06;
                Object obj2 = this.A00;
                String str2 = c3069Ln7.A05;
                if (!r1.A0D(str2)) {
                    FbUserSession fbUserSession = c3069Ln7.A01;
                    GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                    csz.A0q(str, 0);
                    graphQlQueryParamSetA0Q.A06("qe_universe", str);
                    r1.A07(fbUserSession, new KGf(obj2, 4), new C5648MtI(obj2, 0), 1ck.A00(7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(LTY.class, "FBDogfoodingAssistantQuickExperimentCheckQuery", (String) null, "fbandroid", C6455NIc.A00, -1403589267, 0, 173913878L, 173913878L, false)).A03()), str2, 1Ip.A01);
                }
                return C6569NMr.A00(r10, c3069Ln7, 13);
            case 4:
                AbstractC1833LGz abstractC1833LGz = (AbstractC1833LGz) this.A02;
                1PS r11 = ((LH3) abstractC1833LGz).A02;
                C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r11);
                c1839LHrA00.A04 = (3DF) this.A00;
                c1839LHrA00.A06 = abstractC1833LGz.A0B ? abstractC1833LGz.A07 : null;
                CharSequence charSequence = abstractC1833LGz.A08;
                c1839LHrA00.A0A = (charSequence == null || charSequence.length() == 0) ? abstractC1833LGz.A09 : abstractC1833LGz.A08;
                c1839LHrA00.A0X(AbstractC1833LGz.A02(abstractC1833LGz, (C4439MPo) this.A01, r11));
                ((AbstractC1820LGm) c1839LHrA00).A02 = AbstractC1833LGz.A0C;
                c1839LHrA00.A0D = "android.widget.Button";
                c1839LHrA00.A08 = null;
                return c1839LHrA00.A0W();
            case 5:
                AbstractC1830LGw abstractC1830LGw = (AbstractC1830LGw) this.A02;
                MWK mwk = abstractC1830LGw.A01;
                String str3 = null;
                if (mwk == null || (interfaceC6740NTi = mwk.A00) == null) {
                    str3 = "null_addon";
                } else if (interfaceC6740NTi instanceof LI1) {
                    str3 = "profile_photo";
                } else if (interfaceC6740NTi instanceof C1844LHx) {
                    str3 = "icon";
                } else if (interfaceC6740NTi instanceof C1841LHt) {
                    str3 = "contained_icon";
                }
                ((1kA) this.A01).A01("list_cell_left_add_on_type", String.valueOf(str3));
                return AbstractC1830LGw.A03(abstractC1830LGw.A01, abstractC1830LGw.A04, (C4439MPo) this.A00, ((LH3) abstractC1830LGw).A02, abstractC1830LGw.A00);
            case 6:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                AbstractC1830LGw abstractC1830LGw2 = (AbstractC1830LGw) this.A02;
                C5224Mk3 c5224Mk3 = abstractC1830LGw2.A06;
                C4439MPo c4439MPo = (C4439MPo) this.A00;
                if (c5224Mk3 == null) {
                    c5224Mk3 = c4439MPo.A01;
                }
                gradientDrawableA09.setColor(c4439MPo.A01(c5224Mk3));
                1PS r12 = ((LH3) abstractC1830LGw2).A02;
                AbstractC1601L6u.A1F(gradientDrawableA09, 4MF.A01(r12), 4MH.A0Q, r12);
                r5 = (1G5) this.A01;
                r3 = (3DF) r5.element;
                r3.A1D(gradientDrawableA09);
                r5.element = r3;
                return Unit.INSTANCE;
            case 7:
                NTL ntl = ((1kA) this.A01).A00;
                Object objG0G3 = null;
                if (ntl.E2A()) {
                    objG0G = null;
                    objG0G2 = null;
                } else {
                    Object obj3 = this.A02;
                    Object obj4 = this.A00;
                    objG0G = ntl.G0G("render_body_text_addon", C6569NMr.A03(obj4, obj3, 18));
                    objG0G2 = ntl.G0G("render_headline_text_addon", C6569NMr.A03(obj4, obj3, 19));
                    objG0G3 = ntl.G0G("render_meta_text_addon", C6569NMr.A03(obj4, obj3, 20));
                }
                return new 0Li(objG0G, objG0G2, objG0G3);
            case 8:
                Function1 function2 = (Function1) this.A00;
                Object objA00 = this.A01;
                if (objA00 == null) {
                    objA00 = 4MF.A00((4sq) this.A02);
                }
                return function2.invoke(objA00);
            case 9:
                Uri uri = (Uri) this.A01;
                if (uri == null) {
                    ((2Vu) this.A00).A02((Object) null);
                    function0A02 = C6566NMo.A07(72);
                } else {
                    2Qp r0 = LHZ.A07;
                    function0A02 = C6557NMf.A02(AbstractC1603L6w.A0E(Fv7.A08((2Gk) this.A02), uri, LHZ.A08, C6610NOh.A03(this.A00, 102)), 90);
                }
                return Fv3.A0K(function0A02);
            case 10:
                ((Handler) Fv4.A0k(this.A01)).post(new N87((2np) this.A00));
                MY8 my8 = (MY8) this.A02;
                if (my8 != null) {
                    0K2 r13 = 1Nf.A00(my8.A01).A5Z("large_content_viewer_dismiss");
                    if (r13.isSampled()) {
                        MY8.A00(r13, my8);
                    }
                }
                return Unit.INSTANCE;
            case 11:
                r5 = (1G5) this.A00;
                1PS r14 = ((AbstractC1820LGm) this.A02).A05;
                csz.A0n(r14);
                r3 = (3DF) r5.element;
                csz.A0n(r3);
                C5237MkH c5237MkH2 = (C5237MkH) this.A01;
                float f = c5237MkH2.A02;
                5eT r15 = c5237MkH2.A06;
                csz.A0n(r15);
                AbstractC5181MiQ.A02(r15, r3, r14, f);
                r5.element = r3;
                return Unit.INSTANCE;
            case 12:
                AbstractC1820LGm abstractC1820LGm = (AbstractC1820LGm) this.A02;
                3DF r16 = abstractC1820LGm.A03;
                LGO lgo = abstractC1820LGm.A00;
                if (r16 == null || r16 == abstractC1820LGm.A04 || lgo == null) {
                    StateListDrawable stateListDrawableA04 = C5323MmS.A04(lgo, abstractC1820LGm.A05);
                    r6 = (3DF) ((1G5) this.A00).element;
                    r6.A1N((5nA) null);
                    1PS r17 = abstractC1820LGm.A05;
                    c5237MkH = (C5237MkH) this.A01;
                    r6.A1C(C5323MmS.A02(stateListDrawableA04, abstractC1820LGm.A00, c5237MkH, r17, abstractC1820LGm.A09));
                    r6.A1E(stateListDrawableA04);
                } else {
                    9A6 r18 = lgo.A00();
                    r18.setAlpha(0);
                    r16.A1E(r18);
                    r6 = (3DF) ((1G5) this.A00).element;
                    r6.A1N((5nA) null);
                    1PS r19 = abstractC1820LGm.A05;
                    c5237MkH = (C5237MkH) this.A01;
                    r6.A1C(C5323MmS.A03(lgo, c5237MkH, r19, r18, abstractC1820LGm.A09));
                }
                r6.A0d(AbstractC1603L6w.A02(c5237MkH != null ? c5237MkH.A03(abstractC1820LGm.A05) : null, abstractC1820LGm, c5237MkH, r6));
                return r6;
            case 13:
                Object obj5 = this.A00;
                Resources resources = (Resources) this.A02;
                Drawable.ConstantState constantState = (Drawable.ConstantState) AbstractC5011MfK.A00.A03(obj5);
                Drawable drawableNewDrawable = constantState != null ? constantState.newDrawable(resources) : null;
                ((1kA) this.A01).A01("cache_hit", String.valueOf(001.A1T(drawableNewDrawable)));
                return drawableNewDrawable;
            case 14:
                C2507LdI c2507LdI = (C2507LdI) this.A00;
                float f2 = c2507LdI.A03;
                if (f2 > 0.0f) {
                    2RU r20 = (2RU) this.A01;
                    int iA07 = AbstractC1602L6v.A07(c2507LdI.A02);
                    1Rq r21 = r20.A01;
                    r21.A0M = iA07;
                    1PW r22 = ((3DF) r20).A03;
                    r21.A05 = r22.A03(0.0f);
                    r21.A06 = r22.A03(0.0f);
                    r20.A28(f2);
                }
                float f3 = c2507LdI.A01;
                if (f3 > 0.0f) {
                    2RU r23 = (2RU) this.A01;
                    1Rq r24 = r23.A01;
                    r24.A04 = ((3DF) r23).A03.A03(f3);
                    r24.A0L = AbstractC1602L6v.A07(c2507LdI.A00);
                }
                Boolean bool = ((C1826LGs) this.A02).A05;
                if (bool != null) {
                    ((3DF) this.A01).A1z(bool.booleanValue());
                }
                return Unit.INSTANCE;
            case 15:
                float fA01 = 6jp.A01((4MF) this.A01, (MEL) this.A00);
                C1826LGs c1826LGs = (C1826LGs) this.A02;
                return Float.valueOf(AbstractC4867Mcy.A01(c1826LGs.A07, fA01, ((LH3) c1826LGs).A02.A04().getConfiguration().fontScale));
            case 16:
                return 6jp.A04(((LH3) this.A02).A02.A0B, (4MF) this.A01, (MEL) this.A00);
            case 17:
                return Float.valueOf(((4MF) this.A02).A05(6jp.A05((MEL) this.A01), (1kA) this.A00));
            case 18:
                return ((fum) this.A01).invoke(this.A00, this.A02);
            case 19:
                C5980Myh c5980Myh = (C5980Myh) this.A02;
                Context context2 = ((1PS) this.A00).A0B;
                C5217Mjv.A00.A01(context2, c5980Myh.A01, c5980Myh.A02, new N53(context2, (0YG) this.A01, c5980Myh), null, MCN.LONG_PRESS_MENU, c5980Myh.A06, c5980Myh.A05);
                return Unit.INSTANCE;
            case 20:
                if (csz.areEqual(((C5118MhI) this.A01).A00, ((C3142LoI) this.A02).A07)) {
                    r2 = (2Vu) this.A00;
                    function1A01 = C6608NOf.A01(29);
                    r2.A04(function1A01);
                }
                return Unit.INSTANCE;
            case 21:
                C2495Ld6 c2495Ld6 = (C2495Ld6) this.A01;
                if (c2495Ld6 != null) {
                    int i2 = ((1xS) this.A00).A00;
                    AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = ((C2991Llr) this.A02).A01;
                    String str4 = c2495Ld6.A0I;
                    if (str4 != null || (str4 = c2495Ld6.A0D) != null) {
                        C5313MmG c5313MmGA00 = AiBotImmersivePreviewTabViewModel.A00(aiBotImmersivePreviewTabViewModel);
                        7HZ r110 = aiBotImmersivePreviewTabViewModel.A01;
                        String str5 = c2495Ld6.A0D;
                        String str6 = c2495Ld6.A0H;
                        String str7 = aiBotImmersivePreviewTabViewModel.A07.A05;
                        boolean z2 = c2495Ld6.A0f && AiBotImmersivePreviewTabViewModel.A04(aiBotImmersivePreviewTabViewModel.A06(), aiBotImmersivePreviewTabViewModel);
                        boolean z3 = c2495Ld6.A0e;
                        boolean zA01 = c2495Ld6.A00();
                        long jA01 = C5313MmG.A01(str4);
                        long jA00 = C5313MmG.A00(str5);
                        if (str5 == null) {
                            str6 = null;
                        }
                        C5313MmG.A04(r110, c5313MmGA00, Long.valueOf(jA01), Long.valueOf(jA00), "preview_screen_shown", str6, str7, C5313MmG.A03(z2, z3, zA01), 39C.A03("agent_index", String.valueOf(i2)), 0);
                        aiBotImmersivePreviewTabViewModel.A08.add(str4);
                        if (z3) {
                            Mm9 mm9 = (Mm9) 19I.A0F(aiBotImmersivePreviewTabViewModel.A05);
                            String string = aiBotImmersivePreviewTabViewModel.A01.toString();
                            csz.A0q(string, 1);
                            AbstractC1602L6v.A0n(mm9.A02).markerStart(283785377, true);
                            AbstractC1602L6v.A0n(mm9.A02).markerAnnotate(283785377, "index", i2);
                            AbstractC1602L6v.A0n(mm9.A02).markerAnnotate(283785377, "entry_point", string);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 22:
                C2495Ld6 c2495Ld7 = (C2495Ld6) this.A01;
                if (c2495Ld7 != null) {
                    AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel2 = ((C2991Llr) this.A02).A01;
                    if (c2495Ld7.A0e) {
                        Mm9.A02((Mm9) 19I.A0F(aiBotImmersivePreviewTabViewModel2.A05), 0Rv.A0C, 283785377);
                    }
                }
                return Unit.INSTANCE;
            case 23:
                1G9.A07(new NIC(this.A00, this.A02, (5Bx) null, 12), LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.A01));
                return Unit.INSTANCE;
            case 24:
                NIB.A03(this.A01, this.A02, LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.A00), 34);
                return Unit.INSTANCE;
            case 25:
                ((Animator) this.A01).cancel();
                ((2np) this.A00).A00();
                ((LBS) this.A02).A00();
                return Unit.INSTANCE;
            case 26:
                ((Animator) this.A01).cancel();
                ((2np) this.A00).A00();
                LBU.A00(this.A02);
                return Unit.INSTANCE;
            case 27:
                C2479Lcn c2479Lcn = (C2479Lcn) this.A02;
                if (c2479Lcn != null) {
                    MRJ.A00(c2479Lcn, "GOOD_SUGGESTION", null);
                }
                4HW.A1R(this.A01);
                C5234MkE.A02.A01((Activity) this.A00);
                return Unit.INSTANCE;
            case 28:
                Context contextA06 = Fv3.A06(this.A02);
                C4681MZi c4681MZi = (C4681MZi) this.A01;
                Function0 function4 = (Function0) this.A00;
                boolean zA1S = 18m.A1S(contextA06, c4681MZi);
                csz.A0f(function4);
                return new C5306Mm3(contextA06, c4681MZi, 18m.A0b(), function4, zA1S);
            case 29:
                List list = (List) Fv4.A0k(this.A00);
                Object obj6 = this.A01;
                list.remove(obj6);
                r2 = (2Vu) this.A02;
                function1A01 = C6614NOl.A03(obj6, 56);
                r2.A04(function1A01);
                return Unit.INSTANCE;
            case 30:
                List list2 = (List) this.A02;
                2Vu r25 = (2Vu) this.A00;
                2Vu r26 = (2Vu) this.A01;
                arrayListA0z = 001.A0z();
                for (Object obj7 : list2) {
                    Set set = (Set) r25.getValue();
                    String str8 = ((Lc3) obj7).A04;
                    if (!set.contains(str8) && !AbstractC1602L6v.A1Y(r26, str8)) {
                        arrayListA0z.add(obj7);
                    }
                }
                return arrayListA0z;
            case 31:
                Lc5 lc5 = (Lc5) this.A00;
                if (lc5 != null && (function3 = ((C3583LvQ) this.A02).A0Z) != null) {
                    2Vu r27 = (2Vu) this.A01;
                    C6608NOf.A02(r27, 67);
                    function3.invoke(lc5.A00, lc5.A05, C1629L7w.A03(r27, 82));
                }
                return Unit.INSTANCE;
            case 32:
                ((5jS) this.A00).G1D(Boolean.valueOf(((51b) this.A02).E1k((Context) this.A01)));
                return Unit.INSTANCE;
            case 33:
                C3439Lt5 c3439Lt5 = (C3439Lt5) this.A02;
                arrayListA0z = null;
                if (c3439Lt5.A02 == null) {
                    Fv3.A1Y(this.A01, (Object) null);
                }
                if (this.A00 != null) {
                    Handler handlerA07 = 001.A07();
                    NAF naf = new NAF((2Vu) this.A01, c3439Lt5);
                    handlerA07.postDelayed(naf, 1500L);
                    c6569NMr = new C6569NMr(handlerA07, (Runnable) naf, 103);
                    return Fv3.A0K(c6569NMr);
                }
                return arrayListA0z;
            case 34:
                NAI nai = new NAI((2Gk) this.A02, (1Pz) this.A01);
                Handler handler = (Handler) this.A00;
                handler.post(nai);
                return Fv3.A0K(new C6569NMr(handler, (Runnable) nai, 106));
            case 35:
                C5328MmY c5328MmY = (C5328MmY) this.A02;
                AoM aoMA05 = AoL.A05(c5328MmY.A02, false);
                aoMA05.A07("8");
                C5328MmY.A05(c5328MmY, aoMA05, "deterministic_entrypoint");
                7HC r28 = (7HC) this.A00;
                csz.A0q(this.A01, 0);
                18l.A1L(7HC.A02(r28), 7HC.A07(r28).A00("dep_icon_animation_impression_count"), 7HC.A03(r28).BzP(7HC.A07(r28).A00("dep_icon_animation_impression_count"), 0));
                return Unit.INSTANCE;
            case 36:
                RrW rrW = (RrW) this.A01;
                if (rrW != null) {
                    RIP.A00((Context) this.A00, ((C2995Llv) this.A02).A01, (ViewerContext) null, rrW, (Function0) null, (Function1) null, 12);
                }
                return Unit.INSTANCE;
            case 37:
                return new 9Ua(5, A02(this.A01, this.A00, this.A02, 36));
            case 38:
                return Boolean.valueOf(((C3599Lvg) this.A02).A02.EME((View) this.A01, (7Gy) this.A00));
            case 39:
                Fv4.A1H((2Vu) this.A01, ((51b) this.A02).E1k((Context) this.A00));
                return Unit.INSTANCE;
            case 40:
                if (this.A01 == null) {
                    return null;
                }
                Context contextA07 = Fv3.A06(this.A02);
                51b r29 = (51b) 190.A03(98374);
                C6571NMt c6571NMtA02 = A02(this.A00, contextA07, r29, 39);
                YtS ytS = new YtS(001.A07(), c6571NMtA02, 4);
                KVY kvy = new KVY(c6571NMtA02, 7);
                FbSharedPreferences fbSharedPreferencesA0K = 18m.A0K();
                contextA07.getContentResolver().registerContentObserver(AbstractC5009MfI.A00, false, ytS);
                fbSharedPreferencesA0K.FSJ(kvy, r29.A00);
                c6571NMtA02.invoke();
                c6569NMr = new C6554NMc(9, contextA07, kvy, ytS, r29, fbSharedPreferencesA0K);
                return Fv3.A0K(c6569NMr);
            case 41:
                C5037Mfo c5037Mfo = (C5037Mfo) this.A01;
                c5037Mfo.A03 = C1629L7w.A03(this.A00, 166);
                int size = ((C3079LnH) this.A02).A06.size();
                if (c5037Mfo.A00 != size) {
                    c5037Mfo.A00 = size;
                    C5037Mfo.A00(c5037Mfo);
                }
                return C1629L7w.A00(c5037Mfo, 167);
            case 42:
                Function1 function5 = (Function1) this.A00;
                REL rel = (REL) this.A01;
                if (rel == null || (function0 = rel.A03) == null || (objInvoke = function0.invoke()) == null) {
                    objInvoke = this.A02;
                }
                function5.invoke(objInvoke);
                return null;
            case 43:
                return new LEG(1, this.A00, this.A01, this.A02);
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                Yoq yoq = (Yoq) this.A00;
                C3615Lvw c3615Lvw = (C3615Lvw) this.A02;
                Dhi.A1G(c3615Lvw.A0D, yoq);
                Fv4.A1G((1PX) this.A01, Dhh.A01(c3615Lvw.A0D ? 1 : 0));
                return Fv3.A0K(L75.A04(82));
            case 45:
                ((2np) this.A00).A02();
                2np r30 = (2np) this.A02;
                Iterator it = ((Iterable) Fv3.A0u(r30)).iterator();
                while (it.hasNext()) {
                    ((Handler) this.A01).removeCallbacks((Runnable) it.next());
                }
                ((Set) Fv3.A0u(r30)).clear();
                return Unit.INSTANCE;
            case 46:
                return Fv3.A0K(A02(this.A01, this.A00, this.A02, 45));
            case 47:
                ((Handler) this.A02).removeCallbacks((Runnable) this.A01);
                Animator animator = (Animator) ((1G5) this.A00).element;
                if (animator != null) {
                    animator.cancel();
                }
                return Unit.INSTANCE;
            case 48:
                if (this.A00 == EnumC4065MAk.SEND) {
                    return null;
                }
                ((2Vu) this.A01).A02(this.A02);
                return null;
            case 49:
                Handler handlerA08 = 001.A07();
                Object systemService = Fv3.A06(this.A01).getSystemService("accessibility");
                AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
                RunnableC6251N8e runnableC6251N8e = new RunnableC6251N8e((2Vu) this.A00);
                if (AbstractC1602L6v.A1Z(this.A02) && (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled())) {
                    handlerA08.postDelayed(runnableC6251N8e, 3000L);
                }
                return Fv3.A0K(new C6569NMr(handlerA08, (Runnable) runnableC6251N8e, 163));
            case 50:
                return Boolean.valueOf(((C3600Lvh) this.A02).A02.EME((View) this.A01, (7Gy) this.A00));
            case 51:
                2Vu r31 = (2Vu) this.A00;
                C3327LrH c3327LrH = (C3327LrH) this.A02;
                7OI r32 = c3327LrH.A03;
                Fv3.A1R(r31, r32 == null ? c3327LrH.A00 : ((NTF) this.A01).BNq(r32));
                return null;
            case 52:
                if (!18k.A1Y(1B2.A09(), 36310791702120117L)) {
                    return null;
                }
                C3327LrH c3327LrH2 = (C3327LrH) this.A02;
                return new M0L(c3327LrH2.A01, (2Vu) this.A00, c3327LrH2);
            case 53:
                Context contextA08 = Fv3.A06(this.A01);
                LifecycleOwner lifecycleOwner = (LifecycleOwner) 02u.A00(contextA08, LifecycleOwner.class);
                Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
                C3511LuG c3511LuG = (C3511LuG) this.A02;
                C5486Mqf c5486Mqf = new C5486Mqf(contextA08, c3511LuG.A00, (2np) this.A00, c3511LuG.A03);
                if (lifecycle != null) {
                    lifecycle.addObserver(c5486Mqf);
                }
                return C1664L9f.A00(lifecycle, c5486Mqf, 13);
            case 54:
                C4336MLh c4336MLh = (C4336MLh) this.A01;
                C4352MLz c4352MLz = (C4352MLz) this.A00;
                c4336MLh.A04 = c4352MLz;
                if (c4352MLz != null && (c1684LAa = c4352MLz.A01) != null && 1Zw.A06(1Zw.A0G(c1684LAa.A04), 0) != c1684LAa.A03) {
                    c1684LAa.A03 = 0;
                    c1684LAa.invalidateSelf();
                }
                C3043Lmh c3043Lmh = (C3043Lmh) this.A02;
                Function1 function6 = c3043Lmh.A05;
                if (function6 != null) {
                    function6.invoke(C1617L7k.A04(c4336MLh, 137));
                }
                Function1 function7 = c3043Lmh.A06;
                if (function7 != null) {
                    function7.invoke(C1617L7k.A04(c4336MLh, 138));
                }
                Function1 function8 = c3043Lmh.A04;
                if (function8 != null) {
                    function8.invoke(C1617L7k.A04(c4336MLh, 139));
                }
                Runnable runnable = c4336MLh.A05;
                if (runnable != null) {
                    c4336MLh.A03.removeCallbacks(runnable);
                }
                c4336MLh.A05 = null;
                c4336MLh.A07 = false;
                c4336MLh.A02 = SystemClock.elapsedRealtime();
                c4336MLh.A00 = 0L;
                RunnableC6262N8p runnableC6262N8p = new RunnableC6262N8p(c4336MLh);
                c4336MLh.A05 = runnableC6262N8p;
                c4336MLh.A03.post(runnableC6262N8p);
                return Unit.INSTANCE;
            case 55:
                2Vu r33 = (2Vu) this.A02;
                if (r33.getValue() != null) {
                    L82.A02(r33, 12);
                }
                ((2np) this.A01).A00();
                r2 = (2Vu) this.A00;
                function1A01 = L82.A01(13);
                r2.A04(function1A01);
                return Unit.INSTANCE;
            case 56:
                TextView textView = (TextView) this.A00;
                if (textView != null) {
                    View.OnLayoutChangeListener onLayoutChangeListener = (View.OnLayoutChangeListener) this.A02;
                    TextWatcher textWatcher = (TextWatcher) this.A01;
                    if (onLayoutChangeListener != null) {
                        textView.removeOnLayoutChangeListener(onLayoutChangeListener);
                    }
                    if (textWatcher != null) {
                        textView.removeTextChangedListener(textWatcher);
                    }
                }
                return Unit.INSTANCE;
            case 57:
                19I.A0H((19I) this.A01);
                FbUserSession fbUserSession2 = ((C3607Lvo) this.A02).A02;
                0ry r34 = (0ry) AbstractC1600L6t.A0y();
                boolean zA1Q = 18m.A1Q(fbUserSession2, r34);
                int iOrdinal = r34.ordinal();
                if (iOrdinal != zA1Q) {
                    if (iOrdinal == 0) {
                        r4 = 1B2.A06();
                        j = 72342522187492867L;
                    }
                    return Boolean.valueOf(z);
                }
                r4 = 1B2.A06();
                j = 72342728338518193L;
                if (18k.A1Y(r4, j)) {
                    z = 18m.A1a((0V3) this.A00);
                }
                return Boolean.valueOf(z);
            case 58:
                if (this.A00 != null) {
                    return C3601Lvi.A03((2Gk) this.A01, (C3601Lvi) this.A02);
                }
                return null;
            case 59:
                C5042Mft c5042Mft = (C5042Mft) this.A01;
                List list3 = (List) this.A00;
                Object obj8 = ((C2775LiN) this.A02).A01;
                csz.A0n(list3);
                C5042Mft.A00(c5042Mft);
                int iIndexOf = obj8 == null ? -1 : list3.indexOf(obj8);
                c5042Mft.A02 = iIndexOf;
                c5042Mft.A00 = iIndexOf;
                C5042Mft.A01(c5042Mft);
                return null;
            case 60:
                boolean zA1a = Fv7.A1a((2np) this.A01);
                C2519LdU c2519LdU = ((C3605Lvm) this.A02).A07;
                boolean z4 = c2519LdU.A0K;
                boolean z5 = c2519LdU.A0E;
                if (zA1a && z5 && !z4) {
                    2np r35 = (2np) this.A00;
                    AbstractC1603L6w.A1L(r35);
                    r35.A00();
                }
                return L7B.A00(65);
            case 61:
                FriendStatusViewerDelegate friendStatusViewerDelegate = (FriendStatusViewerDelegate) this.A02;
                Note note = (Note) this.A01;
                Object obj9 = this.A00;
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
                if (statusViewerBottomSheetFragment != null && (activity = statusViewerBottomSheetFragment.getActivity()) != null) {
                    Note noteA01 = Note.A01(note, (String) null, Collections.singletonList(obj9), -1, 125, 0L, false);
                    statusViewerBottomSheetFragment.A1O();
                    activity.getWindow().getDecorView().post(new RunnableC6302NAd(activity, noteA01));
                }
                return Unit.INSTANCE;
            case 62:
                FriendStatusViewerDelegate friendStatusViewerDelegate2 = (FriendStatusViewerDelegate) this.A02;
                User user = (User) this.A01;
                String str9 = user.A18;
                csz.A0a(str9);
                String strA18 = HqC.A18(user);
                M1L m1l = (M1L) ((MIS) this.A00);
                FbUserSession fbUserSession3 = friendStatusViewerDelegate2.A05;
                if (fbUserSession3 == null) {
                    AbstractC1600L6t.A1D();
                    throw 0S4.createAndThrow();
                }
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment2 = friendStatusViewerDelegate2.A0L;
                if (statusViewerBottomSheetFragment2 != null) {
                    1G9.A07(new NI0(fbUserSession3, friendStatusViewerDelegate2, m1l, str9, strA18, null), Fv4.A09(statusViewerBottomSheetFragment2));
                }
                return Unit.INSTANCE;
            case 63:
                ((fum) this.A00).invoke(this.A01, ((C5843MwR) this.A02).A0K);
                return Unit.INSTANCE;
            case 64:
                CloseFriendsConsumptionBottomSheetFragment closeFriendsConsumptionBottomSheetFragment = (CloseFriendsConsumptionBottomSheetFragment) this.A02;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                closeFriendsConsumptionBottomSheetFragment.A05 = true;
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                MIS mis = (MIS) this.A01;
                if (mis instanceof M1K) {
                    enumC4231MHg = EnumC4231MHg.CONSUMPTION_SHEET_CREATE;
                } else if (mis instanceof M1J) {
                    enumC4231MHg = EnumC4231MHg.CONSUMPTION_SHEET_MANAGE;
                } else {
                    if (!(mis instanceof M1L)) {
                        throw 18k.A1A();
                    }
                    enumC4231MHg = null;
                }
                csz.A0n(fbUserSession4);
                csz.A0q(mis, 1);
                AbstractC4931Me1.A00(enumC4231MHg, EnumC4238MHn.CF_CONSUMPTION_SHEET_CTA_TAP, fbUserSession4, mis);
                Function0 function9 = closeFriendsConsumptionBottomSheetFragment.A02;
                if (function9 != null) {
                    function9.invoke();
                }
                closeFriendsConsumptionBottomSheetFragment.A1O();
                return Unit.INSTANCE;
            case 65:
                CloseFriendsConsumptionBottomSheetFragment closeFriendsConsumptionBottomSheetFragment2 = (CloseFriendsConsumptionBottomSheetFragment) this.A02;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                if (!closeFriendsConsumptionBottomSheetFragment2.A04) {
                    closeFriendsConsumptionBottomSheetFragment2.A04 = true;
                    FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                    MIS mis2 = (MIS) this.A01;
                    csz.A0n(fbUserSession5);
                    csz.A0q(mis2, 1);
                    AbstractC4931Me1.A00(null, EnumC4238MHn.CF_CONSUMPTION_SHEET_IMPRESSION, fbUserSession5, mis2);
                }
                return Unit.INSTANCE;
            case 66:
                AbstractC1600L6t.A1W(this.A00);
                ((Future) this.A02).cancel(false);
                ((Handler) this.A01).removeCallbacksAndMessages(null);
                return Unit.INSTANCE;
            case 67:
                ((2np) this.A00).A01();
                ((2np) this.A01).A00();
                ((2np) this.A02).A00();
                return Unit.INSTANCE;
            case 68:
                C3297Lqn c3297Lqn = (C3297Lqn) this.A02;
                XWI.A01(c3297Lqn.A00, (Boolean) null, c3297Lqn.A02, -1L);
                2Vu r36 = (2Vu) this.A00;
                XWI xwi = c3297Lqn.A01;
                190.A03(115726);
                Jy2.A00(c3297Lqn.A00, new C5974Myb(r36, c3297Lqn, xwi));
                return L7B.A00(134);
            case 69:
                C3506LuA c3506LuA = (C3506LuA) this.A02;
                XWI.A01(c3506LuA.A00, (Boolean) null, c3506LuA.A02, -1L);
                2Vu r37 = (2Vu) this.A00;
                XWI xwi2 = c3506LuA.A01;
                190.A03(115726);
                Jy2.A00(c3506LuA.A00, new C5975Myc(r37, c3506LuA, xwi2));
                return L7B.A00(136);
            case 70:
                View view = (View) this.A01;
                view.setPressed(false);
                if (view.getBackground() == this.A00) {
                    view.setBackground(null);
                }
                2np r38 = (2np) this.A02;
                if (Fv3.A0u(r38) == view) {
                    r38.A03((Object) null);
                }
                return Unit.INSTANCE;
            case 71:
                AbstractC1602L6v.A1K((1PX) this.A02, this.A01);
                ((View) this.A00).setClipBounds(null);
                return Unit.INSTANCE;
            case 72:
            case 73:
                return null;
            default:
                return A01(this, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(2Vu r2, C3391LsJ c3391LsJ, int i) {
        super(0);
        this.$t = i;
        if (143 - i != 0) {
            this.A01 = r2;
            this.A02 = c3391LsJ;
            this.A00 = null;
        } else {
            this.A00 = r2;
            this.A02 = c3391LsJ;
            this.A01 = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(2Vu r2, 2Vu r3, C3176Loq c3176Loq, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 120:
                this.A02 = c3176Loq;
                this.A00 = r2;
                this.A01 = r3;
                break;
            case 121:
                this.A01 = r2;
                this.A00 = r3;
                this.A02 = c3176Loq;
                break;
            default:
                this.A00 = r2;
                this.A02 = c3176Loq;
                this.A01 = r3;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(2np r2, 2np r3, 2np r4, int i) {
        super(0);
        this.$t = i;
        if (67 - i != 0) {
            this.A01 = r2;
            this.A00 = r3;
        } else {
            this.A00 = r2;
            this.A01 = r3;
        }
        this.A02 = r4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(AbstractC1830LGw abstractC1830LGw, C4439MPo c4439MPo, 1kA r4, int i) {
        super(0);
        this.$t = i;
        if (5 - i != 0) {
            this.A01 = r4;
            this.A02 = abstractC1830LGw;
        } else {
            this.A02 = abstractC1830LGw;
            this.A01 = r4;
        }
        this.A00 = c4439MPo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(C1839LHr c1839LHr, C5237MkH c5237MkH, 1G5 r4, int i) {
        super(0);
        this.$t = i;
        if (11 - i != 0) {
            this.A02 = c1839LHr;
            this.A00 = r4;
        } else {
            this.A00 = r4;
            this.A02 = c1839LHr;
        }
        this.A01 = c5237MkH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(Uri uri, 2Gk r3, 2Vu r4, int i) {
        super(0);
        this.$t = i;
        this.A01 = uri;
        if (9 - i != 0) {
            this.A02 = r3;
            this.A00 = r4;
        } else {
            this.A00 = r4;
            this.A02 = r3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(1PS r2, C4838McU c4838McU, C5110MhA c5110MhA, int i) {
        super(0);
        this.$t = i;
        if (138 - i != 0) {
            this.A00 = c4838McU;
            this.A02 = r2;
            this.A01 = c5110MhA;
        } else {
            this.A02 = c4838McU;
            this.A01 = r2;
            this.A00 = c5110MhA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6571NMt(Paint paint, 2Gk r3, C2796Lii c2796Lii, int i) {
        super(0);
        this.$t = i;
        if (102 - i != 0) {
            this.A01 = r3;
            this.A02 = c2796Lii;
            this.A00 = paint;
        } else {
            this.A00 = r3;
            this.A02 = c2796Lii;
            this.A01 = paint;
        }
    }
}
