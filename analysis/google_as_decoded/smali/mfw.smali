.class public final enum Lmfw;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lmfw;

.field public static final enum b:Lmfw;

.field public static final enum c:Lmfw;

.field public static final enum d:Lmfw;

.field private static final synthetic e:[Lmfw;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lmfw;

    .line 2
    .line 3
    const-string v1, "SELECT_DATABASE_REQUEST"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lmfw;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lmfw;->a:Lmfw;

    .line 10
    .line 11
    new-instance v1, Lmfw;

    .line 12
    .line 13
    const-string v2, "SELECT_FILE_REQUEST"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lmfw;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lmfw;->b:Lmfw;

    .line 20
    .line 21
    new-instance v2, Lmfw;

    .line 22
    .line 23
    const-string v3, "GET_CHUNKS_REQUEST"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lmfw;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lmfw;->c:Lmfw;

    .line 30
    .line 31
    new-instance v3, Lmfw;

    .line 32
    .line 33
    const-string v4, "KIND_NOT_SET"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lmfw;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lmfw;->d:Lmfw;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lmfw;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lmfw;->e:[Lmfw;

    .line 46
    .line 47
    return-void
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

.method public static a(I)Lmfw;
    .locals 1

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lmfw;->c:Lmfw;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    sget-object p0, Lmfw;->b:Lmfw;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_2
    sget-object p0, Lmfw;->a:Lmfw;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_3
    sget-object p0, Lmfw;->d:Lmfw;

    .line 24
    .line 25
    return-object p0
.end method

.method public static values()[Lmfw;
    .locals 1

    .line 1
    sget-object v0, Lmfw;->e:[Lmfw;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lmfw;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lmfw;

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
