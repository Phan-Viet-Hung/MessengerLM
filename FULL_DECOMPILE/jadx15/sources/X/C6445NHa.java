package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.ui.emoji.model.BasicEmoji;
import com.facebook.ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.presets.repo.ImaginePresetsIntentsRepository;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NHa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6445NHa extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6445NHa(Object obj, String str, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A02 = obj;
        this.A03 = str;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        Object obj2;
        String str;
        int i;
        Object obj3;
        String str2;
        int i2;
        Object obj4;
        Object obj5;
        String str3;
        int i3;
        switch (this.$t) {
            case 0:
                obj3 = this.A02;
                str2 = this.A03;
                i2 = 0;
                C6445NHa c6445NHa = new C6445NHa(obj3, str2, r11, i2);
                c6445NHa.A01 = obj;
                return c6445NHa;
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A02;
                str2 = this.A03;
                i2 = 1;
                C6445NHa c6445NHa2 = new C6445NHa(obj3, str2, r11, i2);
                c6445NHa2.A01 = obj;
                return c6445NHa2;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj3 = this.A02;
                str2 = this.A03;
                i2 = 2;
                C6445NHa c6445NHa3 = new C6445NHa(obj3, str2, r11, i2);
                c6445NHa3.A01 = obj;
                return c6445NHa3;
            case 3:
                obj4 = this.A02;
                str3 = this.A03;
                obj5 = this.A01;
                i3 = 3;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            case 4:
                obj4 = this.A02;
                obj5 = this.A01;
                str3 = this.A03;
                i3 = 4;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            case 5:
                obj4 = this.A02;
                str3 = this.A03;
                obj5 = this.A01;
                i3 = 5;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            case 6:
                obj2 = this.A02;
                str = this.A03;
                i = 6;
                return new C6445NHa(obj2, str, r11, i);
            case 7:
                obj5 = this.A01;
                str3 = this.A03;
                obj4 = this.A02;
                i3 = 7;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            case 8:
                obj4 = this.A02;
                str3 = this.A03;
                obj5 = this.A01;
                i3 = 8;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            case 9:
                obj4 = this.A02;
                obj5 = this.A01;
                str3 = this.A03;
                i3 = 9;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            case 10:
                obj5 = this.A01;
                str3 = this.A03;
                obj4 = this.A02;
                i3 = 10;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            case 11:
                obj2 = this.A02;
                str = this.A03;
                i = 11;
                return new C6445NHa(obj2, str, r11, i);
            case 12:
                obj5 = this.A01;
                str3 = this.A03;
                obj4 = this.A02;
                i3 = 12;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            case 13:
                obj5 = this.A01;
                obj4 = this.A02;
                str3 = this.A03;
                i3 = 13;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
            default:
                obj4 = this.A02;
                obj5 = this.A01;
                str3 = this.A03;
                i3 = 14;
                return new C6445NHa(obj5, obj4, str3, r11, i3);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:142:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:181:0x0466  */
    /* JADX WARN: Code duplicated, block: B:260:0x0679 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:501:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:541:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:543:0x0c4e  */
    /* JADX WARN: Code duplicated, block: B:545:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:547:0x0c57  */
    /* JADX WARN: Code duplicated, block: B:550:0x0c61  */
    /* JADX WARN: Code duplicated, block: B:558:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:561:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:617:0x0dad  */
    /* JADX WARN: Code duplicated, block: B:624:0x0dcd  */
    /* JADX WARN: Code duplicated, block: B:645:0x0e3f  */
    /* JADX WARN: Code duplicated, block: B:648:0x0e49  */
    /* JADX WARN: Code duplicated, block: B:731:0x07e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x0e57 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:733:? A[LOOP:8: B:646:0x0e43->B:733:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:794:0x0c7b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:802:0x0c9e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:804:0x0c88 A[SYNTHETIC] */
    public final Object invokeSuspend(Object obj) throws Exception {
        String str;
        1HI r2;
        Object objCollect;
        LDO ldo;
        Object value;
        C5242MkQ c5242MkQ;
        List listA1L;
        ArrayList arrayListA0z;
        String str2;
        HashSet hashSetA13;
        boolean z;
        QJa qJaA0z;
        QJa qJaA0z2;
        List<e3T> listA09;
        QJZ qjzA13;
        QJa qJaA0z3;
        List<e2D> list;
        List<e2C> list2;
        QJa qJaA1O;
        List listA1O;
        QJa qJaA02;
        Iterator it;
        int length;
        int length2;
        Iterator it2;
        Integer numA0i;
        Integer numA0i2;
        int iIntValue;
        Iterator it3;
        Object objA13;
        Object objA0y;
        int i;
        String str3;
        BasicEmoji basicEmojiBaP;
        BasicEmoji basicEmoji;
        List list3;
        List list4;
        List listA08;
        String strA0H;
        Iterator it4;
        eMJ emj;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONArray jSONArrayOptJSONArray4;
        JSONArray jSONArrayOptJSONArray5;
        Object objFxk;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                5zU r3 = (5zU) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                NHX.A00(this.A02, this.A03, r3, 9);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                5zU r4 = (5zU) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                NHX.A00(this.A02, this.A03, r4, 11);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                5zU r5 = (5zU) this.A01;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                NHX.A00(this.A02, this.A03, r5, 13);
                return Unit.INSTANCE;
            case 3:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                StatusComposerViewModel statusComposerViewModel = (StatusComposerViewModel) this.A02;
                FbUserSession fbUserSession = statusComposerViewModel.A00;
                if (fbUserSession == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                int iA00 = ((3bs) 1DJ.A06(fbUserSession, 148568)).A00();
                0MK r6 = statusComposerViewModel.A0h.A00;
                if (iA00 != ((Xgc) r6.get()).A0B()) {
                    Xgc xgc = (Xgc) r6.get();
                    FbUserSession fbUserSession2 = statusComposerViewModel.A00;
                    if (fbUserSession2 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    xgc.A0E(fbUserSession2, iA00);
                }
                C4656MYe c4656MYe = (C4656MYe) 19I.A0F(statusComposerViewModel.A0l);
                19I.A0F(statusComposerViewModel.A0m);
                if (statusComposerViewModel.A00 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                0ry r7 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                csz.A0q(r7, 1);
                String strA01 = MobileConfigUnsafeContext.A01(1B2.A06(), r7 == 0ry.A05 ? 72905678286094882L : 72905472130220561L);
                csz.A0p(strA01);
                eMJ emj2 = (eMJ) c4656MYe.A02.getValue();
                if (!QJX.A19(strA01)) {
                    02y r8 = c4656MYe.A04;
                    if (r8 == null || !csz.areEqual(r8.first, strA01)) {
                        try {
                            String language = ((1DG) 19I.A0F(c4656MYe.A01)).B0k().getLanguage();
                            csz.A0a(language);
                            csz.A0f(emj2);
                            JSONObject jSONObject = new JSONObject(strA01);
                            if (jSONObject.optInt("version", -1) != 1) {
                                emj = emj2;
                            } else {
                                LinkedHashSet linkedHashSet = new LinkedHashSet(emj2.A03);
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("defaults");
                                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("blockedEmoji")) != null) {
                                    int length3 = jSONArrayOptJSONArray5.length();
                                    for (int i2 = 0; i2 < length3; i2++) {
                                        linkedHashSet.add(jSONArrayOptJSONArray5.getString(i2));
                                    }
                                }
                                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("locales");
                                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject(4HW.A15(language)) : null;
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet(emj2.A04);
                                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray4 = jSONObjectOptJSONObject3.optJSONArray("sensitive")) != null) {
                                    int length4 = jSONArrayOptJSONArray4.length();
                                    for (int i3 = 0; i3 < length4; i3++) {
                                        String string = jSONArrayOptJSONArray4.getString(i3);
                                        if (!Dhg.A1W(string)) {
                                            linkedHashSet2.add(4HW.A15(string));
                                        }
                                    }
                                }
                                ArrayList arrayListA0z2 = 001.A0z();
                                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("invites")) != null) {
                                    int length5 = jSONArrayOptJSONArray3.length();
                                    for (int i4 = 0; i4 < length5; i4++) {
                                        JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i4);
                                        String string2 = jSONObject2.getString("emoji");
                                        String string3 = jSONObject2.getString("trigger");
                                        csz.A0p(string2);
                                        if (18l.A1Z(((Set) c4656MYe.A03.getValue()).contains(Emoji.A05(string2))) && !Dhg.A1W(string3)) {
                                            18l.A1P(4HW.A15(string3), string2, arrayListA0z2);
                                        }
                                    }
                                }
                                arrayListA0z2.addAll(emj2.A01);
                                ArrayList arrayListA0z3 = 001.A0z();
                                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("priors")) != null) {
                                    int length6 = jSONArrayOptJSONArray2.length();
                                    for (int i5 = 0; i5 < length6; i5++) {
                                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i5);
                                        JSONArray jSONArray = jSONObject3.getJSONArray("emoji");
                                        1L5 r0 = 1Zw.A0H(0, jSONArray.length());
                                        ArrayList arrayListA02 = 39B.A02(r0);
                                        Iterator it5 = r0.iterator();
                                        while (it5.hasNext()) {
                                            arrayListA02.add(jSONArray.getString(18k.A06(it5)));
                                        }
                                        ArrayList arrayListA0z4 = 001.A0z();
                                        for (Object obj2 : arrayListA02) {
                                            String str4 = (String) obj2;
                                            csz.A0q(str4, 0);
                                            if (((Set) c4656MYe.A03.getValue()).contains(Emoji.A05(str4))) {
                                                arrayListA0z4.add(obj2);
                                            }
                                        }
                                        String string4 = jSONObject3.getString("trigger");
                                        if (!arrayListA0z4.isEmpty() && !Dhg.A1W(string4)) {
                                            arrayListA0z3.add(new eKs(4HW.A15(string4), arrayListA0z4, false));
                                        }
                                    }
                                }
                                arrayListA0z3.addAll(emj2.A02);
                                ArrayList arrayListA0z5 = 001.A0z();
                                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("entities")) != null) {
                                    int length7 = jSONArrayOptJSONArray.length();
                                    for (int i6 = 0; i6 < length7; i6++) {
                                        JSONObject jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i6);
                                        String string5 = jSONObject4.getString("emoji");
                                        String string6 = jSONObject4.getString("phrase");
                                        csz.A0p(string5);
                                        if (18l.A1Z(((Set) c4656MYe.A03.getValue()).contains(Emoji.A05(string5))) && !Dhg.A1W(string6)) {
                                            18l.A1P(4HW.A15(string6), string5, arrayListA0z5);
                                        }
                                    }
                                }
                                arrayListA0z5.addAll(emj2.A00);
                                List listA1V = QJb.A1V(arrayListA0z5, new NCH(new NCK(10), 2));
                                Set set = emj2.A05;
                                csz.A0n(listA1V);
                                csz.A0i(linkedHashSet);
                                emj = new eMJ();
                                emj.A00 = listA1V;
                                emj.A04 = linkedHashSet2;
                                emj.A05 = set;
                                emj.A02 = arrayListA0z3;
                                emj.A01 = arrayListA0z2;
                                emj.A03 = linkedHashSet;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            c4656MYe.A04 = 02y.A00(strA01, emj);
                        } catch (Exception e) {
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            0sS.A0I("StatusEmojiConfigProvider", "Failed to parse emoji suggestion config; using baked-in defaults", e);
                        }
                    } else {
                        emj = (eMJ) r8.second;
                    }
                    emj2 = emj;
                }
                try {
                    FbUserSession fbUserSession3 = statusComposerViewModel.A00;
                    if (fbUserSession3 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    ImmutableList immutableList = ((Auz) 1DJ.A06(fbUserSession3, 99415)).A00().A00;
                    hashSetA13 = 001.A13();
                    Iterator it6 = immutableList.iterator();
                    while (it6.hasNext()) {
                        hashSetA13.add(((Emoji) it6.next()).A00);
                    }
                    MKG mkg = eZ8.A10;
                    L95 l95 = new L95(12, emj2, this.A01, statusComposerViewModel);
                    csz.A0q(emj2, 0);
                    String str5 = this.A03;
                    csz.A0q(str5, 0);
                    enB enb = eZ8.A01;
                    Set set2 = emj2.A04;
                    if (QJX.A19(str5)) {
                        z = false;
                    } else {
                        String strA03 = enB.A03(str5);
                        QJa qJaA10 = strA03.length() == 0 ? QJa.A00 : ANR.A10(strA03, " ");
                        Set set3 = eZ8.A0P;
                        if (set2 == set3) {
                            List list5 = eZ8.A0E;
                            list4 = eZ8.A0H;
                            list3 = list5;
                        } else {
                            C4320MKr c4320MKr = eZ8.A0z;
                            if (c4320MKr == null || c4320MKr.A02 != set2) {
                                LinkedHashSet linkedHashSet3 = new LinkedHashSet(set3);
                                linkedHashSet3.addAll(set2);
                                ArrayList arrayListA0z6 = 001.A0z();
                                for (Object obj3 : linkedHashSet3) {
                                    String str6 = (String) obj3;
                                    csz.A0p(str6);
                                    if (enB.A0K(str6, new faY(enb, 47))) {
                                        arrayListA0z6.add(obj3);
                                    }
                                }
                                ArrayList arrayListA03 = 39B.A02(arrayListA0z6);
                                Iterator it7 = arrayListA0z6.iterator();
                                while (it7.hasNext()) {
                                    arrayListA03.add(enB.A02(enb, 001.A0n(it7)));
                                }
                                ArrayList arrayListA0z7 = 001.A0z();
                                for (Object obj4 : linkedHashSet3) {
                                    String str7 = (String) obj4;
                                    csz.A0p(str7);
                                    if (!enB.A0K(str7, new faY(enb, 47))) {
                                        arrayListA0z7.add(obj4);
                                    }
                                }
                                ArrayList arrayListA04 = 39B.A02(arrayListA0z7);
                                Iterator it8 = arrayListA0z7.iterator();
                                while (it8.hasNext()) {
                                    String strA0n = 001.A0n(it8);
                                    csz.A0p(strA0n);
                                    arrayListA04.add(39F.A0D(enB.A03(strA0n), " ", 0));
                                }
                                C4320MKr c4320MKr2 = new C4320MKr();
                                c4320MKr2.A02 = set2;
                                c4320MKr2.A00 = arrayListA03;
                                c4320MKr2.A01 = arrayListA04;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                eZ8.A0z = c4320MKr2;
                                list4 = arrayListA04;
                                list3 = arrayListA03;
                            } else {
                                List list6 = c4320MKr.A00;
                                list4 = c4320MKr.A01;
                                list3 = list6;
                            }
                        }
                        02y r1 = 02y.A00(list3, list4);
                        List list7 = (List) r1.first;
                        List list8 = (List) r1.second;
                        if ((list8 instanceof Collection) && list8.isEmpty()) {
                            if (!list7.isEmpty()) {
                                listA08 = enB.A08(qJaA10);
                                strA0H = 3C9.A0H(strA03, " ", "");
                                if (list7 instanceof Collection) {
                                    it4 = list7.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (enB.A0E((e62) it4.next(), strA0H, qJaA10, listA08, QJZ.A00)) {
                                                z = true;
                                            }
                                        }
                                    }
                                } else {
                                    it4 = list7.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (enB.A0E((e62) it4.next(), strA0H, qJaA10, listA08, QJZ.A00)) {
                                                z = true;
                                            }
                                        }
                                    }
                                }
                            }
                            z = false;
                        } else {
                            Iterator it9 = list8.iterator();
                            while (true) {
                                if (!it9.hasNext()) {
                                    if (!list7.isEmpty() && enB.A0K(strA03, new faY(enb, 44))) {
                                        listA08 = enB.A08(qJaA10);
                                        strA0H = 3C9.A0H(strA03, " ", "");
                                        if ((list7 instanceof Collection) || !list7.isEmpty()) {
                                            it4 = list7.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    if (enB.A0E((e62) it4.next(), strA0H, qJaA10, listA08, QJZ.A00)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    z = false;
                                } else if (enB.A0L(qJaA10, (List) it9.next())) {
                                }
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        qJaA0z = QJa.A00;
                    } else {
                        qJaA0z = 001.A0z();
                        LinkedHashSet linkedHashSetA18 = 4HW.A18();
                        LinkedHashSet linkedHashSetA19 = 4HW.A18();
                        List list9 = emj2.A00;
                        if (QJX.A19(str5)) {
                            qJaA0z2 = QJa.A00;
                        } else {
                            String strA04 = enB.A03(str5);
                            QJa qJaA11 = strA04.length() == 0 ? QJa.A00 : ANR.A10(strA04, " ");
                            qJaA0z2 = 001.A0z();
                            if (list9 == 3fT.A00) {
                                listA09 = eZ8.A04;
                            } else {
                                MKG mkg2 = eZ8.A10;
                                if (mkg2 == null || mkg2.A00 != list9) {
                                    listA09 = enB.A09(list9);
                                    MKG mkg3 = new MKG();
                                    mkg3.A00 = list9;
                                    mkg3.A01 = listA09;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    eZ8.A10 = mkg3;
                                } else {
                                    listA09 = mkg2.A01;
                                }
                            }
                            for (e3T e3t : listA09) {
                                if (enB.A0L(qJaA11, e3t.A02)) {
                                    18l.A1P(e3t.A01, e3t.A00, qJaA0z2);
                                }
                            }
                        }
                        Iterator it10 = qJaA0z2.iterator();
                        while (true) {
                            if (it10.hasNext()) {
                                02y r9 = 18k.A1B(it10);
                                String str8 = (String) r9.first;
                                Object obj5 = r9.second;
                                Iterator it11 = QJX.A18(str8, new char[]{' '}).iterator();
                                while (it11.hasNext()) {
                                    ANR.A1T(linkedHashSetA19, it11);
                                }
                                if (!linkedHashSetA18.add(obj5) || AbstractC1600L6t.A0A(obj5, qJaA0z) != 3) {
                                }
                            } else {
                                List<eKs> list10 = emj2.A02;
                                if (QJX.A19(str5)) {
                                    qJaA0z3 = QJa.A00;
                                } else {
                                    eLw elw = new eLw(str5);
                                    if (hashSetA13.isEmpty()) {
                                        qjzA13 = QJZ.A00;
                                    } else {
                                        qjzA13 = 001.A13();
                                        Iterator it12 = hashSetA13.iterator();
                                        while (it12.hasNext()) {
                                            qjzA13.add(enB.A05(001.A0n(it12)));
                                        }
                                    }
                                    qJaA0z3 = 001.A0z();
                                    if (list10 == eZ8.A07) {
                                        list = eZ8.A08;
                                    } else {
                                        MKF mkf = eZ8.A0y;
                                        if (mkf == null || mkf.A01 != list10) {
                                            ArrayList arrayListA05 = 39B.A02(list10);
                                            for (eKs eks : list10) {
                                                18l.A1P(eks, enB.A03(eks.A00), arrayListA05);
                                            }
                                            ArrayList arrayListA0z8 = 001.A0z();
                                            for (Object obj6 : arrayListA05) {
                                                if (((CharSequence) ((02y) obj6).second).length() > 0) {
                                                    arrayListA0z8.add(obj6);
                                                }
                                            }
                                            List listA00 = NCK.A00(arrayListA0z8, 11);
                                            ArrayList arrayListA06 = 39B.A02(listA00);
                                            Iterator it13 = listA00.iterator();
                                            while (it13.hasNext()) {
                                                02y r10 = 18k.A1B(it13);
                                                arrayListA06.add(enB.A01((eKs) r10.first, enb, (String) r10.second));
                                            }
                                            MKF mkf2 = new MKF();
                                            mkf2.A01 = list10;
                                            mkf2.A00 = arrayListA06;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            eZ8.A0y = mkf2;
                                            list = arrayListA06;
                                        } else {
                                            list = mkf.A00;
                                        }
                                    }
                                    for (e2D e2d : list) {
                                        if (enB.A0D(elw, e2d.A00)) {
                                            boolean zIsEmpty = qjzA13.isEmpty();
                                            List listA1V2 = e2d.A01;
                                            if (!zIsEmpty) {
                                                listA1V2 = QJb.A1V(listA1V2, new NCH(qjzA13, 3));
                                            }
                                            qJaA0z3.add(listA1V2);
                                        }
                                    }
                                }
                                Iterator it14 = qJaA0z3.iterator();
                                while (true) {
                                    if (it14.hasNext()) {
                                        Object objA0y2 = QJb.A0y((List) it14.next());
                                        if (objA0y2 == null || !linkedHashSetA18.add(objA0y2) || AbstractC1600L6t.A0A(objA0y2, qJaA0z) != 3) {
                                        }
                                    } else {
                                        List list11 = emj2.A01;
                                        if (QJX.A19(str5)) {
                                            qJaA1O = QJa.A00;
                                        } else {
                                            eLw elw2 = new eLw(str5);
                                            LinkedHashSet linkedHashSetA110 = 4HW.A18();
                                            if (list11 == eZ8.A05) {
                                                list2 = eZ8.A06;
                                            } else {
                                                MKE mke = eZ8.A0x;
                                                if (mke == null || mke.A01 != list11) {
                                                    ArrayList arrayListA07 = 39B.A02(list11);
                                                    Iterator it15 = list11.iterator();
                                                    while (it15.hasNext()) {
                                                        02y r12 = 18k.A1B(it15);
                                                        arrayListA07.add(new 0Li(enB.A03((String) r12.first), r12.second, r12));
                                                    }
                                                    ArrayList arrayListA0z9 = 001.A0z();
                                                    for (Object obj7 : arrayListA07) {
                                                        if (((CharSequence) ((0Li) obj7).first).length() > 0) {
                                                            arrayListA0z9.add(obj7);
                                                        }
                                                    }
                                                    List<0Li> listA1V3 = QJb.A1V(arrayListA0z9, new cuB(25));
                                                    ArrayList arrayListA08 = 39B.A02(listA1V3);
                                                    for (0Li r11 : listA1V3) {
                                                        arrayListA08.add(enB.A00(enb, (String) r11.first, (String) r11.second, eZ8.A0J.contains(r11.third)));
                                                    }
                                                    MKE mke2 = new MKE();
                                                    mke2.A01 = list11;
                                                    mke2.A00 = arrayListA08;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    eZ8.A0x = mke2;
                                                    list2 = arrayListA08;
                                                } else {
                                                    list2 = mke.A00;
                                                }
                                            }
                                            for (e2C e2c : list2) {
                                                if (enB.A0D(elw2, e2c.A00)) {
                                                    linkedHashSetA110.add(e2c.A01);
                                                }
                                            }
                                            qJaA1O = QJb.A1O(linkedHashSetA110);
                                        }
                                        Iterator it16 = qJaA1O.iterator();
                                        while (true) {
                                            if (it16.hasNext()) {
                                                Object next = it16.next();
                                                if (!linkedHashSetA18.add(next) || AbstractC1600L6t.A0A(next, qJaA0z) != 3) {
                                                }
                                            } else {
                                                0V3 r16 = 0Uz.A00(0Rv.A0C, new C6508NKh(str5, 5));
                                                if (QJX.A19(str5)) {
                                                    listA1O = QJa.A00;
                                                } else {
                                                    String strNormalize = Normalizer.normalize(str5, Normalizer.Form.NFC);
                                                    csz.A0a(strNormalize);
                                                    ArrayList arrayListA09 = enB.A06(strNormalize.replace((char) 8217, '\''));
                                                    ArrayList arrayListA010 = 39B.A02(arrayListA09);
                                                    Iterator it17 = arrayListA09.iterator();
                                                    while (true) {
                                                        if (it17.hasNext()) {
                                                            String strA15 = 4HW.A15(001.A0n(it17));
                                                            StringBuilder sbA0q = 001.A0q();
                                                            int length8 = strA15.length();
                                                            for (int i7 = 0; i7 < length8; i7++) {
                                                                AbstractC1603L6w.A1S(strA15, sbA0q, i7);
                                                            }
                                                            arrayListA010.add(sbA0q.toString());
                                                        } else {
                                                            ArrayList arrayListA0z10 = 001.A0z();
                                                            Iterator it18 = arrayListA010.iterator();
                                                            while (it18.hasNext()) {
                                                                7Bu.A1A(arrayListA0z10, it18);
                                                            }
                                                            if (arrayListA0z10.size() >= 2) {
                                                                LinkedHashSet linkedHashSetA111 = 4HW.A18();
                                                                for (int iMin = Math.min(3, arrayListA0z10.size()); 1 < iMin; iMin--) {
                                                                    int iA0C = AbstractC1600L6t.A0C(arrayListA0z10, iMin);
                                                                    if (iA0C >= 0) {
                                                                        while (true) {
                                                                            linkedHashSetA111.add(39B.A01(" ", arrayListA0z10.subList(i, i + iMin)));
                                                                            i = i != iA0C ? i + 1 : 0;
                                                                        }
                                                                    }
                                                                }
                                                                listA1O = QJb.A1O(linkedHashSetA111);
                                                            } else {
                                                                listA1O = QJa.A00;
                                                            }
                                                        }
                                                    }
                                                }
                                                Iterator it19 = listA1O.iterator();
                                                while (true) {
                                                    if (it19.hasNext()) {
                                                        String strA0n2 = 001.A0n(it19);
                                                        if (!emj2.A05.contains(strA0n2)) {
                                                            Iterator it20 = QJX.A18(strA0n2, new char[]{' '}).iterator();
                                                            while (true) {
                                                                if (!it20.hasNext()) {
                                                                    continue;
                                                                } else if (!linkedHashSetA19.contains(it20.next())) {
                                                                    Object objA0y3 = QJb.A0y((List) l95.invoke(strA0n2, Boolean.valueOf(enb.A0N(strA0n2))));
                                                                    if (objA0y3 != null) {
                                                                        for (Object obj8 : QJX.A18(strA0n2, new char[]{' '})) {
                                                                            linkedHashSetA19.add(obj8);
                                                                            Collection collection = (Collection) ((java.util.Map) r16.getValue()).get(obj8);
                                                                            if (collection != null) {
                                                                                linkedHashSetA19.addAll(collection);
                                                                            }
                                                                        }
                                                                        if (!linkedHashSetA18.add(objA0y3) || AbstractC1600L6t.A0A(objA0y3, qJaA0z) != 3) {
                                                                        }
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        Set set4 = emj2.A05;
                                                        if (QJX.A19(str5)) {
                                                            qJaA02 = QJa.A00;
                                                        } else {
                                                            String strNormalize2 = Normalizer.normalize(str5, Normalizer.Form.NFC);
                                                            ArrayList arrayListA0z11 = 001.A0z();
                                                            LinkedHashSet linkedHashSetA112 = 4HW.A18();
                                                            csz.A0p(strNormalize2);
                                                            ArrayList arrayListA011 = enB.A06(strNormalize2.replace((char) 8217, '\''));
                                                            ArrayList arrayListA0z12 = 001.A0z();
                                                            Iterator it21 = arrayListA011.iterator();
                                                            while (it21.hasNext()) {
                                                                QJc.A1p(enB.A07(4HW.A15(001.A0n(it21))), arrayListA0z12);
                                                            }
                                                            Iterator it22 = arrayListA0z12.iterator();
                                                            while (it22.hasNext()) {
                                                                String strA0n3 = 001.A0n(it22);
                                                                StringBuilder sbA0q2 = 001.A0q();
                                                                int length9 = strA0n3.length();
                                                                for (int i8 = 0; i8 < length9; i8++) {
                                                                    AbstractC1603L6w.A1S(strA0n3, sbA0q2, i8);
                                                                }
                                                                String string7 = sbA0q2.toString();
                                                                int length10 = string7.length();
                                                                if (length10 != 0 && !set4.contains(string7)) {
                                                                    if (length10 > 0) {
                                                                        int i9 = 0;
                                                                        while (true) {
                                                                            char cCharAt = string7.charAt(i9);
                                                                            if (cCharAt < 128 && Character.isLetterOrDigit(cCharAt)) {
                                                                                i9++;
                                                                                if (i9 >= length10) {
                                                                                    if (length10 < 3) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (linkedHashSetA112.add(string7)) {
                                                                        arrayListA0z11.add(string7);
                                                                    }
                                                                    ArrayList arrayListA0z13 = 001.A0z();
                                                                    if (enB.A0K(string7, new faY(enb, 37))) {
                                                                        Iterator it23 = eZ8.A0D.iterator();
                                                                        while (it23.hasNext()) {
                                                                            String strA0n4 = 001.A0n(it23);
                                                                            int length11 = strA0n4.length();
                                                                            if (length10 > length11 + 1 && string7.endsWith(strA0n4)) {
                                                                                arrayListA0z13.add(2aC.A06(string7, length11));
                                                                            }
                                                                        }
                                                                    }
                                                                    if (enB.A0K(string7, new faY(enb, 38))) {
                                                                        String strA05 = enB.A04(string7);
                                                                        if (!string7.equals(strA05)) {
                                                                            arrayListA0z13.add(strA05);
                                                                        }
                                                                        Iterator it24 = eZ8.A02.iterator();
                                                                        while (it24.hasNext()) {
                                                                            String strA0n5 = 001.A0n(it24);
                                                                            int length12 = strA05.length();
                                                                            int length13 = strA0n5.length();
                                                                            if (length12 > length13 + 2 && strA05.startsWith(strA0n5)) {
                                                                                strA05 = strA05.substring(length13);
                                                                                it = eZ8.A03.iterator();
                                                                                while (it.hasNext()) {
                                                                                    String strA0n6 = 001.A0n(it);
                                                                                    length = strA05.length();
                                                                                    length2 = strA0n6.length();
                                                                                    if (length <= length2 + 2 && strA05.endsWith(strA0n6)) {
                                                                                        strA05 = 2aC.A06(strA05, length2);
                                                                                        if (strA05.length() > 0 && !strA05.equals(string7)) {
                                                                                            arrayListA0z13.add(strA05);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (strA05.length() > 0) {
                                                                                    arrayListA0z13.add(strA05);
                                                                                }
                                                                            }
                                                                        }
                                                                        it = eZ8.A03.iterator();
                                                                        while (it.hasNext()) {
                                                                            String strA0n7 = 001.A0n(it);
                                                                            length = strA05.length();
                                                                            length2 = strA0n7.length();
                                                                            if (length <= length2 + 2) {
                                                                            }
                                                                        }
                                                                        if (strA05.length() > 0) {
                                                                            arrayListA0z13.add(strA05);
                                                                        }
                                                                    }
                                                                    for (Object obj9 : QJb.A1K(arrayListA0z13)) {
                                                                        if (!set4.contains(obj9) && linkedHashSetA112.add(obj9)) {
                                                                            arrayListA0z11.add(obj9);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            List listA1V4 = QJb.A1V(QJb.A1a(arrayListA0z11), new Kd8(10, new NCK(12)));
                                                            qJaA02 = 39B.A02(listA1V4);
                                                            Iterator it25 = listA1V4.iterator();
                                                            while (it25.hasNext()) {
                                                                qJaA02.add(((1xS) it25.next()).A01);
                                                            }
                                                        }
                                                        Iterator it26 = qJaA02.iterator();
                                                        while (it26.hasNext()) {
                                                            String strA0n8 = 001.A0n(it26);
                                                            if (!linkedHashSetA19.contains(strA0n8) && (objA0y = QJb.A0y((List) l95.invoke(strA0n8, Boolean.valueOf(enb.A0N(strA0n8))))) != null && linkedHashSetA18.add(objA0y) && AbstractC1600L6t.A0A(objA0y, qJaA0z) == 3) {
                                                                if (qJaA0z.size() < 3) {
                                                                    it2 = qJaA0z3.iterator();
                                                                    if (it2.hasNext()) {
                                                                        numA0i = 7Bs.A0i((List) it2.next());
                                                                        while (it2.hasNext()) {
                                                                            numA0i2 = 7Bs.A0i((List) it2.next());
                                                                            if (numA0i.compareTo(numA0i2) < 0) {
                                                                                numA0i = numA0i2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        numA0i = null;
                                                                    }
                                                                    if (numA0i != null) {
                                                                        iIntValue = numA0i.intValue();
                                                                        for (int i10 = 1; i10 < iIntValue; i10++) {
                                                                            it3 = qJaA0z3.iterator();
                                                                            while (true) {
                                                                                if (it3.hasNext()) {
                                                                                    objA13 = QJb.A13((List) it3.next(), i10);
                                                                                    if (objA13 != null || !linkedHashSetA18.add(objA13) || AbstractC1600L6t.A0A(objA13, qJaA0z) != 3) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (qJaA0z.size() < 3) {
                                                            it2 = qJaA0z3.iterator();
                                                            if (it2.hasNext()) {
                                                                numA0i = null;
                                                            } else {
                                                                numA0i = 7Bs.A0i((List) it2.next());
                                                                while (it2.hasNext()) {
                                                                    numA0i2 = 7Bs.A0i((List) it2.next());
                                                                    if (numA0i.compareTo(numA0i2) < 0) {
                                                                        numA0i = numA0i2;
                                                                    }
                                                                }
                                                            }
                                                            if (numA0i != null) {
                                                                iIntValue = numA0i.intValue();
                                                                while (i10 < iIntValue) {
                                                                    it3 = qJaA0z3.iterator();
                                                                    while (true) {
                                                                        if (it3.hasNext()) {
                                                                            objA13 = QJb.A13((List) it3.next(), i10);
                                                                            if (objA13 != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    4O7 r13 = Fv7.A0y();
                    LinkedHashSet linkedHashSetA113 = 4HW.A18();
                    Iterator it27 = qJaA0z.iterator();
                    while (it27.hasNext()) {
                        String strA0n9 = 001.A0n(it27);
                        if (iA00 == 0 || (basicEmojiBaP = r13.BaP(strA0n9)) == null || (basicEmoji = (Emoji) QJb.A0y(r13.ACO(Collections.singletonList(basicEmojiBaP), iA00))) == null || (str3 = basicEmoji.A00) == null) {
                            str3 = strA0n9;
                        }
                        linkedHashSetA113.add(str3);
                    }
                    return QJb.A1O(linkedHashSetA113);
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Throwable unused) {
                    hashSetA13 = QJZ.A00;
                }
                break;
                break;
            case 4:
                1HI r14 = 1HI.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    04M.A01(objA01);
                    Object obj10 = this.A02;
                    2kK r15 = (L7U) this.A01;
                    csz.A0n(r15);
                    String strA0w = 18k.A0w(09E.A04(r15.A00.A02));
                    String str9 = this.A03;
                    this.A00 = 1;
                    3CK r17 = 1GE.A00;
                    objA01 = 1G9.A00(this, 7Mr.A01, new C6441NGm(obj10, str9, strA0w, null, 0));
                    if (objA01 == r14) {
                        return r14;
                    }
                } else {
                    if (i11 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                File file = (File) objA01;
                C4324MKv c4324MKv = (C4324MKv) this.A02;
                if (file != null) {
                    String str10 = this.A03;
                    byte[] bArr = new byte[1024];
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        for (int i12 = fileInputStream.read(bArr); i12 != -1; i12 = fileInputStream.read(bArr)) {
                            messageDigest.update(bArr, 0, i12);
                        }
                        fileInputStream.close();
                        byte[] bArrDigest = messageDigest.digest();
                        csz.A0a(bArrDigest);
                        String strA0B = 18r.A0B(L82.A01(41), bArrDigest);
                        switch (str10) {
                            case "Meta_AI_PF1":
                                str2 = "06293e75c27b09c921d23ac3f6c413c3654fb3915dec9683b91360bb46b28410";
                                break;
                            case "Meta_AI_PF2":
                                str2 = "fa5c09887f7476a84cb31fcb157fa94593d70bc97d11e45dbd292587d45d6d15";
                                break;
                            case "Meta_AI_PF3":
                                str2 = "c80424f0bb94475d6ddef0deac0dfb354ed28355bf312699d6d32dfc073bf265";
                                break;
                            case "Meta_AI_PF4":
                                str2 = "c92578e7018d66de985526ac05629ebe957e7cff6add3af5ef3dc4dab4f380d1";
                                break;
                            case "Meta_AI_PF5":
                                str2 = "95a0f59acb3565f5cff1cab395d3844b9508ef09e40f32c968b60065b961eb19";
                                break;
                            case "Meta_AI_S03":
                                str2 = "c2e9b6b0ebb292d8bebe4a4b6aa2106b1e628271732da9b9cf6e1e0d8d201470";
                                break;
                            case "Meta_AI_S08":
                                str2 = "8104f0138ce11c9a20656e0a9ddadddc72b14fc072ff2c006dce744b85844f8e";
                                break;
                            case "Meta_AI_S09":
                                str2 = "cf6cd89375fceb877bab2270327ab7ccf78951dccf4eb0bf246ff12c9b41bd4e";
                                break;
                            case "Meta_AI_S10":
                                str2 = "7b377d85b7e3233099011a4fe06b4a070e47411a8fd761857797fb20dd45d2db";
                                break;
                            case "Meta_AI_S11":
                                str2 = "d8c91d6722a248a637a908bc49b67ba51b7310742510a6f011d64a775edc2ca3";
                                break;
                            default:
                                str2 = null;
                                break;
                        }
                        if (csz.areEqual(strA0B, str2)) {
                            try {
                                MediaPlayer mediaPlayer = c4324MKv.A01;
                                if (mediaPlayer.isPlaying()) {
                                    mediaPlayer.stop();
                                    mediaPlayer.reset();
                                }
                                mediaPlayer.setDataSource(file.getCanonicalPath());
                                mediaPlayer.prepare();
                                mediaPlayer.setOnCompletionListener(new C5399Mnj(c4324MKv, 4));
                                mediaPlayer.setOnErrorListener(new C5402Mnm(c4324MKv, 4));
                                mediaPlayer.start();
                            } catch (Exception unused2) {
                                c4324MKv.A02.A00();
                                c4324MKv.A01.reset();
                            }
                        } else {
                            c4324MKv.A02.A00();
                        }
                        break;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ct0.A00(fileInputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    c4324MKv.A02.A00();
                }
                return Unit.INSTANCE;
            case 5:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                C5166Mi5 c5166Mi5 = ((MetaAiRsysSdkRealTimeSession) this.A02).A0C;
                String str11 = this.A03;
                Object obj11 = this.A01;
                csz.A0n(str11);
                NOZ noz = new NOZ(str11, obj11, 17);
                Db7 db7 = c5166Mi5.A0D;
                if (db7 != null) {
                    noz.invoke(db7);
                } else {
                    C5024MfZ.A00(4de.A00, c5166Mi5, noz, "SendInput called before call object is available. Caching the action to execute later");
                }
                return Unit.INSTANCE;
            case 6:
                r2 = 1HI.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 == 1) {
                        04M.A01(objA01);
                    } else {
                        04M.A01(objA01);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A02;
                MediaPlayer mediaPlayerA0D = AbstractC1601L6u.A0D(immersiveVideoPlayerView);
                String str12 = this.A03;
                mediaPlayerA0D.setDataSource(str12);
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(str12, 001.A12());
                3CK r18 = 1GE.A00;
                4Di r19 = 1vc.A00;
                NIA niaA01 = NIA.A01(mediaMetadataRetriever, immersiveVideoPlayerView, null, 21);
                this.A01 = null;
                this.A00 = 1;
                if (1G9.A00(this, r19, niaA01) == r2) {
                    return r2;
                }
                ImmersiveMediaPrefetcher immersiveMediaPrefetcher = ImmersiveMediaPrefetcher.A00;
                Context contextA08 = 18l.A08((View) this.A02);
                String str13 = this.A03;
                this.A01 = null;
                this.A00 = 2;
                objCollect = ImmersiveMediaPrefetcher.A02(contextA08, MB1.VIDEO, immersiveMediaPrefetcher, str13, this);
                if (objCollect == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 7:
                1HI r20 = 1HI.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    04M.A01(objA01);
                    1ww r21 = (1ww) this.A01;
                    String str14 = this.A03;
                    this.A00 = 1;
                    if (r21.AmE(str14, this) == r20) {
                        return r20;
                    }
                } else {
                    if (i14 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                LDY ldy = (LDY) this.A02;
                long j = LDY.A0w;
                ldy.A0W = null;
                return Unit.INSTANCE;
            case 8:
                r2 = 1HI.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                LDY ldy2 = (LDY) this.A02;
                long j2 = LDY.A0w;
                Fuj fuj = ldy2.A0a;
                String str15 = this.A03;
                List list12 = (List) this.A01;
                csz.A0n(str15);
                N1H n1h = new N1H();
                n1h.A00 = str15;
                n1h.A01 = list12;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = 1;
                objCollect = fuj.emit(n1h, this);
                if (objCollect == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 9:
                r2 = 1HI.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) this.A02;
                canvasCreationViewModel.A0E.invoke(Collections.singletonList(this.A01));
                ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel.A04;
                String str16 = ((C4840McX) this.A01).A04;
                String str17 = this.A03;
                this.A00 = 1;
                objCollect = imagineCanvasDataRepository.A04.A02(str16, str17, this);
                if (objCollect == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 10:
                1HI r22 = 1HI.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    04M.A01(objA01);
                    Context context = (Context) this.A01;
                    String str18 = this.A03;
                    long jA07 = 1KD.A01.A07();
                    this.A00 = 1;
                    objA01 = AbstractC5322MmR.A05(context, str18, this, jA07);
                    if (objA01 == r22) {
                        return r22;
                    }
                } else {
                    if (i17 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                Bitmap bitmap = (Bitmap) objA01;
                if (bitmap != null) {
                    C1744LCw.A01(bitmap, (C1744LCw) this.A02);
                }
                return Unit.INSTANCE;
            case 11:
                1HI r23 = 1HI.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    04M.A01(objA01);
                    ldo = (LDO) this.A02;
                    ImaginePresetsIntentsRepository imaginePresetsIntentsRepository = ldo.A01;
                    String str19 = this.A03;
                    this.A01 = ldo;
                    this.A00 = 1;
                    String str20 = ImaginePresetsIntentsRepository.A02;
                    objA01 = imaginePresetsIntentsRepository.A01(str19, this, false);
                    if (objA01 == r23) {
                        return r23;
                    }
                } else {
                    if (i18 != 1) {
                        throw 18k.A0i();
                    }
                    ldo = (LDO) this.A01;
                    04M.A01(objA01);
                }
                NRU nru = (NRU) objA01;
                if (nru instanceof N4F) {
                    MOF mof = ((N4F) nru).A00;
                    ldo.A04 = mof.A00;
                    ldo.A0D = mof.A02;
                    Yoq yoq = ldo.A09;
                    do {
                        value = yoq.getValue();
                        c5242MkQ = (C5242MkQ) value;
                        Yod yod = c5242MkQ.A02;
                        listA1L = yod != null ? QJb.A1L(yod) : QJa.A00;
                        LinkedHashSet linkedHashSetA114 = 4HW.A18();
                        Iterator it28 = listA1L.iterator();
                        while (it28.hasNext()) {
                            linkedHashSetA114.add(((C4430MPf) it28.next()).A02);
                        }
                        List list13 = mof.A01;
                        arrayListA0z = 001.A0z();
                        for (Object obj12 : list13) {
                            if (linkedHashSetA114.add(((C4430MPf) obj12).A02)) {
                                arrayListA0z.add(obj12);
                            }
                        }
                    } while (!C5242MkQ.A01(c5242MkQ, value, c5242MkQ.A00, EyS.A02(QJb.A1D(arrayListA0z, listA1L)), yoq));
                } else if (!(nru instanceof N4E)) {
                    throw 18k.A1A();
                }
                return Unit.INSTANCE;
            case 12:
                r2 = 1HI.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                ImagineEditCanvasRepository imagineEditCanvasRepository = (ImagineEditCanvasRepository) this.A01;
                String str21 = this.A03;
                C5330Mma c5330Mma = (C5330Mma) this.A02;
                C6353NCc c6353NCcA01 = imagineEditCanvasRepository.A01(c5330Mma.A04.A01, str21, C5330Mma.A00(c5330Mma), c5330Mma.A07 == MC5.WARDROBE ? "fb_intent_hub_wardrobe" : null, c5330Mma.A0B);
                C6357NCg c6357NCg = new C6357NCg(c5330Mma, 5);
                this.A00 = 1;
                objCollect = c6353NCcA01.collect(c6357NCg, this);
                if (objCollect == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 13:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                MOJ moj = (MOJ) this.A01;
                if (moj != null && (str = moj.A02) != null) {
                    2aC.A07(str, 100);
                }
                MOJ moj2 = (MOJ) this.A01;
                Object obj13 = this.A02;
                if (moj2 != null) {
                    C1743LCt.A04((C1743LCt) obj13, moj2.A02, moj2.A01, moj2.A00);
                } else {
                    ViewModel viewModel = (ViewModel) obj13;
                    NHX.A00(viewModel, this.A03, ViewModelKt.getViewModelScope(viewModel), 27);
                }
                return Unit.INSTANCE;
            default:
                1HI r24 = 1HI.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    04M.A01(objA01);
                    AGd aGd = (AGd) this.A02;
                    9rw r25 = (9rw) this.A01;
                    this.A00 = 1;
                    objFxk = aGd.Fxk(r25, this);
                    if (objFxk == r24) {
                        return r24;
                    }
                } else {
                    if (i20 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    objFxk = ((04J) objA01).value;
                }
                String str22 = this.A03;
                Throwable thA00 = 04J.A00(objFxk);
                if (thA00 != null) {
                    7Br.A1W("Error storing consent for entry point: ", str22, thA00, "MetaAIConsentImpressionRecorder");
                } else if (!001.A1V(objFxk)) {
                    0SF.A1X("Failed to store consent for entry point: ", str22, "MetaAIConsentImpressionRecorder");
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6445NHa(Object obj, Object obj2, String str, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A02 = obj2;
    }
}
