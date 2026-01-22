.class final Lbtb;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:D

.field public c:Z

.field public d:F

.field public e:F

.field public f:F

.field public g:D


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfkz;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lbtb;->a:Llph;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(F)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lbtb;->d:F

    .line 6
    .line 7
    iput v0, p0, Lbtb;->e:F

    .line 8
    .line 9
    iput v0, p0, Lbtb;->f:F

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, Lbtb;->g:D

    .line 14
    .line 15
    sget-object v0, Lbtb;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "<init>"

    .line 24
    .line 25
    const/16 v2, 0x1d

    .line 26
    .line 27
    const-string v3, "com/google/android/apps/miphone/aiai/attention/sensors/impl/InHandsMotionDetector"

    .line 28
    .line 29
    const-string v4, "InHandsMotionDetector.java"

    .line 30
    .line 31
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Llpe;

    .line 36
    .line 37
    const-string v1, "Created InHandsMotionDetector with threshold: %s mss"

    .line 38
    .line 39
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v0, v1, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    float-to-double v0, p1

    .line 47
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 48
    .line 49
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, p0, Lbtb;->b:D

    .line 54
    .line 55
    return-void
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method


# virtual methods
.method public final a([F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    aget v0, p1, v0

    .line 3
    .line 4
    iput v0, p0, Lbtb;->d:F

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    aget v0, p1, v0

    .line 8
    .line 9
    iput v0, p0, Lbtb;->e:F

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    aget p1, p1, v0

    .line 13
    .line 14
    iput p1, p0, Lbtb;->f:F

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
