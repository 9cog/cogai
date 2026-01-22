.class public final enum Lgcs;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lgcs;

.field public static final enum b:Lgcs;

.field public static final enum c:Lgcs;

.field public static final enum d:Lgcs;

.field private static final synthetic f:[Lgcs;


# instance fields
.field public final e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lgcs;

    .line 2
    .line 3
    const-string v1, "UNDEFINED"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "0"

    .line 7
    .line 8
    invoke-direct {v0, v1, v2, v3}, Lgcs;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lgcs;->a:Lgcs;

    .line 12
    .line 13
    new-instance v1, Lgcs;

    .line 14
    .line 15
    const-string v2, "OVERVIEW_VISUAL_SEARCH_CHIP"

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    invoke-direct {v1, v2, v4, v3}, Lgcs;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Lgcs;->b:Lgcs;

    .line 22
    .line 23
    new-instance v2, Lgcs;

    .line 24
    .line 25
    const-string v3, "OVERVIEW_TRANSLATE"

    .line 26
    .line 27
    const/4 v4, 0x2

    .line 28
    const-string v5, "16"

    .line 29
    .line 30
    invoke-direct {v2, v3, v4, v5}, Lgcs;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v2, Lgcs;->c:Lgcs;

    .line 34
    .line 35
    new-instance v3, Lgcs;

    .line 36
    .line 37
    const-string v4, "SCREENSHOT_TRANSLATE"

    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    const-string v6, "22"

    .line 41
    .line 42
    invoke-direct {v3, v4, v5, v6}, Lgcs;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v3, Lgcs;->d:Lgcs;

    .line 46
    .line 47
    filled-new-array {v0, v1, v2, v3}, [Lgcs;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lgcs;->f:[Lgcs;

    .line 52
    .line 53
    return-void
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lgcs;->e:Ljava/lang/String;

    .line 5
    .line 6
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public static values()[Lgcs;
    .locals 1

    .line 1
    sget-object v0, Lgcs;->f:[Lgcs;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lgcs;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lgcs;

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
