.class public final Lmif;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lkyz;

.field public static final b:Lkyy;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lmie;

    .line 2
    .line 3
    invoke-direct {v0}, Lmie;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lmif;->a:Lkyz;

    .line 7
    .line 8
    sget-object v1, Lmik;->a:Ltv;

    .line 9
    .line 10
    new-instance v2, Lkyy;

    .line 11
    .line 12
    invoke-direct {v2, v0, v1}, Lkyy;-><init>(Lkyz;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sput-object v2, Lmif;->b:Lkyy;

    .line 16
    .line 17
    return-void
    .line 18
.end method
