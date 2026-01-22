.class public Lo0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field a:Lo0/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo0/f<",
            "Lo0/b;",
            ">;"
        }
    .end annotation
.end field

.field b:Lo0/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo0/f<",
            "Lo0/b;",
            ">;"
        }
    .end annotation
.end field

.field c:Lo0/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo0/f<",
            "Lo0/i;",
            ">;"
        }
    .end annotation
.end field

.field d:[Lo0/i;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lo0/g;

    const/16 v1, 0x100

    invoke-direct {v0, v1}, Lo0/g;-><init>(I)V

    iput-object v0, p0, Lo0/c;->a:Lo0/f;

    new-instance v0, Lo0/g;

    invoke-direct {v0, v1}, Lo0/g;-><init>(I)V

    iput-object v0, p0, Lo0/c;->b:Lo0/f;

    new-instance v0, Lo0/g;

    invoke-direct {v0, v1}, Lo0/g;-><init>(I)V

    iput-object v0, p0, Lo0/c;->c:Lo0/f;

    const/16 v0, 0x20

    new-array v0, v0, [Lo0/i;

    iput-object v0, p0, Lo0/c;->d:[Lo0/i;

    return-void
.end method
