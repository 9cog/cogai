.class public final Lbo;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field a:I

.field b:Lac;

.field c:Z

.field d:I

.field e:I

.field f:I

.field g:I

.field h:Laay;

.field i:Laay;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILac;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lbo;->a:I

    iput-object p2, p0, Lbo;->b:Lac;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lbo;->c:Z

    sget-object p1, Laay;->e:Laay;

    iput-object p1, p0, Lbo;->h:Laay;

    iput-object p1, p0, Lbo;->i:Laay;

    return-void
.end method

.method public constructor <init>(ILac;[B)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lbo;->a:I

    iput-object p2, p0, Lbo;->b:Lac;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lbo;->c:Z

    sget-object p1, Laay;->e:Laay;

    iput-object p1, p0, Lbo;->h:Laay;

    iput-object p1, p0, Lbo;->i:Laay;

    return-void
.end method
