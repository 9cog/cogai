.class final Lmdd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmog;


# instance fields
.field private final synthetic a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lmdd;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final synthetic a(I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget p0, p0, Lmdd;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-static {p1}, Lmxu;->b(I)Lmxu;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lmxu;->a:Lmxu;

    .line 12
    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-static {p1}, Lmsv;->b(I)Lmsv;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-nez p0, :cond_2

    .line 19
    .line 20
    sget-object p0, Lmsv;->a:Lmsv;

    .line 21
    .line 22
    :cond_2
    return-object p0
    .line 23
    .line 24
    .line 25
.end method
