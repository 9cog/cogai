.class public Le7/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lf7/k;

.field private final b:Lf7/k$c;


# direct methods
.method public constructor <init>(Lt6/a;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Le7/b$a;

    invoke-direct {v0, p0}, Le7/b$a;-><init>(Le7/b;)V

    iput-object v0, p0, Le7/b;->b:Lf7/k$c;

    new-instance v1, Lf7/k;

    sget-object v2, Lf7/s;->b:Lf7/s;

    const-string v3, "flutter/backgesture"

    invoke-direct {v1, p1, v3, v2}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;Lf7/l;)V

    iput-object v1, p0, Le7/b;->a:Lf7/k;

    invoke-virtual {v1, v0}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method
