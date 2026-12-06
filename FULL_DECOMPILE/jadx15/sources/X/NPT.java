package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPT extends Vuw implements fum {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPT(int i) {
        super(2);
        this.$t = i;
    }

    public static C5280Ml7 A00(FbUserSession fbUserSession, ThreadKey threadKey, 9RY r6) {
        AtomicLong atomicLong = C5280Ml7.A04;
        5db r3 = r6.A01;
        MYE mye = new MYE(fbUserSession, threadKey.A13());
        NPT npt = new NPT(23);
        csz.A0o(r3);
        C5280Ml7 c5280Ml7 = new C5280Ml7();
        c5280Ml7.A02 = r6;
        c5280Ml7.A01 = r3;
        c5280Ml7.A00 = mye;
        c5280Ml7.A03 = npt;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5280Ml7;
    }

    public static NPT A01(int i) {
        return new NPT(i);
    }

    public static void A02(1RE r1, Object[] objArr, int i) {
        r1.A02(new NPT(i), objArr);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
        String str;
        ImageDecoder.Source sourceCreateSource;
        switch (this.$t) {
            case 0:
                Dhg.A1I(obj);
                return 001.A0M();
            case TonePalette.NEUTRAL /* 1 */:
                Dhg.A1I(obj);
                String str2 = (String) obj2;
                csz.A0o(str2);
                return Boolean.valueOf(C5069MgQ.A07.A09(str2));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Dhg.A1I(obj);
                String str3 = (String) obj2;
                csz.A0o(str3);
                return Boolean.valueOf(C5069MgQ.A06.A09(str3));
            case 3:
            case 38:
            case 39:
                View view = (View) obj;
                csz.A0q(view, 0);
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            case 4:
                JSONObject jSONObject = (JSONObject) obj;
                String str4 = (String) obj2;
                csz.A0n(jSONObject);
                csz.A0o(str4);
                JSONArray jSONArray = jSONObject.getJSONArray(str4);
                csz.A0a(jSONArray);
                int length = jSONArray.length();
                byte[] bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    bArr[i] = (byte) jSONArray.getInt(i);
                }
                return bArr;
            case 5:
                JSONObject jSONObject2 = (JSONObject) obj;
                String str5 = (String) obj2;
                csz.A0n(jSONObject2);
                csz.A0o(str5);
                JSONArray jSONArray2 = jSONObject2.getJSONArray(str5);
                csz.A0a(jSONArray2);
                int length2 = jSONArray2.length();
                int[] iArr = new int[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[i2] = jSONArray2.getInt(i2);
                }
                return iArr;
            case 6:
                return 0SF.A0V("preset_row_", 001.A00(obj));
            case 7:
                csz.A0n(obj);
                return AbstractC1600L6t.A0a(L75.A04(45));
            case 8:
                Runnable runnable = (Runnable) obj;
                long jA04 = 001.A04(obj2);
                csz.A0n(runnable);
                Handler handlerA07 = 001.A07();
                handlerA07.postDelayed(runnable, jA04);
                return new C6569NMr(handlerA07, runnable, 125);
            case 9:
                String str6 = (String) obj;
                int iA00 = 001.A00(obj2);
                csz.A0q(str6, 0);
                Xfe xfe = (Xfe) 19I.A0F(19H.A00(131303));
                AoM aoMA05 = AoL.A05(xfe.A01, false);
                MGM mgm = MGM.ThreadId;
                String str7 = xfe.A04.A02;
                if (str7 == null) {
                    str7 = "";
                }
                aoMA05.A04(mgm, str7);
                aoMA05.A04(MGM.CanonicalSurface, "group_chat");
                aoMA05.A08("suggested_prompt");
                Xfe.A03(xfe, aoMA05);
                aoMA05.A09("text", str6);
                aoMA05.A09("index", String.valueOf(iA00));
                aoMA05.A03();
                return Unit.INSTANCE;
            case 10:
                String str8 = (String) obj;
                int iA0C = Dhh.A0C(obj2, str8);
                Xfe xfe2 = (Xfe) 19I.A0F(19H.A00(131303));
                AoM aoMA00 = AoL.A00(xfe2.A01);
                MGM mgm2 = MGM.ThreadId;
                String str9 = xfe2.A04.A02;
                if (str9 == null) {
                    str9 = "";
                }
                aoMA00.A04(mgm2, str9);
                aoMA00.A04(MGM.CanonicalSurface, "group_chat");
                aoMA00.A08("suggested_prompt");
                Xfe.A03(xfe2, aoMA00);
                aoMA00.A09("text", str8);
                aoMA00.A09("index", String.valueOf(iA0C));
                aoMA00.A03();
                return Unit.INSTANCE;
            case 11:
                TextView textView = (TextView) obj2;
                csz.A0n(obj);
                csz.A0o(textView);
                textView.setOnEditorActionListener(new C5466MqL(textView, 1));
                return AbstractC1600L6t.A0a(C1629L7w.A03(textView, 169));
            case 12:
                View view2 = (View) obj2;
                csz.A0n(obj);
                csz.A0o(view2);
                ViewOnFocusChangeListenerC5445Mq0 viewOnFocusChangeListenerC5445Mq0 = ViewOnFocusChangeListenerC5445Mq0.A00;
                view2.setOnFocusChangeListener(viewOnFocusChangeListenerC5445Mq0);
                return C6569NMr.A01(view2, viewOnFocusChangeListenerC5445Mq0, 136);
            case 13:
                View view3 = (View) obj;
                18n.A19(view3, obj2);
                AbstractC1603L6w.A15(view3);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.85f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.85f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "scaleX", 0.85f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view3, "scaleY", 0.85f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.setDuration(100L);
                AbstractC1601L6u.A1B(animatorSet);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                animatorSet2.setDuration(150L);
                animatorSet2.setInterpolator(new OvershootInterpolator(1.5f));
                AnimatorSet animatorSetA0I = AbstractC1602L6v.A0I(animatorSet, animatorSet2);
                if (obj2 != R3u.A04) {
                    C1677L9t.A00(animatorSetA0I, obj2, 6);
                }
                0Hq.A00(animatorSetA0I);
                return Unit.INSTANCE;
            case 14:
            case 15:
                return 001.A0L();
            case 16:
                View view4 = (View) obj;
                csz.A0q(view4, 0);
                ViewParent parent = view4.getParent();
                if (parent == null) {
                    throw 001.A0P();
                }
                parent.requestDisallowInterceptTouchEvent(true);
                return false;
            case 17:
            case 18:
            case 20:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
                return Unit.INSTANCE;
            case 19:
                M2U m2u = (M2U) obj2;
                m2u.A04 = 18m.A1S(obj, m2u);
                return AbstractC1600L6t.A0a(C6559NMh.A02(m2u, 37));
            case 22:
                csz.A0n(obj);
                csz.A0o(obj2);
                return AbstractC1600L6t.A0a(L7G.A03(obj2, 48));
            case 28:
                HqD.A1O(obj, obj2);
                return Unit.INSTANCE;
            case 29:
                csz.A0n(obj);
                return AbstractC1600L6t.A0a(C6567NMp.A08(128));
            case 30:
                Dhg.A1I(obj2);
                return Unit.INSTANCE;
            case 31:
                8em r5 = (8em) obj;
                C4807Mbz c4807Mbz = (C4807Mbz) obj2;
                boolean zA1Q = 18m.A1Q(r5, c4807Mbz);
                String str10 = c4807Mbz.A05;
                Uri uriA04 = (str10 == null || str10.length() == 0) ? c4807Mbz.A00 : 09E.A04(str10);
                Context context = r5.A00.A0B;
                csz.A0q(context, 0);
                try {
                    if ("file".equals(uriA04.getScheme()) || uriA04.getScheme() == null) {
                        String path = uriA04.getPath();
                        if (path == null || (sourceCreateSource = ImageDecoder.createSource(new File(path))) == null) {
                            sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), uriA04);
                            csz.A0a(sourceCreateSource);
                        }
                    } else {
                        sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), uriA04);
                        csz.A0p(sourceCreateSource);
                    }
                    Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, new C5395Mnf());
                    if (bitmapDecodeBitmap == null) {
                        return null;
                    }
                    8f4 r0 = 8f3.A04;
                    return new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, new 8vy(bitmapDecodeBitmap), (5Tr) null, Fv6.A0X(Fv8.A0S(1Rt.A02, 50), 2J6.A06()), "MEmuPickedImagesButtonBarComponent", 0, false, zA1Q, false, false);
                } catch (ImageDecoder.DecodeException e) {
                    e = e;
                    str = "Failed to decode bitmap from URI - image data corrupted or incomplete";
                    0sS.A0J("BitmapUtil", str, e);
                    return null;
                } catch (FileNotFoundException e2) {
                    e = e2;
                    str = "Failed to load bitmap from URI - file not found";
                    0sS.A0J("BitmapUtil", str, e);
                    return null;
                } catch (Exception e3) {
                    e = e3;
                    str = "Failed to load bitmap from URI - unexpected error";
                    0sS.A0J("BitmapUtil", str, e);
                    return null;
                }
            case 32:
                csz.A0n(obj);
                csz.A0o(obj2);
                return Boolean.valueOf(002.A0r(obj, obj2));
            case 33:
                csz.A0n(obj);
                csz.A0o(obj2);
                return Boolean.valueOf(002.A0r(obj, obj2));
            case 34:
                new K1K(85X.A00()).A02(86s.A0F, 86t.A02, (java.util.Map) obj2);
                return Unit.INSTANCE;
            case 35:
                java.util.Map map = (java.util.Map) obj2;
                FbUserSession fbUserSessionA00 = 85X.A00();
                C4338MLj c4338MLjA00 = MUF.A00(fbUserSessionA00);
                if (map != null) {
                    String strA0h = 001.A0h("source", map);
                    if (strA0h != null) {
                        c4338MLjA00.A07 = strA0h;
                    }
                    String strA0h2 = 001.A0h("quota_type", map);
                    if (strA0h2 != null) {
                        c4338MLjA00.A06 = strA0h2;
                    }
                }
                new K1K(fbUserSessionA00).A01(86s.A0F, 86t.A02, map);
                return Unit.INSTANCE;
            case 36:
                Dhg.A1I(obj);
                return Unit.INSTANCE;
            case 37:
                View view5 = (View) obj;
                MotionEvent motionEvent = (MotionEvent) obj2;
                boolean zA1Q2 = 18m.A1Q(view5, motionEvent);
                int action = motionEvent.getAction();
                if (action == 0) {
                    AbstractC1602L6v.A1D(view5, zA1Q2);
                } else if (action == zA1Q2) {
                    AbstractC1602L6v.A1D(view5, false);
                } else if (action == 2) {
                    AbstractC1602L6v.A1D(view5, zA1Q2);
                } else if (action == 3) {
                    AbstractC1602L6v.A1D(view5, false);
                }
                return B5E.A02;
            case 40:
                csz.A0n(obj);
                csz.A0o(obj2);
                return AbstractC1600L6t.A0a(C6562NMk.A04(obj2, 32));
            case 41:
                csz.A0o(obj2);
                return obj2;
            case 42:
                NTA nta = (NTA) obj2;
                csz.A0n(obj);
                csz.A0o(nta);
                return nta.Fze();
            default:
                return null;
        }
    }
}
