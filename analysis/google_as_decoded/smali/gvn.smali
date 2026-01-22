.class public final enum Lgvn;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lgvn;

.field public static final enum b:Lgvn;

.field public static final enum c:Lgvn;

.field private static final synthetic e:[Lgvn;


# instance fields
.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lgvn;

    .line 2
    .line 3
    const-string v1, "PHONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "default"

    .line 7
    .line 8
    invoke-direct {v0, v1, v2, v3}, Lgvn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lgvn;->a:Lgvn;

    .line 12
    .line 13
    new-instance v1, Lgvn;

    .line 14
    .line 15
    const-string v2, "TABLET"

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    const-string v4, "tablet"

    .line 19
    .line 20
    invoke-direct {v1, v2, v3, v4}, Lgvn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lgvn;->b:Lgvn;

    .line 24
    .line 25
    new-instance v2, Lgvn;

    .line 26
    .line 27
    const-string v3, "DEVICE"

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    const-string v5, "device"

    .line 31
    .line 32
    invoke-direct {v2, v3, v4, v5}, Lgvn;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lgvn;->c:Lgvn;

    .line 36
    .line 37
    filled-new-array {v0, v1, v2}, [Lgvn;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lgvn;->e:[Lgvn;

    .line 42
    .line 43
    return-void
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
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lgvn;->name()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iput-object p3, p0, Lgvn;->d:Ljava/lang/String;

    .line 8
    .line 9
    return-void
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

.method public static values()[Lgvn;
    .locals 1

    .line 1
    sget-object v0, Lgvn;->e:[Lgvn;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lgvn;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lgvn;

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
