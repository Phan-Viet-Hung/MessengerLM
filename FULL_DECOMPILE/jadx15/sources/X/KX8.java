package X;

import android.util.SparseArray;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.blocking.api.BlockedPerson;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.ui.emoji.model.BasicEmoji;
import com.facebook.ui.emoji.model.Emoji;
import com.facebook.ui.emoji.model.EmojiSet;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX8 implements Function {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KX8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:68:0x0154  */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC1167Kvm interfaceC1167Kvm;
        InterfaceC1166Kvl interfaceC1166KvlCJS;
        ImmutableList immutableListBaW;
        ArrayList arrayListA0C;
        ArrayList arrayListA1D;
        ImmutableList immutableListA00;
        boolean z;
        Integer num;
        boolean zA0D;
        switch (this.$t) {
            case 0:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult == null || (arrayListA0C = operationResult.A0C()) == null) {
                    throw 001.A0X("!");
                }
                if (arrayListA0C.size() < ((List) this.A01).size()) {
                    0sS.A0E("OpFetchThreadSummariesImpl", "Failed to fetch all requested threads");
                }
                Collection collectionValues = ((java.util.Map) this.A00).values();
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = arrayListA0C.iterator();
                while (it.hasNext()) {
                    ThreadSummary threadSummary = ((FetchThreadResult) it.next()).A05;
                    if (threadSummary != null) {
                        arrayListA0z.add(threadSummary);
                    }
                }
                arrayListA1D = QJb.A1D(arrayListA0z, collectionValues);
                return ImmutableList.copyOf(arrayListA1D);
            case TonePalette.NEUTRAL /* 1 */:
                HashMap mapA12 = 001.A12();
                DPY dpyA0V = 18l.A0V((ImmutableCollection) obj);
                while (dpyA0V.hasNext()) {
                    User userA0a = HqA.A0a(dpyA0V);
                    mapA12.put(userA0a.A0p, ((24S) ANS.A0j(this.A00)).A0C((ThreadSummary) this.A01, userA0a));
                }
                return mapA12;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                63B r29 = (63B) obj;
                K1c k1c = (K1c) this.A01;
                if (r29 != null && (interfaceC1167Kvm = (InterfaceC1167Kvm) r29.Cue()) != null && (interfaceC1166KvlCJS = interfaceC1167Kvm.CJS()) != null && (immutableListBaW = interfaceC1166KvlCJS.BaW()) != null) {
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf(immutableListBaW);
                    HashMap mapA13 = 001.A12();
                    DPY dpyA0V2 = 18l.A0V(immutableListCopyOf);
                    while (dpyA0V2.hasNext()) {
                        L33 l33 = (L33) dpyA0V2.next();
                        if (l33.BaK() != null) {
                            String strBaK = l33.BaK();
                            if (strBaK == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            mapA13.put(Emoji.A05(strBaK), l33.C28());
                        }
                    }
                    for (EmojiSet emojiSet : ((4O7) 19I.A0F(k1c.A01)).AcZ()) {
                        if (!emojiSet.A00()) {
                            for (BasicEmoji basicEmoji : emojiSet.A03.A01) {
                                List list = (List) mapA13.get(Emoji.A05(basicEmoji.A00));
                                if (0Ac.A00(list)) {
                                    if (list == null) {
                                        throw 001.A0Q("Required value was null.");
                                    }
                                    int size = list.size();
                                    for (int i = 0; i < size; i++) {
                                        String strA0y = 18k.A0y(list, i);
                                        Locale locale = Locale.ENGLISH;
                                        csz.A0b(locale);
                                        String lowerCase = strA0y.toLowerCase(locale);
                                        int iCodePointAt = lowerCase.codePointAt(0);
                                        SparseArray sparseArray = k1c.A00;
                                        java.util.Map mapSynchronizedMap = (java.util.Map) sparseArray.get(iCodePointAt);
                                        if (mapSynchronizedMap == null) {
                                            mapSynchronizedMap = Collections.synchronizedMap(18k.A13());
                                            sparseArray.put(iCodePointAt, mapSynchronizedMap);
                                            if (mapSynchronizedMap == null) {
                                                throw 001.A0Q("Required value was null.");
                                            }
                                        }
                                        Set setA18 = (Set) mapSynchronizedMap.get(lowerCase);
                                        if (setA18 == null) {
                                            setA18 = 4HW.A18();
                                            mapSynchronizedMap.put(lowerCase, setA18);
                                        }
                                        setA18.add(basicEmoji);
                                    }
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 3:
                List<ImmutableList> list2 = (List) obj;
                if (list2 != null) {
                    K3D k3d = (K3D) this.A01;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    arrayListA1D = 001.A0z();
                    for (ImmutableList immutableList : list2) {
                        if (immutableList == null) {
                            return null;
                        }
                        if (immutableList instanceof OperationResult) {
                            ArrayList<BlockedPerson> arrayListA0B = ((OperationResult) immutableList).A0B();
                            HashMap map = new HashMap(arrayListA0B.size());
                            for (BlockedPerson blockedPerson : arrayListA0B) {
                                String str = blockedPerson.fbid;
                                if (str != null) {
                                    if (!map.containsKey(str)) {
                                        map.put(str, blockedPerson);
                                    } else if (blockedPerson.blockedType != JDg.A02) {
                                        continue;
                                    } else {
                                        Object objPut = map.put(str, blockedPerson);
                                        if (objPut == null) {
                                            throw 001.A0P();
                                        }
                                        BlockedPerson blockedPerson2 = (BlockedPerson) objPut;
                                        06h.A03(001.A1W(blockedPerson2.blockedType, JDg.A03), 002.A0N("If new block type is facebook then previous must be messenger: ", blockedPerson2));
                                    }
                                }
                            }
                            ArrayList<BlockedPerson> arrayListA11 = 001.A11(map.values());
                            ct4.A27(arrayListA11);
                            ArrayList arrayListA0z2 = 001.A0z();
                            1zr r3 = (1zr) 1DJ.A06(fbUserSession, 65594);
                            Iterator it2 = arrayListA11.iterator();
                            while (it2.hasNext()) {
                                String str2 = ((BlockedPerson) it2.next()).fbid;
                                if (HqD.A0f(r3, str2) == null && str2 != null) {
                                    arrayListA0z2.add(str2);
                                }
                            }
                            K3D.A02(fbUserSession, k3d, r3, arrayListA0z2);
                            ImmutableList.Builder builderA0q = 7Br.A0q();
                            for (BlockedPerson blockedPerson3 : arrayListA11) {
                                String str3 = blockedPerson3._blockedDate;
                                Date date = null;
                                if (str3 != null) {
                                    try {
                                        date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(str3);
                                    } catch (ParseException e) {
                                        throw new AssertionError(002.A0J(e, ", ", 001.A0w("Unexpected date format ", blockedPerson3._blockedDate)));
                                    }
                                }
                                String str4 = date == null ? "" : DateFormat.getDateInstance().format(date);
                                User userA0f = HqD.A0f((1zr) 1DJ.A06(fbUserSession, 65594), blockedPerson3.fbid);
                                HashSet hashSetA13 = 001.A13();
                                String str5 = blockedPerson3.fbid;
                                String str6 = blockedPerson3.name;
                                String str7 = str6 != null ? str6 : "";
                                boolean z2 = false;
                                if (userA0f != null) {
                                    z = userA0f.A0C();
                                }
                                2nh.A06(str4, "blockedDate");
                                JDg jDg = blockedPerson3.blockedType;
                                if (jDg == null) {
                                    num = 0Rv.A00;
                                } else {
                                    int iOrdinal = jDg.ordinal();
                                    if (iOrdinal == 0) {
                                        num = 0Rv.A01;
                                    } else if (iOrdinal == 1) {
                                        num = 0Rv.A0C;
                                    } else if (iOrdinal == 2) {
                                        num = 0Rv.A0N;
                                    } else {
                                        num = 0Rv.A00;
                                    }
                                }
                                HashSet hashSetA0o = 4HX.A0o("blockedType", hashSetA13, hashSetA13);
                                String str8 = blockedPerson3.userName;
                                if (userA0f != null) {
                                    zA0D = userA0f.A0D();
                                    z2 = userA0f.A2G;
                                } else {
                                    zA0D = false;
                                }
                                builderA0q.add(new K1j(num, str4, str5, str7, (String) null, str8, hashSetA0o, z, z2, zA0D, false));
                                break;
                            }
                            immutableListA00 = 393.A00(builderA0q);
                        } else {
                            immutableListA00 = immutableList instanceof List ? (Collection) immutableList : QJa.A00;
                        }
                        arrayListA1D.addAll(immutableListA00);
                    }
                    return ImmutableList.copyOf(arrayListA1D);
                }
            default:
                return null;
        }
    }
}
