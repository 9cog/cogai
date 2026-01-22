.class final Llhd;
.super Llnq;
.source "PG"


# instance fields
.field final a:Llnq;

.field final synthetic b:Llhg;


# direct methods
.method public constructor <init>(Llhg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llhd;->b:Llhg;

    .line 2
    .line 3
    invoke-direct {p0}, Llnq;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Llhg;->a:Llgy;

    .line 7
    .line 8
    invoke-virtual {p1}, Llgy;->o()Llhz;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Llhz;->br()Llnq;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Llhd;->a:Llnq;

    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final hasNext()Z
    .locals 0

    .line 1
    iget-object p0, p0, Llhd;->a:Llnq;

    .line 2
    .line 3
    invoke-virtual {p0}, Llnq;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final next()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Llhd;->a:Llnq;

    .line 2
    .line 3
    invoke-virtual {p0}, Llnq;->next()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Map$Entry;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
