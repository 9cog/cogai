.class public final Lngw;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Z

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lngv;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lngw;->b:Ljava/lang/Object;

    iput-boolean p2, p0, Lngw;->a:Z

    return-void
.end method

.method public constructor <init>(ZLjava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lngw;->a:Z

    iput-object p2, p0, Lngw;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(ZLlgq;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lngw;->a:Z

    iput-object p2, p0, Lngw;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;
    .locals 2

    .line 1
    iget-object v0, p0, Lngw;->b:Ljava/lang/Object;

    .line 2
    .line 3
    new-instance v1, Llzi;

    .line 4
    .line 5
    check-cast v0, Llgh;

    .line 6
    .line 7
    iget-boolean p0, p0, Lngw;->a:Z

    .line 8
    .line 9
    invoke-direct {v1, v0, p0, p2, p1}, Llzi;-><init>(Llgh;ZLjava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)V

    .line 10
    .line 11
    .line 12
    return-object v1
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

.method public final b(Llzb;Ljava/util/concurrent/Executor;)Lman;
    .locals 2

    .line 1
    iget-object v0, p0, Lngw;->b:Ljava/lang/Object;

    .line 2
    .line 3
    new-instance v1, Llzi;

    .line 4
    .line 5
    check-cast v0, Llgh;

    .line 6
    .line 7
    iget-boolean p0, p0, Lngw;->a:Z

    .line 8
    .line 9
    invoke-direct {v1, v0, p0, p2, p1}, Llzi;-><init>(Llgh;ZLjava/util/concurrent/Executor;Llzb;)V

    .line 10
    .line 11
    .line 12
    return-object v1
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
