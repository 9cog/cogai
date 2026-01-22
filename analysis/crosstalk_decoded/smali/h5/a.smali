.class public final Lh5/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh5/a$a;
    }
.end annotation


# instance fields
.field private a:I

.field private b:Lh5/d$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lh5/d$a;->DEFAULT:Lh5/d$a;

    iput-object v0, p0, Lh5/a;->b:Lh5/d$a;

    return-void
.end method

.method public static b()Lh5/a;
    .locals 1

    new-instance v0, Lh5/a;

    invoke-direct {v0}, Lh5/a;-><init>()V

    return-object v0
.end method


# virtual methods
.method public a()Lh5/d;
    .locals 3

    new-instance v0, Lh5/a$a;

    iget v1, p0, Lh5/a;->a:I

    iget-object v2, p0, Lh5/a;->b:Lh5/d$a;

    invoke-direct {v0, v1, v2}, Lh5/a$a;-><init>(ILh5/d$a;)V

    return-object v0
.end method

.method public c(I)Lh5/a;
    .locals 0

    iput p1, p0, Lh5/a;->a:I

    return-object p0
.end method
