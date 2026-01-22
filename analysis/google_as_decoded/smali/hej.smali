.class public final enum Lhej;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lhej;

.field public static final enum b:Lhej;

.field public static final enum c:Lhej;

.field public static final enum d:Lhej;

.field private static final synthetic f:[Lhej;


# instance fields
.field public final e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lhej;

    .line 2
    .line 3
    const-string v1, "SYSTEMUI"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "systemui"

    .line 7
    .line 8
    invoke-direct {v0, v1, v2, v3}, Lhej;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lhej;->a:Lhej;

    .line 12
    .line 13
    new-instance v1, Lhej;

    .line 14
    .line 15
    const-string v2, "TEXTCLASSIFIER"

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    const-string v4, "textclassifier"

    .line 19
    .line 20
    invoke-direct {v1, v2, v3, v4}, Lhej;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lhej;->b:Lhej;

    .line 24
    .line 25
    new-instance v2, Lhej;

    .line 26
    .line 27
    const-string v3, "AICORE"

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    const-string v5, "aicore"

    .line 31
    .line 32
    invoke-direct {v2, v3, v4, v5}, Lhej;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lhej;->c:Lhej;

    .line 36
    .line 37
    new-instance v3, Lhej;

    .line 38
    .line 39
    const-string v4, "DEVICE_PERSONALIZATION_SERVICES"

    .line 40
    .line 41
    const/4 v5, 0x3

    .line 42
    const-string v6, "device_personalization_services"

    .line 43
    .line 44
    invoke-direct {v3, v4, v5, v6}, Lhej;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Lhej;->d:Lhej;

    .line 48
    .line 49
    filled-new-array {v0, v1, v2, v3}, [Lhej;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lhej;->f:[Lhej;

    .line 54
    .line 55
    return-void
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
    iput-object p3, p0, Lhej;->e:Ljava/lang/String;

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

.method public static values()[Lhej;
    .locals 1

    .line 1
    sget-object v0, Lhej;->f:[Lhej;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lhej;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lhej;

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


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lhej;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
    .line 4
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
.end method
