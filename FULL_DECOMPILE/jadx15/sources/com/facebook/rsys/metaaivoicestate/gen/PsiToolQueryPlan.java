package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.002;
import X.18k;
import X.4HW;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class PsiToolQueryPlan {
    public static 656 CONVERTER = C5556Mro.A00(27);
    public static long sMcfTypeId;
    public final Integer contextWindowAbove;
    public final Integer contextWindowBelow;
    public final ArrayList conversations;
    public final Integer distanceThreshold;
    public final Integer includeLastNMessages;
    public final Integer maxRelevant;
    public final Integer maxRelevantPerQuery;
    public final Integer maxTotal;
    public final Integer minRelevantPerQuery;
    public final ArrayList queries;
    public final String queryType;
    public final ArrayList threadIdsToExclude;
    public final Long timeEnd;
    public final Long timeStart;

    public PsiToolQueryPlan(ArrayList arrayList, ArrayList arrayList2, Long l, Long l2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, String str, ArrayList arrayList3) {
        ANS.A1G(arrayList, arrayList2, arrayList3);
        this.conversations = arrayList;
        this.queries = arrayList2;
        this.timeStart = l;
        this.timeEnd = l2;
        this.maxRelevant = num;
        this.maxRelevantPerQuery = num2;
        this.minRelevantPerQuery = num3;
        this.distanceThreshold = num4;
        this.contextWindowAbove = num5;
        this.contextWindowBelow = num6;
        this.includeLastNMessages = num7;
        this.maxTotal = num8;
        this.queryType = str;
        this.threadIdsToExclude = arrayList3;
    }

    public static native PsiToolQueryPlan createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PsiToolQueryPlan) {
                PsiToolQueryPlan psiToolQueryPlan = (PsiToolQueryPlan) obj;
                if (this.conversations.equals(psiToolQueryPlan.conversations) && this.queries.equals(psiToolQueryPlan.queries)) {
                    Long l = this.timeStart;
                    Long l2 = psiToolQueryPlan.timeStart;
                    if (l != null ? l.equals(l2) : l2 == null) {
                        Long l3 = this.timeEnd;
                        Long l4 = psiToolQueryPlan.timeEnd;
                        if (l3 == null) {
                            if (l4 != null) {
                                return false;
                            }
                        } else if (l3.equals(l4)) {
                        }
                        Integer num = this.maxRelevant;
                        Integer num2 = psiToolQueryPlan.maxRelevant;
                        if (num == null) {
                            if (num2 != null) {
                                return false;
                            }
                        } else if (num.equals(num2)) {
                        }
                        Integer num3 = this.maxRelevantPerQuery;
                        Integer num4 = psiToolQueryPlan.maxRelevantPerQuery;
                        if (num3 == null) {
                            if (num4 != null) {
                                return false;
                            }
                        } else if (num3.equals(num4)) {
                        }
                        Integer num5 = this.minRelevantPerQuery;
                        Integer num6 = psiToolQueryPlan.minRelevantPerQuery;
                        if (num5 == null) {
                            if (num6 != null) {
                                return false;
                            }
                        } else if (num5.equals(num6)) {
                        }
                        Integer num7 = this.distanceThreshold;
                        Integer num8 = psiToolQueryPlan.distanceThreshold;
                        if (num7 == null) {
                            if (num8 != null) {
                                return false;
                            }
                        } else if (num7.equals(num8)) {
                        }
                        Integer num9 = this.contextWindowAbove;
                        Integer num10 = psiToolQueryPlan.contextWindowAbove;
                        if (num9 == null) {
                            if (num10 != null) {
                                return false;
                            }
                        } else if (num9.equals(num10)) {
                        }
                        Integer num11 = this.contextWindowBelow;
                        Integer num12 = psiToolQueryPlan.contextWindowBelow;
                        if (num11 == null) {
                            if (num12 != null) {
                                return false;
                            }
                        } else if (num11.equals(num12)) {
                        }
                        Integer num13 = this.includeLastNMessages;
                        Integer num14 = psiToolQueryPlan.includeLastNMessages;
                        if (num13 == null) {
                            if (num14 != null) {
                                return false;
                            }
                        } else if (num13.equals(num14)) {
                        }
                        Integer num15 = this.maxTotal;
                        Integer num16 = psiToolQueryPlan.maxTotal;
                        if (num15 == null) {
                            if (num16 != null) {
                                return false;
                            }
                        } else if (num15.equals(num16)) {
                        }
                        String str = this.queryType;
                        String str2 = psiToolQueryPlan.queryType;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        if (this.threadIdsToExclude.equals(psiToolQueryPlan.threadIdsToExclude)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.threadIdsToExclude, (((((((((((((((((((((002.A05(this.queries, ANT.A01(this.conversations.hashCode())) + 002.A04(this.timeStart)) * 31) + 002.A04(this.timeEnd)) * 31) + 002.A04(this.maxRelevant)) * 31) + 002.A04(this.maxRelevantPerQuery)) * 31) + 002.A04(this.minRelevantPerQuery)) * 31) + 002.A04(this.distanceThreshold)) * 31) + 002.A04(this.contextWindowAbove)) * 31) + 002.A04(this.contextWindowBelow)) * 31) + 002.A04(this.includeLastNMessages)) * 31) + 002.A04(this.maxTotal)) * 31) + 4HW.A07(this.queryType)) * 31);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("PsiToolQueryPlan{conversations=");
        sbA0v.append(this.conversations);
        sbA0v.append(",queries=");
        sbA0v.append(this.queries);
        sbA0v.append(",timeStart=");
        sbA0v.append(this.timeStart);
        sbA0v.append(",timeEnd=");
        sbA0v.append(this.timeEnd);
        sbA0v.append(",maxRelevant=");
        sbA0v.append(this.maxRelevant);
        sbA0v.append(",maxRelevantPerQuery=");
        sbA0v.append(this.maxRelevantPerQuery);
        sbA0v.append(",minRelevantPerQuery=");
        sbA0v.append(this.minRelevantPerQuery);
        sbA0v.append(",distanceThreshold=");
        sbA0v.append(this.distanceThreshold);
        sbA0v.append(",contextWindowAbove=");
        sbA0v.append(this.contextWindowAbove);
        sbA0v.append(",contextWindowBelow=");
        sbA0v.append(this.contextWindowBelow);
        sbA0v.append(",includeLastNMessages=");
        sbA0v.append(this.includeLastNMessages);
        sbA0v.append(",maxTotal=");
        sbA0v.append(this.maxTotal);
        sbA0v.append(",queryType=");
        sbA0v.append(this.queryType);
        sbA0v.append(",threadIdsToExclude=");
        return ANT.A0j(this.threadIdsToExclude, sbA0v);
    }
}
