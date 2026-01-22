.class public final enum Lkbg;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lkbg;

.field public static final enum b:Lkbg;

.field public static final enum c:Lkbg;

.field public static final enum d:Lkbg;

.field public static final enum e:Lkbg;

.field private static final synthetic f:[Lkbg;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lkbg;

    .line 2
    .line 3
    const-string v1, "BACKEND_TIMEOUT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lkbg;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lkbg;->a:Lkbg;

    .line 10
    .line 11
    new-instance v1, Lkbg;

    .line 12
    .line 13
    const-string v2, "FAILED_TO_FETCH_SURVEY"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lkbg;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lkbg;->b:Lkbg;

    .line 20
    .line 21
    new-instance v2, Lkbg;

    .line 22
    .line 23
    const-string v3, "NO_AVAILABLE_SURVEY"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lkbg;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lkbg;->c:Lkbg;

    .line 30
    .line 31
    new-instance v3, Lkbg;

    .line 32
    .line 33
    const-string v4, "TRIGGER_ID_NOT_SET"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lkbg;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lkbg;->d:Lkbg;

    .line 40
    .line 41
    new-instance v4, Lkbg;

    .line 42
    .line 43
    const-string v5, "UNSUPPORTED_CRONET_ENGINE"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Lkbg;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lkbg;->e:Lkbg;

    .line 50
    .line 51
    filled-new-array {v0, v1, v2, v3, v4}, [Lkbg;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lkbg;->f:[Lkbg;

    .line 56
    .line 57
    return-void
    .line 58
    .line 59
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public static values()[Lkbg;
    .locals 1

    .line 1
    sget-object v0, Lkbg;->f:[Lkbg;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lkbg;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lkbg;

    .line 8
    .line 9
    return-object v0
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
