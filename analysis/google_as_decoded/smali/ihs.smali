.class public final Lihs;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final synthetic a:I

.field private static final b:Llgq;


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .line 1
    const-string v0, "DATA_LOSS"

    .line 2
    .line 3
    const-string v1, "UNAUTHENTICATED"

    .line 4
    .line 5
    const-string v2, "UNIMPLEMENTED"

    .line 6
    .line 7
    const-string v3, "INTERNAL"

    .line 8
    .line 9
    const-string v4, "UNAVAILABLE"

    .line 10
    .line 11
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v17

    .line 15
    const-string v15, "ABORTED"

    .line 16
    .line 17
    const-string v16, "OUT_OF_RANGE"

    .line 18
    .line 19
    const-string v5, "OK"

    .line 20
    .line 21
    const-string v6, "CANCELLED"

    .line 22
    .line 23
    const-string v7, "UNKNOWN"

    .line 24
    .line 25
    const-string v8, "INVALID_ARGUMENT"

    .line 26
    .line 27
    const-string v9, "DEADLINE_EXCEEDED"

    .line 28
    .line 29
    const-string v10, "NOT_FOUND"

    .line 30
    .line 31
    const-string v11, "ALREADY_EXISTS"

    .line 32
    .line 33
    const-string v12, "PERMISSION_DENIED"

    .line 34
    .line 35
    const-string v13, "RESOURCE_EXHAUSTED"

    .line 36
    .line 37
    const-string v14, "FAILED_PRECONDITION"

    .line 38
    .line 39
    invoke-static/range {v5 .. v17}, Llgq;->v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Llgq;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lihs;->b:Llgq;

    .line 44
    .line 45
    return-void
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

.method public static a(I)Ljava/lang/String;
    .locals 2

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    sget-object v0, Lihs;->b:Llgq;

    .line 4
    .line 5
    move-object v1, v0

    .line 6
    check-cast v1, Llmc;

    .line 7
    .line 8
    iget v1, v1, Llmc;->c:I

    .line 9
    .line 10
    if-ge p0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Llgq;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/lang/String;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    const-string v0, "#"

    .line 20
    .line 21
    invoke-static {p0, v0}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
