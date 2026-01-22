.class public final Lnlg;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Ljava/util/List;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lnrh;->o:Lnxo;

    new-instance v1, Lnxq;

    invoke-direct {v1, v0}, Lnxq;-><init>(Lnxo;)V

    iput-object v1, p0, Lnlg;->d:Ljava/lang/Object;

    .line 3
    sget v0, Lnky;->a:I

    new-instance v0, Lpar;

    sget-object v1, Llmh;->a:Llgy;

    .line 4
    invoke-direct {v0, v1}, Lpar;-><init>(Llgy;)V

    iput-object v0, p0, Lnlg;->e:Ljava/lang/Object;

    sget-object v0, Lnkv;->a:Lnkv;

    iput-object v0, p0, Lnlg;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
