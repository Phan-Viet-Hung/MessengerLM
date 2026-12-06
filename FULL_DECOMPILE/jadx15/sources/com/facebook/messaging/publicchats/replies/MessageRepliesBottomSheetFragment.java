package com.facebook.messaging.publicchats.replies;

import X.001;
import X.002;
import X.02y;
import X.05s;
import X.072;
import X.0Rv;
import X.0SF;
import X.0YG;
import X.0sS;
import X.18j;
import X.18k;
import X.18l;
import X.18m;
import X.19H;
import X.19I;
import X.19h;
import X.1DJ;
import X.1HD;
import X.1Ip;
import X.1Jx;
import X.1PS;
import X.1Zw;
import X.1cj;
import X.1cl;
import X.1dx;
import X.1nX;
import X.1uA;
import X.24S;
import X.39B;
import X.39C;
import X.39F;
import X.4HV;
import X.4HW;
import X.4NS;
import X.5oF;
import X.5tF;
import X.7Bq;
import X.7Br;
import X.7Bt;
import X.7hc;
import X.ANQ;
import X.ANS;
import X.ANT;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.BqE;
import X.BqJ;
import X.C2179LUu;
import X.C2183LUy;
import X.C2373Law;
import X.C2489Lcx;
import X.C3177Lor;
import X.C3294Lqk;
import X.C5640MtA;
import X.C5648MtI;
import X.C6483NJi;
import X.C6485NJk;
import X.C6486NJl;
import X.C6487NJm;
import X.C6515NKp;
import X.C6516NKq;
import X.C6569NMr;
import X.C9C;
import X.Dhq;
import X.Fv3;
import X.Fv5;
import X.Gsf;
import X.HiQ;
import X.HqB;
import X.KGe;
import X.L8W;
import X.LV0;
import X.LV2;
import X.NIT;
import X.NIU;
import X.NIY;
import X.NKM;
import X.NND;
import X.NOZ;
import X.NPY;
import X.OT8;
import X.QJa;
import X.QJb;
import X.RunnableC6250N8d;
import X.T02;
import X.ViewTreeObserverOnGlobalLayoutListenerC5459MqE;
import X.cGL;
import X.csz;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MessageRepliesBottomSheetFragment extends MigBottomSheetDialogFragment {
    public static final ConcurrentHashMap A0O = 7Br.A1A();
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A09;
    public volatile PopupWindow A0L;
    public volatile String A0M;
    public volatile String A0N;
    public final AtomicReference A0H = new AtomicReference(null);
    public final Object A0G = 001.A0V();
    public List A04 = QJa.A00;
    public boolean A08 = true;
    public final AtomicReference A0K = new AtomicReference(null);
    public final BqE A0F = new BqE();
    public final 19I A0A = 19h.A00(82008);
    public final 19I A0C = 1DJ.A01(((BaseMigBottomSheetDialogFragment) this).fbUserSession, 98949);
    public final 19I A0D = 19h.A00(114934);
    public final 19I A0B = 19H.A00(196624);
    public final 19I A0E = 19H.A00(147682);
    public final T02 A0J = new T02(this, 6);
    public final ViewTreeObserver.OnGlobalLayoutListener A0I = new ViewTreeObserverOnGlobalLayoutListenerC5459MqE(this, 0);

    /* JADX WARN: Code duplicated, block: B:10:0x001c A[EDGE_INSN: B:10:0x001c->B:17:0x0039 BREAK  A[LOOP:0: B:12:0x0022->B:73:?]] */
    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    public static final C3177Lor A03(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment) {
        String str;
        List listA1O;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        synchronized (messageRepliesBottomSheetFragment.A0G) {
            AtomicReference atomicReference = messageRepliesBottomSheetFragment.A0K;
            str = (String) atomicReference.get();
            if (str == null) {
                str = null;
                break;
            }
            List list = messageRepliesBottomSheetFragment.A04;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    if (str.equals(((C2489Lcx) it.next()).A06)) {
                        1HD.A00(atomicReference, str, (Object) null);
                        break;
                    }
                }
            } else {
                str = null;
                break;
            }
            listA1O = QJb.A1O(messageRepliesBottomSheetFragment.A04);
            z = messageRepliesBottomSheetFragment.A06;
            z2 = messageRepliesBottomSheetFragment.A08;
            z3 = messageRepliesBottomSheetFragment.A05;
            csz.A0n(listA1O);
        }
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        String str2 = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession.A02;
        String str3 = messageRepliesBottomSheetFragment.A03;
        boolean z5 = true;
        boolean zA1V = 18m.A1V(str3 == null ? null : BqE.A02.get(0SF.A0o(str2, ":", str3)), true);
        if (zA1V) {
            try {
                19H.A02(114688);
                z4 = 18k.A1Y(18l.A0M(((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession), 72343849313974954L);
            } catch (Exception unused) {
            }
        }
        19H.A02(114688);
        boolean zA1Y = 18k.A1Y(18l.A0M(((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession), 72343849314106028L);
        if (!(listA1O instanceof Collection) || !listA1O.isEmpty()) {
            Iterator it2 = listA1O.iterator();
            while (true) {
                if (it2.hasNext()) {
                    C2489Lcx c2489Lcx = (C2489Lcx) it2.next();
                    if (!c2489Lcx.A0E && !c2489Lcx.A0D) {
                        if (!18k.A1Y(18l.A0M(((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession), 72343849315220152L)) {
                            break;
                        }
                        break;
                    }
                }
                z5 = false;
                break;
            }
        }
        z5 = false;
        break;
        String str4 = messageRepliesBottomSheetFragment.A0N;
        String str5 = messageRepliesBottomSheetFragment.A0M;
        L8W l8wA03 = zA1V ? L8W.A03(messageRepliesBottomSheetFragment, 20) : null;
        NIT nit = new NIT(messageRepliesBottomSheetFragment, 2);
        NKM nkm = zA1Y ? new NKM(messageRepliesBottomSheetFragment, 1) : null;
        NKM nkm2 = zA1Y ? new NKM(messageRepliesBottomSheetFragment, 2) : null;
        NKM nkm3 = new NKM(messageRepliesBottomSheetFragment, 3);
        NIY niyA13 = z5 ? AbstractC1600L6t.A13(messageRepliesBottomSheetFragment, 15) : null;
        NIU niuA14 = z ? AbstractC1600L6t.A14(messageRepliesBottomSheetFragment, 43) : null;
        NIU niuA15 = AbstractC1600L6t.A14(messageRepliesBottomSheetFragment, 44);
        csz.A0n(migColorSchemeA0H);
        C3177Lor c3177Lor = new C3177Lor();
        c3177Lor.A00 = migColorSchemeA0H;
        c3177Lor.A02 = str4;
        c3177Lor.A01 = str5;
        c3177Lor.A04 = listA1O;
        c3177Lor.A08 = l8wA03;
        c3177Lor.A09 = nit;
        c3177Lor.A0B = nkm;
        c3177Lor.A0A = nkm2;
        c3177Lor.A0C = nkm3;
        c3177Lor.A07 = niyA13;
        c3177Lor.A05 = niuA14;
        c3177Lor.A06 = niuA15;
        c3177Lor.A03 = str;
        c3177Lor.A0F = z2;
        c3177Lor.A0E = z3;
        c3177Lor.A0G = zA1V;
        c3177Lor.A0D = z4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3177Lor;
    }

    public static final void A05(View view, MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment) {
        View view2;
        View view3;
        Object parent = view.getParent();
        if (!(parent instanceof View) || (view2 = (View) parent) == null || view2.getHeight() == 0 || !messageRepliesBottomSheetFragment.A24().isLaidOut()) {
            return;
        }
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        messageRepliesBottomSheetFragment.A24().getLocationOnScreen(iArr2);
        ViewParent parent2 = messageRepliesBottomSheetFragment.A24().getParent();
        Object parent3 = parent2 != null ? parent2.getParent() : null;
        int height = ((iArr[1] + view2.getHeight()) - ((!(parent3 instanceof View) || (view3 = (View) parent3) == null) ? 0 : view3.getPaddingBottom())) - iArr2[1];
        if (height < 0) {
            height = 0;
        }
        ViewGroup.LayoutParams layoutParams = messageRepliesBottomSheetFragment.A24().getLayoutParams();
        if (layoutParams == null || layoutParams.height == height) {
            return;
        }
        layoutParams.height = height;
        messageRepliesBottomSheetFragment.A24().setLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    public static final void A06(View view, MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, String str, boolean z) {
        Object next;
        C2489Lcx c2489Lcx;
        boolean z2;
        1nX r0;
        Context context = messageRepliesBottomSheetFragment.getContext();
        if (context != null) {
            MigColorScheme migColorSchemeA0H = 18m.A0H();
            synchronized (messageRepliesBottomSheetFragment.A0G) {
                Iterator it = messageRepliesBottomSheetFragment.A04.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!csz.areEqual(((C2489Lcx) next).A06, str));
                c2489Lcx = (C2489Lcx) next;
            }
            if (c2489Lcx != null) {
                boolean zA0F = A0F(messageRepliesBottomSheetFragment);
                String str2 = c2489Lcx.A04;
                if (Fv5.A1b(((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession, str2)) {
                    z2 = str2.length() > 0;
                }
                if (z) {
                    1nX r6 = 39B.A05();
                    if (zA0F || z2) {
                        String string = context.getString(2132020501);
                        C6516NKq c6516NKq = new C6516NKq(str, messageRepliesBottomSheetFragment, 5);
                        C2373Law c2373Law = new C2373Law();
                        c2373Law.A00 = string;
                        c2373Law.A01 = c6516NKq;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r6.add(c2373Law);
                        if (!z2) {
                            String string2 = context.getString(2132020507);
                            HiQ hiQ = new HiQ(str, messageRepliesBottomSheetFragment, 5);
                            C2373Law c2373Law2 = new C2373Law();
                            c2373Law2.A00 = string2;
                            c2373Law2.A01 = hiQ;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r6.add(c2373Law2);
                        }
                    } else {
                        String string3 = context.getString(2132020507);
                        HiQ hiQ2 = new HiQ(str, messageRepliesBottomSheetFragment, 5);
                        C2373Law c2373Law3 = new C2373Law();
                        c2373Law3.A00 = string3;
                        c2373Law3.A01 = hiQ2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r6.add(c2373Law3);
                    }
                    r0 = 39B.A07(r6);
                } else {
                    r0 = QJa.A00;
                }
                List list = C3294Lqk.A03;
                NOZ noz = new NOZ(str, messageRepliesBottomSheetFragment, 6);
                csz.A0n(migColorSchemeA0H);
                C3294Lqk c3294Lqk = new C3294Lqk();
                c3294Lqk.A00 = migColorSchemeA0H;
                c3294Lqk.A02 = noz;
                c3294Lqk.A01 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoViewA00 = 1uA.A00(context, c3294Lqk);
                float fA00 = 18m.A00(context);
                PopupWindow popupWindow = new PopupWindow((View) lithoViewA00, -2, -2, true);
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                gradientDrawableA09.setCornerRadius(20.0f * fA00);
                gradientDrawableA09.setColor(migColorSchemeA0H.BZu(0Rv.A1G));
                popupWindow.setBackgroundDrawable(gradientDrawableA09);
                popupWindow.setElevation(8.0f * fA00);
                popupWindow.setOutsideTouchable(true);
                PopupWindow popupWindow2 = messageRepliesBottomSheetFragment.A0L;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
                messageRepliesBottomSheetFragment.A0L = popupWindow;
                float fA02 = AbstractC1602L6v.A02(view);
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                int i = (int) (16.0f * fA02);
                lithoViewA00.measure(View.MeasureSpec.makeMeasureSpec(rect.width() - (i * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                popupWindow.setWidth(lithoViewA00.getMeasuredWidth());
                int i2 = (int) (8.0f * fA02);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                if (iArr[1] - rect.top >= lithoViewA00.getMeasuredHeight() + i2) {
                    i2 = -(view.getHeight() + lithoViewA00.getMeasuredHeight() + i2);
                }
                int layoutDirection = view.getLayoutDirection();
                int width = iArr[0];
                if (layoutDirection == 1) {
                    width = (width + view.getWidth()) - lithoViewA00.getMeasuredWidth();
                }
                int i3 = rect.left + i;
                popupWindow.showAsDropDown(view, 1Zw.A04(width, i3, Math.max(i3, (rect.right - i) - lithoViewA00.getMeasuredWidth())) - iArr[0], i2, 3);
            }
        }
    }

    public static final void A07(0YG r3, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2) {
        18m.A1A(r3, str, str2);
        MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = new MessageRepliesBottomSheetFragment();
        Bundle bundleA06 = 001.A06();
        bundleA06.putString("thread_key", str);
        bundleA06.putString("message_id", str2);
        bundleA06.putString(18j.A00(214), str3);
        bundleA06.putString("sender_name", str4);
        bundleA06.putString("sender_avatar_url", str5);
        bundleA06.putString("preview_text", str6);
        bundleA06.putString(4HV.A00(147), str7);
        bundleA06.putInt(ANQ.A00(43), i);
        bundleA06.putInt("source", i2);
        messageRepliesBottomSheetFragment.setArguments(bundleA06);
        messageRepliesBottomSheetFragment.A1L(r3, "MessageRepliesBottomSheetFragment");
    }

    public static final void A08(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment) {
        String str = messageRepliesBottomSheetFragment.A03;
        if (str == null) {
            messageRepliesBottomSheetFragment.A1P();
            return;
        }
        synchronized (messageRepliesBottomSheetFragment.A0G) {
            if (messageRepliesBottomSheetFragment.A07) {
                return;
            }
            long j = messageRepliesBottomSheetFragment.A00 + 1;
            messageRepliesBottomSheetFragment.A00 = j;
            messageRepliesBottomSheetFragment.A07 = true;
            messageRepliesBottomSheetFragment.A08 = true;
            messageRepliesBottomSheetFragment.A05 = false;
            A09(messageRepliesBottomSheetFragment);
            BqE.A01(((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession, str, new C6515NKp(messageRepliesBottomSheetFragment, j, 2), new NPY(messageRepliesBottomSheetFragment, j));
        }
    }

    public static final void A09(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment) {
        FragmentActivity activity = messageRepliesBottomSheetFragment.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new RunnableC6250N8d(messageRepliesBottomSheetFragment));
        }
    }

    public static final void A0A(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, Long l) {
        Long lA0A;
        String str = messageRepliesBottomSheetFragment.A02;
        if (str == null) {
            if (l != null) {
                A0G(messageRepliesBottomSheetFragment, l.longValue(), false);
            }
            messageRepliesBottomSheetFragment.A1P();
        } else {
            boolean zA0F = A0F(messageRepliesBottomSheetFragment);
            String str2 = l != null ? (String) messageRepliesBottomSheetFragment.A0H.get() : null;
            BqE bqE = messageRepliesBottomSheetFragment.A0F;
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
            String str3 = messageRepliesBottomSheetFragment.A03;
            BqE.A00(fbUserSession, bqE, (Integer) null, str, (String) null, str2, C6569NMr.A03(l, messageRepliesBottomSheetFragment, 137), (Function1) null, new cGL(l, messageRepliesBottomSheetFragment, str2, 2), (str3 == null || (lA0A = 39F.A0A(str3)) == null) ? 0L : lA0A.longValue(), zA0F);
        }
    }

    public static final void A0B(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, String str, String str2) {
        String str3;
        String str4;
        String strA0N = str2;
        String str5 = messageRepliesBottomSheetFragment.A03;
        if (str5 == null || (str3 = messageRepliesBottomSheetFragment.A02) == null) {
            return;
        }
        String str6 = BqJ.A00;
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
        Long lA0A = 39F.A0A(str5);
        int length = str.length();
        csz.A0q(fbUserSession, 0);
        BqJ.A01(fbUserSession, lA0A, 39C.A03("char_count", String.valueOf(length)), 408);
        long jA00 = 19I.A00(messageRepliesBottomSheetFragment.A0B);
        if (str2 == null) {
            strA0N = 002.A0N(4HV.A00(749), UUID.randomUUID());
        }
        User userC6v = ((5oF) 19I.A0F(messageRepliesBottomSheetFragment.A0E)).C6v();
        String str7 = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession.A02;
        String strA05 = null;
        if (userC6v == null || (str4 = userC6v.A0b.displayName) == null) {
            str4 = "";
        }
        if (userC6v != null && (strA05 = userC6v.A1X) == null) {
            strA05 = userC6v.A05();
        }
        C2489Lcx c2489Lcx = new C2489Lcx(strA0N, str7, str4, strA05, str, null, QJa.A00, 4NS.A0N(), 0, 0, jA00, false, false, true, false);
        synchronized (messageRepliesBottomSheetFragment.A0G) {
            messageRepliesBottomSheetFragment.A04 = QJb.A1D(messageRepliesBottomSheetFragment.A04, Collections.singletonList(c2489Lcx));
        }
        A09(messageRepliesBottomSheetFragment);
        FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
        NND nnd = new NND(str5, strA0N, 3, messageRepliesBottomSheetFragment);
        csz.A0q(fbUserSession2, 0);
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, str3, "message_id");
        072.A00(r2, str, "text");
        072.A00(r2, str5, "thread_id");
        072.A00(r2, strA0N, "idempotence_token");
        072.A00(r2, (Object) null, "parent_reply_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r2, (Object) null, "reply_to_reply_id");
        GraphQlQueryParamSet.A00(r2, graphQlQueryParamSetA0A, "input");
        KGe.A00(new C5648MtI(nnd, 4), (5tF) 1DJ.A06(fbUserSession2, 65620), 1cj.A00(graphQlQueryParamSetA0A, new 1cl(C2179LUu.class, "CreateReplyMutation", (String) null, (String) null, "fbandroid", C6483NJi.A00, 2099508640, 0, 904997824L, 904997824L, false)), nnd, 17);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:57:0x0137  */
    /* JADX WARN: Code duplicated, block: B:60:0x013c A[Catch: all -> 0x0271, TryCatch #0 {, blocks: (B:6:0x000d, B:7:0x0013, B:9:0x001b, B:11:0x002a, B:41:0x00ee, B:42:0x00fa, B:44:0x0100, B:48:0x0112, B:55:0x012f, B:60:0x013c, B:65:0x0147, B:67:0x014f, B:69:0x015f, B:71:0x0163, B:72:0x0167, B:74:0x016c, B:79:0x0185, B:82:0x0193, B:63:0x0143, B:52:0x011d, B:54:0x0125, B:83:0x01db, B:84:0x01e0), top: B:104:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0142  */
    /* JADX WARN: Code duplicated, block: B:63:0x0143 A[Catch: all -> 0x0271, TryCatch #0 {, blocks: (B:6:0x000d, B:7:0x0013, B:9:0x001b, B:11:0x002a, B:41:0x00ee, B:42:0x00fa, B:44:0x0100, B:48:0x0112, B:55:0x012f, B:60:0x013c, B:65:0x0147, B:67:0x014f, B:69:0x015f, B:71:0x0163, B:72:0x0167, B:74:0x016c, B:79:0x0185, B:82:0x0193, B:63:0x0143, B:52:0x011d, B:54:0x0125, B:83:0x01db, B:84:0x01e0), top: B:104:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:67:0x014f A[Catch: all -> 0x0271, TryCatch #0 {, blocks: (B:6:0x000d, B:7:0x0013, B:9:0x001b, B:11:0x002a, B:41:0x00ee, B:42:0x00fa, B:44:0x0100, B:48:0x0112, B:55:0x012f, B:60:0x013c, B:65:0x0147, B:67:0x014f, B:69:0x015f, B:71:0x0163, B:72:0x0167, B:74:0x016c, B:79:0x0185, B:82:0x0193, B:63:0x0143, B:52:0x011d, B:54:0x0125, B:83:0x01db, B:84:0x01e0), top: B:104:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:68:0x015c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0163 A[Catch: all -> 0x0271, TryCatch #0 {, blocks: (B:6:0x000d, B:7:0x0013, B:9:0x001b, B:11:0x002a, B:41:0x00ee, B:42:0x00fa, B:44:0x0100, B:48:0x0112, B:55:0x012f, B:60:0x013c, B:65:0x0147, B:67:0x014f, B:69:0x015f, B:71:0x0163, B:72:0x0167, B:74:0x016c, B:79:0x0185, B:82:0x0193, B:63:0x0143, B:52:0x011d, B:54:0x0125, B:83:0x01db, B:84:0x01e0), top: B:104:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0167 A[Catch: all -> 0x0271, TryCatch #0 {, blocks: (B:6:0x000d, B:7:0x0013, B:9:0x001b, B:11:0x002a, B:41:0x00ee, B:42:0x00fa, B:44:0x0100, B:48:0x0112, B:55:0x012f, B:60:0x013c, B:65:0x0147, B:67:0x014f, B:69:0x015f, B:71:0x0163, B:72:0x0167, B:74:0x016c, B:79:0x0185, B:82:0x0193, B:63:0x0143, B:52:0x011d, B:54:0x0125, B:83:0x01db, B:84:0x01e0), top: B:104:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016c A[Catch: all -> 0x0271, TryCatch #0 {, blocks: (B:6:0x000d, B:7:0x0013, B:9:0x001b, B:11:0x002a, B:41:0x00ee, B:42:0x00fa, B:44:0x0100, B:48:0x0112, B:55:0x012f, B:60:0x013c, B:65:0x0147, B:67:0x014f, B:69:0x015f, B:71:0x0163, B:72:0x0167, B:74:0x016c, B:79:0x0185, B:82:0x0193, B:63:0x0143, B:52:0x011d, B:54:0x0125, B:83:0x01db, B:84:0x01e0), top: B:104:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:76:0x017f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0183  */
    /* JADX WARN: Code duplicated, block: B:81:0x0191  */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x017f, please report this as an issue */
    public static final void A0C(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, String str, String str2, String str3) {
        Object next;
        C2489Lcx c2489Lcx;
        boolean z;
        boolean z2;
        String str4;
        int i;
        Map mapA0M;
        int i2;
        Object objPutIfAbsent;
        int i3;
        List listA1S;
        int i4;
        boolean zEquals;
        LinkedHashMap linkedHashMapA0A;
        boolean z3;
        String str5;
        int iA00;
        String str6 = str2;
        String str7 = messageRepliesBottomSheetFragment.A02;
        if (str7 != null) {
            Object obj = messageRepliesBottomSheetFragment.A0G;
            synchronized (obj) {
                Iterator it = messageRepliesBottomSheetFragment.A04.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!csz.areEqual(((C2489Lcx) next).A06, str));
                c2489Lcx = (C2489Lcx) next;
            }
            if (c2489Lcx != null) {
                String str8 = c2489Lcx.A08;
                if (str8 == null) {
                    z = c2489Lcx.A0B;
                }
                boolean zAreEqual = csz.areEqual(str8, str6);
                String str9 = c2489Lcx.A04;
                if (Fv5.A1b(((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession, str9)) {
                    z2 = str9.length() > 0;
                }
                String str10 = str8;
                String str11 = messageRepliesBottomSheetFragment.A03;
                Long lA0A = str11 != null ? 39F.A0A(str11) : null;
                String str12 = BqJ.A00;
                FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
                if (zAreEqual) {
                    csz.A0q(fbUserSession, 0);
                    str4 = "reply_id";
                    i = 1;
                    mapA0M = ANT.A0q("reaction", str6, 02y.A00("reply_id", str), ANS.A10("is_own_reply", z2));
                    i2 = 432;
                } else if (z) {
                    if (str8 == null) {
                        str10 = "LIKE";
                    }
                    csz.A0q(fbUserSession, 0);
                    str4 = "reply_id";
                    i = 1;
                    mapA0M = 4NS.A0M(new 02y[]{02y.A00("reply_id", str), ANS.A10("is_own_reply", z2), 02y.A00("from_reaction", str10), 02y.A00("to_reaction", str6), 02y.A00("entry_point", str3)});
                    i2 = 433;
                } else {
                    csz.A0q(fbUserSession, 0);
                    str4 = "reply_id";
                    i = 1;
                    mapA0M = 4NS.A0M(new 02y[]{02y.A00("reply_id", str), ANS.A10("is_own_reply", z2), 02y.A00("reaction", str6), 02y.A00("entry_point", str3)});
                    i2 = 431;
                }
                BqJ.A01(fbUserSession, lA0A, mapA0M, i2);
                synchronized (obj) {
                    List<C2489Lcx> list = messageRepliesBottomSheetFragment.A04;
                    ArrayList arrayListA0T = Dhq.A0T(list);
                    for (C2489Lcx c2489Lcx2 : list) {
                        String str13 = c2489Lcx2.A06;
                        if (csz.areEqual(str13, str)) {
                            int i5 = -1;
                            if (zAreEqual) {
                                i3 = -1;
                                listA1S = c2489Lcx2.A09;
                            } else {
                                i3 = z ? 0 : 1;
                                listA1S = c2489Lcx2.A09;
                                if (!listA1S.contains(str6)) {
                                    i4 = 0;
                                    listA1S = QJb.A1S(QJb.A1E(str6, listA1S), 3);
                                }
                                zEquals = "LIKE".equals(str6);
                                if (zEquals) {
                                    if (!zAreEqual) {
                                        i5 = 1;
                                        if (c2489Lcx2.A0B) {
                                            i5 = 0;
                                        }
                                    }
                                } else if (!c2489Lcx2.A0B) {
                                    i5 = 0;
                                }
                                linkedHashMapA0A = 4NS.A0A(c2489Lcx2.A0A);
                                if (str8 != null) {
                                    iA00 = 001.A00(linkedHashMapA0A.getOrDefault(str8, Integer.valueOf(i))) - 1;
                                    if (iA00 <= 0) {
                                        linkedHashMapA0A.remove(str8);
                                    } else {
                                        001.A1H(str8, linkedHashMapA0A, iA00);
                                    }
                                }
                                if (!zAreEqual) {
                                    001.A1H(str6, linkedHashMapA0A, 001.A00(linkedHashMapA0A.getOrDefault(str6, Integer.valueOf(i4))) + 1);
                                }
                                if (zEquals) {
                                    z3 = zAreEqual ? false : true;
                                }
                                int i6 = c2489Lcx2.A00 + i5;
                                int i7 = c2489Lcx2.A01 + i3;
                                str5 = str6;
                                if (zAreEqual) {
                                    str5 = null;
                                }
                                String str14 = c2489Lcx2.A04;
                                String str15 = c2489Lcx2.A05;
                                String str16 = c2489Lcx2.A03;
                                boolean z4 = c2489Lcx2.A0C;
                                String str17 = c2489Lcx2.A07;
                                long j = c2489Lcx2.A02;
                                boolean z5 = c2489Lcx2.A0E;
                                boolean z6 = c2489Lcx2.A0D;
                                18m.A0r(i, str13, str14, str15);
                                csz.A0i(str17);
                                csz.A0q(listA1S, 10);
                                c2489Lcx2 = new C2489Lcx(str13, str14, str15, str16, str17, str5, listA1S, linkedHashMapA0A, i6, i7, j, z4, z3, z5, z6);
                            }
                            i4 = 0;
                            zEquals = "LIKE".equals(str6);
                            if (zEquals) {
                                if (!zAreEqual) {
                                    i5 = 1;
                                    if (c2489Lcx2.A0B) {
                                        i5 = 0;
                                    }
                                }
                            } else if (!c2489Lcx2.A0B) {
                                i5 = 0;
                            }
                            linkedHashMapA0A = 4NS.A0A(c2489Lcx2.A0A);
                            if (str8 != null) {
                                iA00 = 001.A00(linkedHashMapA0A.getOrDefault(str8, Integer.valueOf(i))) - 1;
                                if (iA00 <= 0) {
                                    linkedHashMapA0A.remove(str8);
                                } else {
                                    001.A1H(str8, linkedHashMapA0A, iA00);
                                }
                            }
                            if (!zAreEqual) {
                                001.A1H(str6, linkedHashMapA0A, 001.A00(linkedHashMapA0A.getOrDefault(str6, Integer.valueOf(i4))) + 1);
                            }
                            if (zEquals) {
                                if (zAreEqual) {
                                }
                            }
                            int i8 = c2489Lcx2.A00 + i5;
                            int i9 = c2489Lcx2.A01 + i3;
                            str5 = str6;
                            if (zAreEqual) {
                                str5 = null;
                            }
                            String str18 = c2489Lcx2.A04;
                            String str19 = c2489Lcx2.A05;
                            String str110 = c2489Lcx2.A03;
                            boolean z7 = c2489Lcx2.A0C;
                            String str111 = c2489Lcx2.A07;
                            long j2 = c2489Lcx2.A02;
                            boolean z8 = c2489Lcx2.A0E;
                            boolean z9 = c2489Lcx2.A0D;
                            18m.A0r(i, str13, str18, str19);
                            csz.A0i(str111);
                            csz.A0q(listA1S, 10);
                            c2489Lcx2 = new C2489Lcx(str13, str18, str19, str110, str111, str5, listA1S, linkedHashMapA0A, i8, i9, j2, z7, z3, z8, z9);
                        }
                        arrayListA0T.add(c2489Lcx2);
                    }
                    messageRepliesBottomSheetFragment.A04 = arrayListA0T;
                }
                A09(messageRepliesBottomSheetFragment);
                ConcurrentHashMap concurrentHashMap = A0O;
                Object objA1A = concurrentHashMap.get(str);
                if (objA1A == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (objA1A = 7Br.A1A()))) != null) {
                    objA1A = objPutIfAbsent;
                }
                AbstractMap abstractMap = (AbstractMap) objA1A;
                String str20 = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession.A02;
                if (zAreEqual) {
                    abstractMap.put(str20, "__REMOVED__");
                } else {
                    abstractMap.put(str20, str6);
                }
                FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
                NOZ noz = new NOZ(str, messageRepliesBottomSheetFragment, 5);
                csz.A0q(fbUserSession2, 0);
                csz.A0q(str, i);
                if (zAreEqual) {
                    str6 = "NONE";
                }
                072 r4 = 7Br.A0K(GraphQlCallInput.A02, str6, 7Bq.A00(557));
                072.A00(r4, str, str4);
                GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r4, str7, "message_id");
                GraphQlQueryParamSet.A00(r4, graphQlQueryParamSetA0A, "input");
                7Bt.A0W(fbUserSession2).Ank(new C5640MtA(noz, 3), new C5648MtI(noz, 7), 1cj.A00(graphQlQueryParamSetA0A, new 1cl(LV2.class, "SetReactionMutation", (String) null, (String) null, "fbandroid", C6487NJm.A00, 1592854925, 0, 1569149686L, 1569149686L, false)), 1Ip.A01);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A0D(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, String str, String str2, boolean z) {
        Object next;
        C2489Lcx c2489Lcx;
        Long lA0A;
        int i;
        String str3;
        L8W l8wA03;
        1dx r4;
        5tF r3;
        C5648MtI c5648MtI;
        int i2;
        String str4 = messageRepliesBottomSheetFragment.A02;
        if (str4 != null) {
            Object obj = messageRepliesBottomSheetFragment.A0G;
            synchronized (obj) {
                Iterator it = messageRepliesBottomSheetFragment.A04.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!csz.areEqual(((C2489Lcx) next).A06, str));
                c2489Lcx = (C2489Lcx) next;
            }
            boolean zA1b = Fv5.A1b(((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession, c2489Lcx != null ? c2489Lcx.A04 : null);
            String str5 = BqJ.A00;
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
            String str6 = messageRepliesBottomSheetFragment.A03;
            if (z) {
                lA0A = str6 != null ? 39F.A0A(str6) : null;
                i = 0;
                csz.A0q(fbUserSession, 0);
                str3 = "reply_id";
                BqJ.A01(fbUserSession, lA0A, 39C.A04("is_own_reply", String.valueOf(zA1b), 02y.A00("reply_id", str)), 413);
            } else {
                lA0A = str6 != null ? 39F.A0A(str6) : null;
                i = 0;
                csz.A0q(fbUserSession, 0);
                str3 = "reply_id";
                BqJ.A01(fbUserSession, lA0A, ANT.A0q("entry_point", str2, 02y.A00("reply_id", str), ANS.A10("is_own_reply", zA1b)), 412);
            }
            synchronized (obj) {
                List<C2489Lcx> list = messageRepliesBottomSheetFragment.A04;
                ArrayList arrayListA0T = Dhq.A0T(list);
                for (C2489Lcx c2489Lcx2 : list) {
                    String str7 = c2489Lcx2.A06;
                    if (csz.areEqual(str7, str)) {
                        boolean z2 = !z;
                        int i3 = c2489Lcx2.A00 + (z ? -1 : 1);
                        String str8 = c2489Lcx2.A04;
                        String str9 = c2489Lcx2.A05;
                        String str10 = c2489Lcx2.A03;
                        boolean z3 = c2489Lcx2.A0C;
                        String str11 = c2489Lcx2.A07;
                        long j = c2489Lcx2.A02;
                        int i4 = c2489Lcx2.A01;
                        List list2 = c2489Lcx2.A09;
                        Map map = c2489Lcx2.A0A;
                        String str12 = c2489Lcx2.A08;
                        boolean z4 = c2489Lcx2.A0E;
                        boolean z5 = c2489Lcx2.A0D;
                        18m.A1A(str7, str8, str9);
                        csz.A0i(str11);
                        csz.A0q(list2, 10);
                        csz.A0e(map);
                        c2489Lcx2 = new C2489Lcx(str7, str8, str9, str10, str11, str12, list2, map, i3, i4, j, z3, z2, z4, z5);
                    }
                    arrayListA0T.add(c2489Lcx2);
                }
                messageRepliesBottomSheetFragment.A04 = arrayListA0T;
            }
            A09(messageRepliesBottomSheetFragment);
            FbUserSession fbUserSession2 = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
            if (z) {
                l8wA03 = L8W.A03(messageRepliesBottomSheetFragment, 22);
                csz.A0q(fbUserSession2, i);
                072 r5 = 7Br.A0K(GraphQlCallInput.A02, str, str3);
                GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r5, str4, "message_id");
                GraphQlQueryParamSet.A00(r5, graphQlQueryParamSetA0A, "input");
                r4 = 1cj.A00(graphQlQueryParamSetA0A, new 1cl(LV0.class, "ReplyUnlikeMutation", (String) null, (String) null, "fbandroid", C6486NJl.A00, 306116687, i, 3872808685L, 3872808685L, i));
                r3 = 7Bt.A0W(fbUserSession2);
                c5648MtI = new C5648MtI(l8wA03, 8);
                i2 = 21;
            } else {
                l8wA03 = L8W.A03(messageRepliesBottomSheetFragment, 23);
                csz.A0q(fbUserSession2, i);
                072 r6 = 7Br.A0K(GraphQlCallInput.A02, str, str3);
                GraphQlQueryParamSet graphQlQueryParamSetA0A2 = HqB.A0A(r6, str4, "message_id");
                GraphQlQueryParamSet.A00(r6, graphQlQueryParamSetA0A2, "input");
                r4 = 1cj.A00(graphQlQueryParamSetA0A2, new 1cl(C2183LUy.class, "ReplyLikeMutation", (String) null, (String) null, "fbandroid", C6485NJk.A00, 1858373222, i, 2562829109L, 2562829109L, i));
                r3 = 7Bt.A0W(fbUserSession2);
                c5648MtI = new C5648MtI(l8wA03, 6);
                i2 = 19;
            }
            KGe.A00(c5648MtI, r3, r4, l8wA03, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public static final void A0E(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, String str, boolean z) {
        Object next;
        C2489Lcx c2489Lcx;
        boolean z2;
        synchronized (messageRepliesBottomSheetFragment.A0G) {
            Iterator it = messageRepliesBottomSheetFragment.A04.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!csz.areEqual(((C2489Lcx) next).A06, str));
            c2489Lcx = (C2489Lcx) next;
        }
        if (c2489Lcx != null) {
            String str2 = c2489Lcx.A04;
            if (Fv5.A1b(((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession, str2)) {
                z2 = str2.length() > 0;
            }
            boolean zA0p = 002.A0p(c2489Lcx.A01);
            String str3 = BqJ.A00;
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
            String str4 = messageRepliesBottomSheetFragment.A03;
            Long lA0A = str4 != null ? 39F.A0A(str4) : null;
            csz.A0q(fbUserSession, 0);
            BqJ.A00(C9C.A06, fbUserSession, lA0A, ANT.A0q("had_pile", String.valueOf(zA0p), 02y.A00("reply_id", str), ANS.A10("is_own_reply", z2)), 430, z ? 6 : 1, 16);
        }
    }

    public static final boolean A0F(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment) {
        Long lA0A;
        String str = messageRepliesBottomSheetFragment.A03;
        boolean zA0D = false;
        if (str == null || (lA0A = 39F.A0A(str)) == null) {
            return false;
        }
        try {
            zA0D = ((7hc) 19I.A0F(messageRepliesBottomSheetFragment.A0D)).A0D(((24S) 19I.A0F(messageRepliesBottomSheetFragment.A0C)).A07(ThreadKey.A09(lA0A.longValue())));
            return zA0D;
        } catch (Exception e) {
            0sS.A0H("MessageRepliesBottomSheetFragment", "isViewerChannelAdmin failed", e);
            return zA0D;
        }
    }

    public static final boolean A0G(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, long j, boolean z) {
        boolean z2;
        synchronized (messageRepliesBottomSheetFragment.A0G) {
            z2 = false;
            if (messageRepliesBottomSheetFragment.A07 && j == messageRepliesBottomSheetFragment.A00) {
                messageRepliesBottomSheetFragment.A07 = false;
                messageRepliesBottomSheetFragment.A08 = false;
                messageRepliesBottomSheetFragment.A05 = z;
                z2 = true;
            }
        }
        return z2;
    }

    public Gsf A1p() {
        OT8 ot8 = new OT8();
        ot8.A00 = 0.6666667f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ot8;
    }

    public boolean A1z() {
        return false;
    }

    public boolean A20() {
        return true;
    }

    public 1Jx A23(1PS r2) {
        return A03(this);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    public void onCreate(Bundle bundle) {
        String string;
        int i;
        Long lA0A;
        Uri uri;
        int iA02 = 05s.A02(-1897351164);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        this.A03 = bundleRequireArguments.getString("thread_key");
        this.A02 = bundleRequireArguments.getString("message_id");
        this.A0N = bundleRequireArguments.getString("preview_text");
        String str = this.A03;
        if (str == null || (lA0A = 39F.A0A(str)) == null) {
            string = bundleRequireArguments.getString("sender_avatar_url");
        } else {
            try {
                ThreadSummary threadSummaryA07 = ((24S) 19I.A0F(this.A0C)).A07(ThreadKey.A09(lA0A.longValue()));
                if (threadSummaryA07 == null || (uri = threadSummaryA07.A0R) == null || (string = uri.toString()) == null) {
                    string = bundleRequireArguments.getString("sender_avatar_url");
                }
            } catch (Exception e) {
                0sS.A0H("MessageRepliesBottomSheetFragment", "Failed to get channel image URL", e);
            }
        }
        this.A0M = string;
        AtomicReference atomicReference = this.A0H;
        atomicReference.set(bundleRequireArguments.getString(4HV.A00(147)));
        this.A0K.set(atomicReference.get());
        String str2 = BqJ.A00;
        switch (bundleRequireArguments.getInt("source", 0)) {
            case 186:
                i = 186;
                break;
            case 187:
                i = 187;
                break;
            case 188:
                i = 188;
                break;
            case 189:
            default:
                i = 16;
                break;
            case 190:
                i = 190;
                break;
            case 191:
                i = 191;
                break;
        }
        if (bundle == null) {
            FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
            String str3 = this.A03;
            Long lA0A2 = str3 != null ? 39F.A0A(str3) : null;
            boolean zA0F = A0F(this);
            String strA00 = ANQ.A00(43);
            int i2 = bundleRequireArguments.getInt(strA00, -1);
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 < 0) {
                numValueOf = null;
            }
            Object obj = atomicReference.get();
            csz.A0q(fbUserSession, 0);
            BqJ.A00(C9C.A06, fbUserSession, lA0A2, 4NS.A0M(new 02y[]{ANS.A10("is_speaker", zA0F), 02y.A00(strA00, numValueOf != null ? 4HW.A13(numValueOf) : null), 02y.A00("focus_reply", obj)}), 406, 2, i);
        }
        05s.A08(-453441188, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1694246140);
        A1s().A0l.remove(this.A0J);
        PopupWindow popupWindow = this.A0L;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.A0L = null;
        synchronized (this.A0G) {
            try {
                this.A00++;
                this.A07 = false;
            } finally {
                05s.A08(-1614279284, iA02);
            }
        }
        super/*X.551*/.onDestroyView();
        int i = -183514292;
    }

    public void onStart() {
        int iA02 = 05s.A02(422936864);
        super/*X.09m*/.onStart();
        A1s().A0G(this.A0J);
        A24().getViewTreeObserver().addOnGlobalLayoutListener(this.A0I);
        05s.A08(386607944, iA02);
    }

    public void onStop() {
        int iA02 = 05s.A02(1104541430);
        A24().getViewTreeObserver().removeOnGlobalLayoutListener(this.A0I);
        super/*X.09m*/.onStop();
        05s.A08(953773444, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        Dialog dialogA1B = A1B();
        if (dialogA1B != null && (window = dialogA1B.getWindow()) != null) {
            window.setSoftInputMode(20);
        }
        A08(this);
    }
}
