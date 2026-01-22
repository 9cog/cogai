.class public final Livo;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Liri;

.field public final b:Livr;

.field public final c:Ljava/util/concurrent/ScheduledExecutorService;

.field public final d:Livc;

.field public final e:Limh;

.field public final f:Ljava/lang/Runnable;

.field public final g:Lidq;


# direct methods
.method public constructor <init>(Lnfu;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lnfu;->f:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    check-cast v0, Liri;

    .line 10
    .line 11
    iput-object v0, p0, Livo;->a:Liri;

    .line 12
    .line 13
    iget-object v0, p1, Lnfu;->d:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Livo;->b:Livr;

    .line 19
    .line 20
    iget-object v0, p1, Lnfu;->a:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    check-cast v0, Lidq;

    .line 26
    .line 27
    iput-object v0, p0, Livo;->g:Lidq;

    .line 28
    .line 29
    iget-object v0, p1, Lnfu;->c:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Livo;->c:Ljava/util/concurrent/ScheduledExecutorService;

    .line 35
    .line 36
    iget-object v0, p1, Lnfu;->g:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Livc;

    .line 39
    .line 40
    iput-object v0, p0, Livo;->d:Livc;

    .line 41
    .line 42
    iget-object v0, p1, Lnfu;->e:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    check-cast v0, Limh;

    .line 48
    .line 49
    iput-object v0, p0, Livo;->e:Limh;

    .line 50
    .line 51
    iget-object p1, p1, Lnfu;->b:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Livo;->f:Ljava/lang/Runnable;

    .line 57
    .line 58
    return-void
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
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Livo;->e:Limh;

    .line 2
    .line 3
    invoke-virtual {p0}, Limh;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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
