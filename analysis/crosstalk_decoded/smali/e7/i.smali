.class public Le7/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le7/i$b;
    }
.end annotation


# instance fields
.field public final a:Lf7/k;

.field private b:Le7/i$b;

.field private final c:Lf7/k$c;


# direct methods
.method public constructor <init>(Lt6/a;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Le7/i$a;

    invoke-direct {v0, p0}, Le7/i$a;-><init>(Le7/i;)V

    iput-object v0, p0, Le7/i;->c:Lf7/k$c;

    new-instance v1, Lf7/k;

    sget-object v2, Lf7/s;->b:Lf7/s;

    const-string v3, "flutter/mousecursor"

    invoke-direct {v1, p1, v3, v2}, Lf7/k;-><init>(Lf7/c;Ljava/lang/String;Lf7/l;)V

    iput-object v1, p0, Le7/i;->a:Lf7/k;

    invoke-virtual {v1, v0}, Lf7/k;->e(Lf7/k$c;)V

    return-void
.end method

.method static synthetic a(Le7/i;)Le7/i$b;
    .locals 0

    iget-object p0, p0, Le7/i;->b:Le7/i$b;

    return-object p0
.end method


# virtual methods
.method public b(Le7/i$b;)V
    .locals 0

    iput-object p1, p0, Le7/i;->b:Le7/i$b;

    return-void
.end method
