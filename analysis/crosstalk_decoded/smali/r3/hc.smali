.class public final Lr3/hc;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lr3/wb;IIJIIII)V
    .locals 0

    invoke-static/range {p1 .. p8}, Lr3/hc;->b(IIJIIII)Lr3/gc;

    move-result-object p1

    sget-object p2, Lr3/e8;->zzbA:Lr3/e8;

    invoke-virtual {p0, p1, p2}, Lr3/wb;->c(Lr3/gc;Lr3/e8;)V

    return-void
.end method

.method private static b(IIJIIII)Lr3/gc;
    .locals 11

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    sub-long v8, v0, p2

    new-instance v0, Lr3/gc;

    move-object v2, v0

    move v3, p0

    move v4, p1

    move/from16 v5, p6

    move v6, p4

    move/from16 v7, p5

    move/from16 v10, p7

    invoke-direct/range {v2 .. v10}, Lr3/gc;-><init>(IIIIIJI)V

    return-object v0
.end method
