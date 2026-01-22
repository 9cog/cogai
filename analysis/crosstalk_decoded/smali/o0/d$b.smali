.class Lo0/d$b;
.super Lo0/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "b"
.end annotation


# instance fields
.field final synthetic g:Lo0/d;


# direct methods
.method public constructor <init>(Lo0/d;Lo0/c;)V
    .locals 0

    iput-object p1, p0, Lo0/d$b;->g:Lo0/d;

    invoke-direct {p0}, Lo0/b;-><init>()V

    new-instance p1, Lo0/j;

    invoke-direct {p1, p0, p2}, Lo0/j;-><init>(Lo0/b;Lo0/c;)V

    iput-object p1, p0, Lo0/b;->e:Lo0/b$a;

    return-void
.end method
