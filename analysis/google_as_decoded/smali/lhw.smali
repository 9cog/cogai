.class public final Llhw;
.super Lldq;
.source "PG"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final a:Llhw;

.field public static final b:Llhw;


# instance fields
.field private final transient c:Llgq;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Llhw;

    .line 2
    .line 3
    sget v1, Llgq;->d:I

    .line 4
    .line 5
    sget-object v1, Llmc;->a:Llgq;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Llhw;-><init>(Llgq;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Llhw;->a:Llhw;

    .line 11
    .line 12
    new-instance v0, Llhw;

    .line 13
    .line 14
    sget-object v1, Lllu;->a:Lllu;

    .line 15
    .line 16
    invoke-static {v1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-direct {v0, v1}, Llhw;-><init>(Llgq;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Llhw;->b:Llhw;

    .line 24
    .line 25
    return-void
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
.end method

.method public constructor <init>(Llgq;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lldq;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Llhw;->c:Llgq;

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
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/io/InvalidObjectException;

    .line 2
    .line 3
    const-string p1, "Use SerializedForm"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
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
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/util/Set;
    .locals 2

    .line 1
    iget-object v0, p0, Llhw;->c:Llgq;

    .line 2
    .line 3
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Llmi;->a:Llmi;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Llhw;->c:Llgq;

    .line 13
    .line 14
    new-instance v0, Llmj;

    .line 15
    .line 16
    sget-object v1, Lllu;->a:Lllu;

    .line 17
    .line 18
    sget-object v1, Lllt;->a:Llls;

    .line 19
    .line 20
    invoke-direct {v0, p0, v1}, Llmj;-><init>(Llgq;Ljava/util/Comparator;)V

    .line 21
    .line 22
    .line 23
    move-object p0, v0

    .line 24
    :goto_0
    return-object p0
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
.end method

.method writeReplace()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Llhv;

    .line 2
    .line 3
    iget-object p0, p0, Llhw;->c:Llgq;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Llhv;-><init>(Llgq;)V

    .line 6
    .line 7
    .line 8
    return-object v0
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
