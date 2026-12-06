package X;

import com.facebook.odin.model.FeatureData;
import com.facebook.odin.model.OdinContext;
import com.facebook.odin.model.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: X.Mvp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5805Mvp implements Sc2 {
    public MMU A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final double A00(List list) throws 0S4 {
        if (list.isEmpty()) {
            return 0.0d;
        }
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (001.A1V(18k.A1B(it).second) && (i = i + 1) < 0) {
                    3Bc.A0K();
                    throw 0S4.createAndThrow();
                }
            }
        }
        return ((double) i) / ((double) list.size());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:126:0x035b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0150 A[Catch: Exception -> 0x0412, EDGE_INSN: B:47:0x0150->B:48:0x0152 BREAK  A[LOOP:4: B:36:0x0117->B:189:?], TryCatch #0 {Exception -> 0x0412, blocks: (B:2:0x0000, B:3:0x0011, B:5:0x0020, B:7:0x0028, B:8:0x0034, B:10:0x003a, B:12:0x0042, B:14:0x0049, B:17:0x0050, B:20:0x005b, B:18:0x0055, B:21:0x005f, B:22:0x009f, B:24:0x00a5, B:26:0x00b9, B:27:0x00bd, B:28:0x00da, B:30:0x00e0, B:32:0x00f4, B:33:0x00f8, B:35:0x0113, B:36:0x0117, B:38:0x011d, B:40:0x012b, B:42:0x0139, B:43:0x013d, B:45:0x0143, B:48:0x0152, B:49:0x016c, B:51:0x0172, B:53:0x0180, B:55:0x0186, B:56:0x018b, B:57:0x01a1, B:59:0x01a7, B:61:0x01b6, B:68:0x01d8, B:69:0x01ed, B:71:0x01f3, B:73:0x0202, B:79:0x021f, B:78:0x020f, B:67:0x01c8, B:65:0x01bd, B:46:0x014b, B:47:0x0150, B:157:0x040a, B:158:0x040d, B:159:0x0411, B:80:0x022a, B:84:0x0237, B:92:0x0261, B:93:0x028c, B:95:0x0292, B:97:0x02a1, B:99:0x02a5, B:113:0x02dc, B:122:0x0336, B:124:0x034b, B:127:0x035d, B:128:0x036d, B:130:0x0373, B:132:0x037b, B:140:0x03ae, B:135:0x039c, B:137:0x03a1, B:139:0x03a7, B:141:0x03b6, B:142:0x03ba, B:144:0x03c0, B:146:0x03c8, B:156:0x0406, B:150:0x03cf, B:151:0x03d7, B:153:0x03dd, B:154:0x03fe, B:116:0x02ff, B:118:0x030d, B:120:0x032b, B:121:0x0330, B:119:0x0321, B:87:0x024f, B:89:0x0254, B:91:0x025a, B:103:0x02ba, B:104:0x02be, B:106:0x02c4, B:108:0x02ce), top: B:163:0x0000 }] */
    public AUr AoG(OdinContext odinContext) throws 0S4 {
        double size;
        Object objPrevious;
        double d;
        double dA04;
        double d2;
        double size2;
        QJa qJaA1O;
        int size3;
        Object objPrevious2;
        Object objPrevious3;
        Boolean boolValueOf;
        try {
            MMU mmu = this.A00;
            ArrayList arrayListA0m = Dhh.A0m(mmu, 0);
            Iterator it = C6014MzO.A02.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        break;
                    }
                    R5Q r5q = (R5Q) next;
                    List<QlD> list = mmu.A01;
                    ArrayList arrayListA0z = 001.A0z();
                    for (QlD qlD : list) {
                        if (r5q != null) {
                            int i3 = qlD.A01;
                            int i4 = r5q.bit;
                            if ((i3 & i4) != 0) {
                                boolValueOf = Boolean.valueOf((i4 & qlD.A00) != 0);
                                18l.A1P(qlD, boolValueOf, arrayListA0z);
                            }
                        } else {
                            boolValueOf = qlD.A00();
                            if (boolValueOf != null) {
                                18l.A1P(qlD, boolValueOf, arrayListA0z);
                            }
                        }
                    }
                    int i5 = (i * 100) + 7310000;
                    18l.A1P(String.valueOf(i5 + 1), Double.valueOf(A00(QJb.A1X(arrayListA0z, 5))), arrayListA0m);
                    18l.A1P(String.valueOf(i5 + 2), Double.valueOf(A00(QJb.A1X(arrayListA0z, 20))), arrayListA0m);
                    String strValueOf = String.valueOf(i5 + 3);
                    ArrayList arrayListA0z2 = 001.A0z();
                    for (Object obj : arrayListA0z) {
                        if (((QlD) ((02y) obj).first).A04 >= mmu.A00 - 86400000) {
                            arrayListA0z2.add(obj);
                        }
                    }
                    18l.A1P(strValueOf, Double.valueOf(A00(arrayListA0z2)), arrayListA0m);
                    String strValueOf2 = String.valueOf((i * 100) + 7310000 + 4);
                    ArrayList arrayListA0z3 = 001.A0z();
                    for (Object obj2 : arrayListA0z) {
                        if (((QlD) ((02y) obj2).first).A04 >= mmu.A00 - 604800000) {
                            arrayListA0z3.add(obj2);
                        }
                    }
                    18l.A1P(strValueOf2, Double.valueOf(A00(arrayListA0z3)), arrayListA0m);
                    String strValueOf3 = String.valueOf((i * 100) + 7310000 + 5);
                    if (arrayListA0z.isEmpty()) {
                        qJaA1O = QJa.A00;
                        break;
                    }
                    ListIterator listIteratorA0x = 18l.A0x(arrayListA0z);
                    while (true) {
                        if (!listIteratorA0x.hasPrevious()) {
                            qJaA1O = QJb.A1O(arrayListA0z);
                            break;
                        }
                        if (!001.A1V(((02y) listIteratorA0x.previous()).second)) {
                            listIteratorA0x.next();
                            int size4 = arrayListA0z.size() - listIteratorA0x.nextIndex();
                            if (size4 == 0) {
                                qJaA1O = QJa.A00;
                                break;
                            }
                            qJaA1O = 001.A10(size4);
                            while (listIteratorA0x.hasNext()) {
                                qJaA1O.add(listIteratorA0x.next());
                            }
                            break;
                        }
                    }
                    18l.A1P(strValueOf3, Double.valueOf(qJaA1O.size()), arrayListA0m);
                    String strValueOf4 = String.valueOf((i * 100) + 7310000 + 6);
                    ListIterator listIteratorA0x2 = 18l.A0x(arrayListA0z);
                    while (true) {
                        if (listIteratorA0x2.hasPrevious()) {
                            if (001.A1V(((02y) listIteratorA0x2.previous()).second)) {
                                int iNextIndex = listIteratorA0x2.nextIndex();
                                if (iNextIndex >= 0) {
                                    size3 = 18k.A0C(arrayListA0z) - iNextIndex;
                                    break;
                                }
                            }
                        }
                        size3 = arrayListA0z.size();
                        break;
                    }
                    18l.A1P(strValueOf4, Double.valueOf(size3), arrayListA0m);
                    String strValueOf5 = String.valueOf((i * 100) + 7310000 + 7);
                    ListIterator listIteratorA0x3 = 18l.A0x(arrayListA0z);
                    do {
                        if (!listIteratorA0x3.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIteratorA0x3.previous();
                    } while (!001.A1V(((02y) objPrevious2).second));
                    02y r2 = (02y) objPrevious2;
                    18l.A1P(strValueOf5, Double.valueOf(r2 == null ? 43200.0d : (mmu.A00 - ((QlD) r2.first).A04) / 60000.0d), arrayListA0m);
                    String strValueOf6 = String.valueOf((i * 100) + 7310000 + 8);
                    ListIterator listIteratorA0x4 = 18l.A0x(arrayListA0z);
                    do {
                        if (!listIteratorA0x4.hasPrevious()) {
                            objPrevious3 = null;
                            break;
                        }
                        objPrevious3 = listIteratorA0x4.previous();
                    } while (001.A1V(((02y) objPrevious3).second));
                    02y r1 = (02y) objPrevious3;
                    18l.A1P(strValueOf6, Double.valueOf(r1 == null ? 43200.0d : (mmu.A00 - ((QlD) r1.first).A04) / 60000.0d), arrayListA0m);
                    i = i2;
                } else {
                    18l.A1P("7319001", Double.valueOf(mmu.A01.isEmpty() ? 0.0d : 1.0d), arrayListA0m);
                    List listA1X = QJb.A1X(mmu.A01, 20);
                    if (listA1X.isEmpty()) {
                        size = 0.0d;
                    } else {
                        int i6 = 0;
                        if (!(listA1X instanceof Collection) || !listA1X.isEmpty()) {
                            Iterator it2 = listA1X.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!((QlD) it2.next()).A05 || (i6 = i6 + 1) >= 0) {
                                    }
                                }
                                3Bc.A0K();
                                throw 0S4.createAndThrow();
                            }
                        }
                        size = ((double) i6) / ((double) listA1X.size());
                    }
                    18l.A1P("7319002", Double.valueOf(size), arrayListA0m);
                    18l.A1P("7319003", Double.valueOf(mmu.A00(86400000L)), arrayListA0m);
                    18l.A1P("7319004", Double.valueOf(mmu.A00(604800000L)), arrayListA0m);
                    ListIterator listIteratorA0x5 = 18l.A0x(mmu.A01);
                    do {
                        if (!listIteratorA0x5.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIteratorA0x5.previous();
                    } while (((QlD) objPrevious).A03 <= 0);
                    QlD qlD2 = (QlD) objPrevious;
                    if (qlD2 != null) {
                        d = (mmu.A00 - qlD2.A03) / 60000.0d;
                        if (d < 0.0d) {
                            d = 0.0d;
                        }
                    } else {
                        d = 43200.0d;
                    }
                    18l.A1P("7319005", Double.valueOf(d), arrayListA0m);
                    List listA1N = QJb.A1N(QJb.A1X(mmu.A01(), 50));
                    if (listA1N.isEmpty()) {
                        dA04 = 43200.0d;
                    } else {
                        int size5 = listA1N.size() / 2;
                        dA04 = (listA1N.size() % 2 == 0 ? (001.A04(listA1N.get(size5 - 1)) + 001.A04(listA1N.get(size5))) / 2.0d : 001.A04(listA1N.get(size5))) / 60000.0d;
                    }
                    18l.A1P("7319006", Double.valueOf(dA04), arrayListA0m);
                    QlD qlD3 = (QlD) QJb.A0y(mmu.A01);
                    if (qlD3 != null) {
                        d2 = (mmu.A00 - qlD3.A04) / 8.64E7d;
                        if (d2 < 0.0d) {
                            d2 = 0.0d;
                        }
                    } else {
                        d2 = 0.0d;
                    }
                    18l.A1P("7319007", Double.valueOf(d2), arrayListA0m);
                    Iterator it3 = C6014MzO.A01.iterator();
                    int i7 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            ArrayList arrayListA02 = 39B.A02(arrayListA0m);
                            Iterator it4 = arrayListA0m.iterator();
                            while (it4.hasNext()) {
                                02y r0 = 18k.A1B(it4);
                                arrayListA02.add(new FeatureData(Type.A03, (String) r0.first, (String) null, ((Number) r0.second).doubleValue(), 0.0f, 32756, 0L));
                            }
                            return new AUr(true, (String) null, arrayListA02);
                        }
                        Object next2 = it3.next();
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            break;
                        }
                        long jA04 = 001.A04(next2);
                        String strValueOf7 = String.valueOf(i7 + 7319011);
                        long j = 60000 * jA04;
                        List listA1X2 = QJb.A1X(mmu.A01(), 50);
                        if (listA1X2.isEmpty()) {
                            size2 = 0.0d;
                        } else {
                            int i9 = 0;
                            if (!(listA1X2 instanceof Collection) || !listA1X2.isEmpty()) {
                                Iterator it5 = listA1X2.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        if (002.A09(it5) < j && (i9 = i9 + 1) < 0) {
                                            3Bc.A0K();
                                            throw 0S4.createAndThrow();
                                        }
                                    }
                                }
                            }
                            size2 = ((double) i9) / ((double) listA1X2.size());
                        }
                        18l.A1P(strValueOf7, Double.valueOf(size2), arrayListA0m);
                        i7 = i8;
                    }
                }
            }
            3Bc.A0L();
            throw 0S4.createAndThrow();
        } catch (Exception e) {
            0sS.A0H("[MSGR_CASPER][HISTORY]", "Failed to build session history features", e);
            return new AUr(false, e.getMessage(), QJa.A00);
        }
    }
}
