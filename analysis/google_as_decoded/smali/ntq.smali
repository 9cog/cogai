.class final Lntq;
.super Lnhm;
.source "PG"


# instance fields
.field final b:Lntr;


# direct methods
.method public constructor <init>(Lntr;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lnhm;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lntq;->b:Lntr;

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


# virtual methods
.method public final a()Lpar;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "config is not set"

    .line 3
    .line 4
    invoke-static {v0, v1}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lpar;

    .line 8
    .line 9
    sget-object v1, Lnkf;->b:Lnkf;

    .line 10
    .line 11
    iget-object p0, p0, Lntq;->b:Lntr;

    .line 12
    .line 13
    invoke-direct {v0, v1, p0}, Lpar;-><init>(Lnkf;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object v0
    .line 17
    .line 18
.end method
