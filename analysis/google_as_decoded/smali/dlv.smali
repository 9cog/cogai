.class public final Ldlv;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:[D


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    new-array v0, v0, [D

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Ldlv;->a:[D

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 8
        0x40203d70a3d70a3dL    # 8.12
        0x3ff7d70a3d70a3d7L    # 1.49
        0x4005ae147ae147aeL    # 2.71
        0x401147ae147ae148L    # 4.32
        0x40280a3d70a3d70aL    # 12.02
        0x4002666666666666L    # 2.3
        0x40003d70a3d70a3dL    # 2.03
        0x4017ae147ae147aeL    # 5.92
        0x401d3d70a3d70a3dL    # 7.31
        0x3fb999999999999aL    # 0.1
        0x3fe6147ae147ae14L    # 0.69
        0x400fd70a3d70a3d7L    # 3.98
        0x4004e147ae147ae1L    # 2.61
        0x401bcccccccccccdL    # 6.95
        0x401eb851eb851eb8L    # 7.68
        0x3ffd1eb851eb851fL    # 1.82
        0x3fbc28f5c28f5c29L    # 0.11
        0x4018147ae147ae14L    # 6.02
        0x40191eb851eb851fL    # 6.28
        0x4022333333333333L    # 9.1
        0x40070a3d70a3d70aL    # 2.88
        0x3ff1c28f5c28f5c3L    # 1.11
        0x4000b851eb851eb8L    # 2.09
        0x3fc5c28f5c28f5c3L    # 0.17
        0x4000e147ae147ae1L    # 2.11
        0x3fb1eb851eb851ecL    # 0.07
    .end array-data
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public static a(Landroid/widget/TextView;I)I
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const-wide/16 v1, 0x0

    .line 10
    .line 11
    :goto_0
    const/16 v3, 0x1a

    .line 12
    .line 13
    if-ge v0, v3, :cond_0

    .line 14
    .line 15
    add-int/lit8 v3, v0, 0x1

    .line 16
    .line 17
    const-string v4, "abcdefghijklmnopqrstuvwxyz"

    .line 18
    .line 19
    invoke-virtual {p0, v4, v0, v3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;II)F

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    float-to-double v4, v4

    .line 24
    sget-object v6, Ldlv;->a:[D

    .line 25
    .line 26
    aget-wide v6, v6, v0

    .line 27
    .line 28
    mul-double/2addr v4, v6

    .line 29
    add-double/2addr v1, v4

    .line 30
    move v0, v3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-wide/high16 v3, 0x4059000000000000L    # 100.0

    .line 33
    .line 34
    div-double/2addr v1, v3

    .line 35
    int-to-double p0, p1

    .line 36
    mul-double/2addr v1, p0

    .line 37
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 38
    .line 39
    .line 40
    move-result-wide p0

    .line 41
    double-to-int p0, p0

    .line 42
    return p0
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
