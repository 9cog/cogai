.class public final Llsd;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llsc;

.field public static final b:[I

.field public static final c:[[I


# direct methods
.method static strictfp constructor <clinit>()V
    .locals 7

    .line 1
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 7
    .line 8
    .line 9
    const-wide/high16 v0, 0x4008000000000000L    # 3.0

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 12
    .line 13
    .line 14
    new-instance v0, Llsc;

    .line 15
    .line 16
    const-wide/high16 v1, 0x3cd0000000000000L    # 8.881784197001252E-16

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Llsc;-><init>(D)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Llsd;->a:Llsc;

    .line 22
    .line 23
    iget-wide v0, v0, Llsc;->a:D

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x3

    .line 28
    filled-new-array {v0, v1, v1, v2}, [I

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    sput-object v3, Llsd;->b:[I

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    filled-new-array {v1, v0, v2, v3}, [I

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    filled-new-array {v1, v3, v2, v0}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    filled-new-array {v2, v3, v1, v0}, [I

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    filled-new-array {v2, v0, v1, v3}, [I

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    filled-new-array {v4, v5, v6, v0}, [[I

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Llsd;->c:[[I

    .line 56
    .line 57
    return-void
    .line 58
    .line 59
.end method
